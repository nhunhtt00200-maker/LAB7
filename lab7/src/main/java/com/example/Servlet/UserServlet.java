package com.example.Servlet;

import java.io.IOException;

import com.example.Dao.UserManager;
import com.example.Entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/user/login")
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String id = req.getParameter("username");
        String pw = req.getParameter("password");

        try {
            UserManager dao = new UserManager();
            User user = dao.findById(id);

            if (user == null) {
                req.setAttribute("message", "Sai tên đăng nhập!");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }

            if (user.getPassword() == null || !user.getPassword().equals(pw)) {
                req.setAttribute("message", "Sai mật khẩu!");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }

            req.getSession().setAttribute("user", user);

            resp.sendRedirect(req.getContextPath() + "/index.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("message", "Lỗi hệ thống!");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}