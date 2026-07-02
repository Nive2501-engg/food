package com.food.servlet;
import com.food.dao.UserDAO;
import com.food.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/pages/register.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name  = req.getParameter("name").trim();
        String email = req.getParameter("email").trim().toLowerCase();
        String pass  = req.getParameter("password");
        String cpass = req.getParameter("confirmPassword");
        String phone = req.getParameter("phone").trim();
        String addr  = req.getParameter("address").trim();

        if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            req.setAttribute("error", "All fields are required.");
            req.getRequestDispatcher("/pages/register.jsp").forward(req, res); return;
        }
        if (!pass.equals(cpass)) {
            req.setAttribute("error", "Passwords do not match.");
            req.getRequestDispatcher("/pages/register.jsp").forward(req, res); return;
        }
        if (pass.length() < 6) {
            req.setAttribute("error", "Password must be at least 6 characters.");
            req.getRequestDispatcher("/pages/register.jsp").forward(req, res); return;
        }
        if (dao.emailExists(email)) {
            req.setAttribute("error", "Email already registered.");
            req.getRequestDispatcher("/pages/register.jsp").forward(req, res); return;
        }

        User u = new User(name, email, pass, phone, addr, "user");
        if (dao.register(u))
            res.sendRedirect(req.getContextPath() + "/login?registered=true");
        else {
            req.setAttribute("error", "Registration failed. Try again.");
            req.getRequestDispatcher("/pages/register.jsp").forward(req, res);
        }
    }
}

