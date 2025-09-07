package com.nhnacademy.hello;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

public class MultipleServlet extends HttpServlet {
    private static final Logger log = Logger.getLogger(MultipleServlet.class.getName());

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        String[] html = req.getParameterValues("choice");
        String url = getServletContext().getInitParameter("url");
        try(PrintWriter pr = resp.getWriter()){
            pr.println(String.join(",",html));
            pr.printf("url:%s\n",url);
        } catch(IOException e){
            log.info(e.getMessage());
        }
    }


}
