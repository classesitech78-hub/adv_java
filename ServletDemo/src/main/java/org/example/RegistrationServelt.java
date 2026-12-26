package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/student-register")
public class RegistrationServelt  extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        req.setCharacterEncoding("UTF-8");

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String age = req.getParameter("age");

        res.setContentType("text/html");
        res.getWriter().println("<h1> My name is " + name + "</h1>");
        res.getWriter().println("<p> My email  " + email + "</p>");
        res.getWriter().println("<p> My age is " +age + "</p>");


    }
}
