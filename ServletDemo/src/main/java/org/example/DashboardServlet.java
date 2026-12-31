package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)throws IOException {

        HttpSession session = req.getSession(false);

        if(session != null && session.getAttribute("username") != null && session.getAttribute("email") != null){
            String name = (String) session.getAttribute("username");
            String email = (String) session.getAttribute("email");
                res.setContentType("text/html");
            res.getWriter().println("<h1> hello " + name + " you email is " + email + "</h1>");
        }
        else{
            res.sendRedirect("login.html");
        }
    }
}
