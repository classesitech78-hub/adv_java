package org.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/student-login")
public class LoginServlet  extends HttpServlet {
    protected  void doPost(HttpServletRequest req, HttpServletResponse res)throws IOException {
        String username = req.getParameter("username");
        String email = req.getParameter("email");
        String password = req.getParameter("password");




        if("admin".equals(username) && "password".equals(password)){
            HttpSession session = req.getSession();
            session.setAttribute("username",username);
            session.setAttribute("email",email);
            session.setAttribute("password",password);
            res.sendRedirect("dashboard");
        }else{
        res.getWriter().println("<h1>Invalid crdentials</h1>");
        }

        }


}
