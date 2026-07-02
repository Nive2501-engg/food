package com.food.servlet;
import com.food.dao.OrderDAO;
import com.food.model.Order;
import com.food.model.OrderItem;
import com.food.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private final OrderDAO dao = new OrderDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login"); return;
        }

        String action = req.getParameter("action");

        if ("history".equals(action)) {
            // Show order history
            int userId = (int) s.getAttribute("userId");
            req.setAttribute("orders", dao.getOrdersByUser(userId));
            req.getRequestDispatcher("/pages/order-history.jsp").forward(req, res);

        } else {
            // Show specific order status
            String orderIdStr = req.getParameter("id");
            if (orderIdStr != null) {
                Order order = dao.getOrderById(Integer.parseInt(orderIdStr));
                req.setAttribute("order", order);
                req.getRequestDispatcher("/pages/order-status.jsp").forward(req, res);
            } else {
                res.sendRedirect(req.getContextPath() + "/menu");
            }
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("loggedUser") == null) {
            res.sendRedirect(req.getContextPath() + "/login"); return;
        }

        User user = (User) s.getAttribute("loggedUser");

        // Build Order from form + session cart
        String address = req.getParameter("address").trim() + ", " +
                         req.getParameter("city").trim() + " - " +
                         req.getParameter("pincode").trim();
        String payment = req.getParameter("payment");

        List<Map<String,Object>> cartItems =
            (List<Map<String,Object>>) s.getAttribute("cart");

        if (cartItems == null || cartItems.isEmpty()) {
            res.sendRedirect(req.getContextPath() + "/cart"); return;
        }

        // Convert cart items → OrderItems
        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;
        for (Map<String,Object> ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setItemId((int)    ci.get("itemId"));
            oi.setQuantity((int)  ci.get("qty"));
            oi.setUnitPrice((double) ci.get("price"));
            total += oi.getUnitPrice() * oi.getQuantity();
            orderItems.add(oi);
        }
        total += 30; // delivery charge

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setTotalAmount(total);
        order.setDeliveryAddress(address);
        order.setPaymentMethod(payment);
        order.setItems(orderItems);

        int newOrderId = dao.placeOrder(order);

        if (newOrderId > 0) {
            s.removeAttribute("cart"); // clear cart after order
            res.sendRedirect(req.getContextPath() + "/order?id=" + newOrderId);
        } else {
            req.setAttribute("error", "Order failed. Please try again.");
            req.getRequestDispatcher("/pages/checkout.jsp").forward(req, res);
        }
    }
}

