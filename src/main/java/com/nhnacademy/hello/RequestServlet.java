package com.nhnacademy.hello;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Objects;
import java.util.logging.Logger;

public class RequestServlet extends HttpServlet {
    private static Logger log = Logger.getLogger(RequestServlet.class.getName());

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        log.info(String.valueOf(resp.getBufferSize()));
        resp.setBufferSize(1024);

        resp.setContentType("text/plain");
        resp.setCharacterEncoding("UTF-8");

        try(PrintWriter out = resp.getWriter()){

            out.println("locale=" + req.getLocale());
            out.println("parameter name=" + req.getParameter("name"));
            //out.flush();
            //out.close();

            String userId = req.getParameter("userId");
            log.info(userId);
            if (userId == null || userId.isEmpty()) {
                resp.reset();

                resp.setStatus(500);
                resp.sendError(500, "name is empty");
                return;
            }

            String redirect = req.getParameter("redirect");
            if(Objects.nonNull(redirect)){
                String finalRedirectUrl = redirect + "?userId=" + userId;
                resp.sendRedirect(finalRedirectUrl);
                return;
            }

            out.println("method=" + req.getMethod());
            out.println("request uri=" + req.getRequestURI());

            resp.resetBuffer();

            out.println("User-Agent header=" + req.getHeader("User-Agent"));

        }catch (Exception e){
            log.info(e.getMessage());
        }
    }
}
