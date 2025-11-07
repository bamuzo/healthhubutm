package com.example.healthhub.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.healthhub.Repo.PersonRepo;
import com.example.healthhub.model.Person;

@WebServlet("/admin/person/view")
public class AdminPersonViewServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String id = req.getParameter("id");
        int index = Integer.parseInt(id);
        Person p = PersonRepo.findByIndex(index);
        req.setAttribute("person", p);
        req.setAttribute("index", index);
        req.getRequestDispatcher("/WEB-INF/admin/admin_person_view.jsp").forward(req, resp);
    }
}

