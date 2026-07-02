package com.food.servlet;
import com.food.dao.MenuDAO;
import com.food.model.FoodItem;
import com.google.gson.Gson;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private final MenuDAO dao  = new MenuDAO();
    private final Gson    gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        // Show cart page
        req.getRequestDispatcher("/pages/cart.jsp").forward(req, res);
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        HttpSession session = req.getSession(true);

        // Cart stored in session as List<Map>
        List<Map<String,Object>> cart =
            (List<Map<String,Object>>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();

        Map<String,Object> result = new LinkedHashMap<>();

        switch (action == null ? "" : action) {

            case "add": {
                int itemId = Integer.parseInt(req.getParameter("itemId"));
                FoodItem item = dao.getItemById(itemId);
                if (item == null) { result.put("success", false); break; }

                boolean found = false;
                for (Map<String,Object> ci : cart) {
                    if ((int) ci.get("itemId") == itemId) {
                        ci.put("qty", (int) ci.get("qty") + 1);
                        found = true; break;
                    }
                }
                if (!found) {
                    Map<String,Object> ci = new LinkedHashMap<>();
                    ci.put("itemId", itemId);
                    ci.put("name",   item.getName());
                    ci.put("price",  item.getPrice());
                    ci.put("img",    item.getImageUrl());
                    ci.put("qty",    1);
                    cart.add(ci);
                }
                session.setAttribute("cart", cart);
                result.put("success", true);
                result.put("cartCount", cartCount(cart));
                break;
            }

            case "update": {
                int itemId = Integer.parseInt(req.getParameter("itemId"));
                int qty    = Integer.parseInt(req.getParameter("qty"));
                cart.removeIf(ci -> (int) ci.get("itemId") == itemId && qty <= 0);
                for (Map<String,Object> ci : cart) {
                    if ((int) ci.get("itemId") == itemId) { ci.put("qty", qty); break; }
                }
                session.setAttribute("cart", cart);
                result.put("success", true);
                result.put("cartCount", cartCount(cart));
                break;
            }

            case "remove": {
                int itemId = Integer.parseInt(req.getParameter("itemId"));
                cart.removeIf(ci -> (int) ci.get("itemId") == itemId);
                session.setAttribute("cart", cart);
                result.put("success", true);
                result.put("cartCount", cartCount(cart));
                break;
            }

            case "clear": {
                session.removeAttribute("cart");
                result.put("success", true);
                result.put("cartCount", 0);
                break;
            }

            case "get": {
                result.put("success", true);
                result.put("cart", cart);
                result.put("cartCount", cartCount(cart));
                break;
            }

            default:
                result.put("success", false);
                result.put("message", "Unknown action");
        }

        res.getWriter().write(gson.toJson(result));
    }

    private int cartCount(List<Map<String,Object>> cart) {
        return cart.stream().mapToInt(ci -> (int) ci.get("qty")).sum();
    }
}

