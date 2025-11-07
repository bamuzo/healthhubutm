package com.example.healthhub.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.healthhub.Repo.PersonRepo;

@WebServlet("/admin/person/list")
public class AdminPersonListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("persons", PersonRepo.getAll());
        req.getRequestDispatcher("/WEB-INF/admin/admin_person_list.jsp").forward(req, resp);
    }
}

