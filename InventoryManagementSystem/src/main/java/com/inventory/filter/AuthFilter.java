package com.inventory.filter;

import java.io.IOException;

import com.inventory.model.User;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthFilter implements Filter {

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI();

        if(path.contains("login") || path.contains("register")){
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            res.sendRedirect("login");
            return;
        }

        User user = (User) session.getAttribute("user");

        if(path.contains("delete") && !"ADMIN".equals(user.getRole())){
            res.getWriter().println("Access Denied!");
            return;
        }

        chain.doFilter(request, response);
    }
}