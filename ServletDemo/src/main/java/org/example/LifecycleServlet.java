package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.http.HttpRequest;

@WebServlet("/life")
public class LifecycleServlet extends HttpServlet {

    @Override
    public  void init() throws ServletException{
        System.out.println("servlet is initialized");
    }

    @Override
    protected  void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        res.getWriter().println("<h1>Hii form the servelt </h1>");
    }

    @Override
    public  void destroy(){
        System.out.println("terminating the servlet classes objects");
    }


}
