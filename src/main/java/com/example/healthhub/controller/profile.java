package com.example.healthhub.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/profile")
public class profile extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Get the current session without creating a new one
        HttpSession session = req.getSession(false);

        if (session != null && session.getAttribute("username") != null) {
            // User is logged in, forward to profile page
            req.getRequestDispatcher("/profile.jsp").forward(req, resp);
        } else {
            // No valid session, redirect to login page
            resp.sendRedirect(req.getContextPath() + "/Login.jsp?error=not_logged_in");
        }
    }

}