package com.food.servlet;
import com.food.dao.UserDAO;
import com.food.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        if (s != null && s.getAttribute("loggedUser") != null) {
            redirectByRole(s, req, res); return;
        }
        if ("true".equals(req.getParameter("registered")))
            req.setAttribute("success", "Account created! Please log in.");
        req.getRequestDispatcher("/pages/login.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String email = req.getParameter("email").trim().toLowerCase();
        String pass  = req.getParameter("password");

        if (email.isEmpty() || pass.isEmpty()) {
            req.setAttribute("error", "Email and password are required.");
            req.getRequestDispatcher("/pages/login.jsp").forward(req, res); return;
        }

        User user = dao.login(email, pass);
        if (user != null) {
            HttpSession s = req.getSession(true);
            s.setAttribute("loggedUser", user);
            s.setAttribute("userId",   user.getUserId());
            s.setAttribute("userName", user.getName());
            s.setAttribute("userRole", user.getRole());
            redirectByRole(s, req, res);
        } else {
            req.setAttribute("error", "Invalid email or password.");
            req.getRequestDispatcher("/pages/login.jsp").forward(req, res);
        }
    }

    private void redirectByRole(HttpSession s, HttpServletRequest req,
                                 HttpServletResponse res) throws IOException {
        String role = (String) s.getAttribute("userRole");
        if ("admin".equals(role))
            res.sendRedirect(req.getContextPath() + "/admin/dashboard");
        else
            res.sendRedirect(req.getContextPath() + "/menu");
    }
}