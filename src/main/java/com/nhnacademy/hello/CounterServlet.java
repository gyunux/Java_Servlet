package com.nhnacademy.hello;

import com.nhnacademy.CounterUtils;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class CounterServlet extends HttpServlet {
    private static Logger log = Logger.getLogger(CounterServlet.class.getName());
    private int count;

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse resp){
        CounterUtils.increaseCounter(getServletContext());
        try(PrintWriter writer = resp.getWriter()){
            writer.println("<!DOCTYPE html>");
            writer.println("<html>");
            writer.println("<head>");
            writer.println("<meta charset='utf-8'>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println(String.format("<h1> counter : %s</h1>",getServletContext().getAttribute("counter")));
            writer.println("</body>");
            writer.println("</html>");
        } catch(IOException e){
            log.info(e.getMessage());
        }

    }
//    @Override
//    public void init(ServletConfig config) throws ServletException{
//        super.init(config);
//        count = Integer.parseInt(config.getInitParameter("count"));
//    }
}
