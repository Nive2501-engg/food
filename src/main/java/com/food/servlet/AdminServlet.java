package com.food.servlet;

import com.food.dao.MenuDAO;
import com.food.dao.OrderDAO;
import com.food.dao.UserDAO;
import com.food.model.FoodItem;
import com.google.gson.Gson;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {

    private final OrderDAO orderDAO = new OrderDAO();
    private final MenuDAO  menuDAO  = new MenuDAO();
    private final UserDAO  userDAO  = new UserDAO();
    private final Gson     gson     = new Gson();

    // Guard: only admin can access
    private boolean isAdmin(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession s = req.getSession(false);
        if (s == null || !"admin".equals(s.getAttribute("userRole"))) {
            res.sendRedirect(req.getContextPath() + "/login");
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        if (!isAdmin(req, res)) return;

        String path = req.getPathInfo(); // e.g. "/dashboard", "/orders"
        if (path == null) path = "/dashboard";

        switch (path) {
            case "/dashboard":
                req.setAttribute("stats",  orderDAO.getDashboardStats());
                req.setAttribute("orders", orderDAO.getAllOrders());
                req.getRequestDispatcher("/admin/dashboard.jsp").forward(req, res);
                break;

            case "/orders":
                res.setContentType("application/json");
                res.getWriter().write(gson.toJson(orderDAO.getAllOrders()));
                break;

            case "/menu":
                res.setContentType("application/json");
                res.getWriter().write(gson.toJson(menuDAO.getAllItems()));
                break;

            case "/users":
                res.setContentType("application/json");
                res.getWriter().write(gson.toJson(userDAO.getAllUsers()));
                break;

            default:
                res.sendRedirect(req.getContextPath() + "/admin/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        if (!isAdmin(req, res)) return;
        req.setCharacterEncoding("UTF-8");
        res.setContentType("application/json");

        String path = req.getPathInfo();
        if (path == null) path = "";

        switch (path) {

            case "/updateStatus": {
                int    orderId = Integer.parseInt(req.getParameter("orderId"));
                String status  = req.getParameter("status");
                boolean ok = orderDAO.updateStatus(orderId, status);
                res.getWriter().write("{\"success\":" + ok + "}");
                break;
            }

            case "/addItem": {
                FoodItem item = new FoodItem();
                item.setCategoryId(Integer.parseInt(req.getParameter("categoryId")));
                item.setName(req.getParameter("name").trim());
                item.setDescription(req.getParameter("description").trim());
                item.setPrice(Double.parseDouble(req.getParameter("price")));
                item.setImageUrl(req.getParameter("imageUrl").trim());
                boolean ok = menuDAO.addItem(item);
                res.getWriter().write("{\"success\":" + ok + "}");
                break;
            }

            case "/deleteItem": {
                int itemId = Integer.parseInt(req.getParameter("itemId"));
                boolean ok = menuDAO.deleteItem(itemId);
                res.getWriter().write("{\"success\":" + ok + "}");
                break;
            }

            default:
                res.getWriter().write("{\"success\":false,\"message\":\"Unknown action\"}");
        }
    }
}

