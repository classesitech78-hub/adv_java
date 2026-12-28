package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@WebServlet("/life")
public class ServletLifeCycle extends HttpServlet {
    @Override
    public  void init() throws ServletException {
        System.out.println("life cycle servelet is initialized");
    }
    @Override
    protected  void doGet(HttpServletRequest  req, HttpServletResponse res) throws IOException{

        res.setContentType("text/html");
        res.getWriter().println("<h1> hii form the life cycle servlet</h1>");
    }
    @Override
    public void destroy(){
        System.out.println("terminatiing the session");
    }
}
