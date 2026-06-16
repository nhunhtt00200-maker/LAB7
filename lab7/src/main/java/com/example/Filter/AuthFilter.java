package com.example.Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;

import com.example.Entity.User;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // allow public resources
        if (uri.contains("/login")
                || uri.contains("/account/sign-in")
                || uri.endsWith(".css")
                || uri.endsWith(".js")) {

            chain.doFilter(request, response);
            return;
        }

        // not logged in
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/account/sign-in");
            return;
        }

        // admin area
        if (uri.contains("/admin/")) {

            if (Boolean.TRUE.equals(user.getAdmin())) {

                System.out.println("[ADMIN LOG] "
                        + user.getFullname()
                        + " -> " + uri);

                chain.doFilter(request, response);

            } else {
                resp.sendRedirect(req.getContextPath() + "/account/sign-in");
            }

            return;
        }

        chain.doFilter(request, response);
    }
}