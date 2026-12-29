package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/read-cookies")
public class ReadCookiesServelt extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{

        Cookie [] cookies = req.getCookies();

        res.setContentType("text/html");

        if(cookies != null){
            for (int i = 0;i<cookies.length;i++){
                res.getWriter().println("<h1> " + cookies[i].getName() +"  " + cookies[i].getValue() +"</h1>");

            }
        }
    }
}
