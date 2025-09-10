package com.nhnacademy.hello;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.logging.Logger;

@WebServlet(
        name="loginServlet",
        urlPatterns = "/login",
        initParams = {
                @WebInitParam(name="id",value="admin"),
                @WebInitParam(name="pwd",value="1234")
        }
)
public class LoginServlet extends HttpServlet {
    private Logger log = Logger.getLogger(LoginServlet.class.getName());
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
            //resp.sendRedirect("http://localhost:8080/login.html");
            log.warning("아이디/패스워드가 일치하지 않습니다.");
            RequestDispatcher rd = req.getRequestDispatcher("/login.html");
            rd.forward(req,resp);
            log.warning("id: " + reqId);
        }
    }
}
