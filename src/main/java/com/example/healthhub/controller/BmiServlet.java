package com.example.healthhub.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.healthhub.Repo.PersonRepo;
import com.example.healthhub.model.Person;


@WebServlet("/BmiServlet")
public class BmiServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get parameters from form
        String name = request.getParameter("name");
        int year = Integer.parseInt(request.getParameter("year"));
        double height = Double.parseDouble(request.getParameter("height"));
        double weight = Double.parseDouble(request.getParameter("weight"));
        String gender = request.getParameter("gender");

        // Create Person object
        Person person = new Person();
        person.setName(name);
        person.setYearOfBirth(year);
        person.setHeight(height);
        person.setWeight(weight);
        person.setGender(gender);
        
        // add to repo
        PersonRepo.add(person);
        System.out.println("Person added: " + person.getName());
        System.out.println("Repo size: " + PersonRepo.getAll().size());
        // Attach object to request
        request.setAttribute("person", person);

        // Forward to JSP page
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp)
        throws javax.servlet.ServletException, java.io.IOException{

          req.getRequestDispatcher("form.html").forward(req, resp);
}
}

