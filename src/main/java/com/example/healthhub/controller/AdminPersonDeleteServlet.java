package com.example.healthhub.controller;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.healthhub.Repo.PersonRepo;


@WebServlet("/admin/person/delete")
public class AdminPersonDeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int index = Integer.parseInt(req.getParameter("index"));
        PersonRepo.deleteByIndex(index);
        req.getRequestDispatcher("/WEB-INF/admin/admin_person_list.jsp").forward(req, resp);
    }
}

