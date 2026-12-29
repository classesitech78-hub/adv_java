package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/create-cookie")
public class CookieServelt extends HttpServlet {

    protected  void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{

        Cookie cookie = new Cookie("username","khushi");
        cookie.setMaxAge(60*60);
        cookie.setHttpOnly(true);

        Cookie cookie1 = new Cookie("admin","Krishna");
        cookie1.setMaxAge(60 * 60);
        cookie1.setHttpOnly(true);

        res.addCookie(cookie);
        res.addCookie(cookie1);

        res.getWriter().println(
                "Cookie Created Successfully"
        );
    }
}
