package com.food.servlet;
import com.food.dao.MenuDAO;
import com.food.model.FoodItem;
import com.google.gson.Gson;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    private final MenuDAO dao  = new MenuDAO();
    private final Gson    gson = new Gson();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String format   = req.getParameter("format");   // "json" for AJAX
        String catParam = req.getParameter("category");

        List<FoodItem> items;
        if (catParam != null && !catParam.isEmpty() && !catParam.equals("0")) {
            items = dao.getItemsByCategory(Integer.parseInt(catParam));
        } else {
            items = dao.getAllItems();
        }

        if ("json".equals(format)) {
            // AJAX response — return JSON
            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            res.getWriter().write(gson.toJson(items));
        } else {
            // Normal page load — forward to JSP
            req.setAttribute("menuItems",  items);
            req.setAttribute("categories", dao.getCategories());
            req.getRequestDispatcher("/pages/menu.jsp").forward(req, res);
        }
    }
}

