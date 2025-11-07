package com.example.healthhub.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.example.healthhub.Repo.UsersRepo;

@WebServlet("/login")
public class Login extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Get form inputs
        String username = req.getParameter("username");
        String password = req.getParameter("password");
                
        if (!UsersRepo.userExists(username)) {
            // user not found
            req.setAttribute("error", "User does not exist.");
            req.getRequestDispatcher("/Login.jsp").forward(req, resp);
            return;
        }
        // Validate user credentials
        boolean isValidUser = UsersRepo.validateUser(username, password);
        //error checking cuz it kept returning false
                System.out.println("Username: " + username + ", Password: " + password + " => " + isValidUser);

        if (isValidUser) {
            // Create the session and set attributes
            HttpSession session = req.getSession(true);
            session.setAttribute("username", username);

            String role = UsersRepo.getRoleByUsername(username);
            session.setAttribute("role", role);

            // used ignore case cuz might be different cases
            if ("ADMIN".equalsIgnoreCase(role)) {
                resp.sendRedirect(req.getContextPath() + "/admin/person/list");
            } else {
                resp.sendRedirect(req.getContextPath() + "/home.jsp");
            }
        } else {
            resp.sendRedirect(req.getContextPath() + "/Login.jsp?error=invalid_credentials");
        }
    }
}
