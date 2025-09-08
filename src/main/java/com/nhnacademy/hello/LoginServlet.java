package com.nhnacademy.hello;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        if(session == null){
            resp.sendRedirect("http://localhost:8080/login.html");
        } else{
            resp.sendRedirect("http://localhost:8080/loginsuccess.html");
        }
    }

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException{
        String initId = getServletConfig().getInitParameter("id");
        String initPassword = getServletConfig().getInitParameter("password");

        String reqId = req.getParameter("userId");
        String reqPwd = req.getParameter("pwd");

        if(initId.equals(reqId) && initPassword.equals(reqPwd)){
            HttpSession session = req.getSession(true);
            session.setAttribute("userId",reqId);
            resp.sendRedirect("http://localhost:8080/login");

        } else {
            resp.sendRedirect("http://localhost:8080/login.html");
        }
    }
}
