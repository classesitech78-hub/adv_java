package org.example;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;

@WebServlet("/generic")
public class GenericServletDemo extends GenericServlet {

    @Override
    public  void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
res.setContentType("text/html");

res.getWriter().println("<h1> hii form generic servelet class</h1>");
    }



}
