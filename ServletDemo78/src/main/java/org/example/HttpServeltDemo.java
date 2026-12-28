package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
@WebServlet("/httpdemo")
public class HttpServeltDemo extends HttpServlet {

    protected  void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        res.getWriter().println("<h1> hii form the life HTTP servelt demot</h1>");
    }
}
