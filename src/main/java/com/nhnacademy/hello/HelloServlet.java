package com.nhnacademy.hello;

import com.nhnacademy.CounterUtils;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Objects;
import java.util.logging.Logger;

public class HelloServlet extends HttpServlet {
    private static Logger log = Logger.getLogger(HelloServlet.class.getName());
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp){
        CounterUtils.increaseCounter(getServletContext());
        resp.setCharacterEncoding("utf-8");
        String title = getServletConfig().getInitParameter("title");
        String name = getServletConfig().getInitParameter("name");
        String url = getServletContext().getInitParameter("url");

        if(Objects.isNull(title)){
            title = "Mr.";
        }
        if(Objects.isNull(name)){
            name = "marco";
        }
        try(PrintWriter writer = resp.getWriter()){
            writer.println("<!DOCTYPE html>");
            writer.println("<html>");
            writer.println("<head>");
            writer.println("<meta charset='utf-8'>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println("<h1>hello servlet!</h1>");
            writer.println("<h1>안녕 서블릿!</h1>");
            writer.println(String.format("<h1>Hello, %s %s</h1>",title,name));
            writer.println(String.format("<h1> counter : %s</h1>",getServletContext().getAttribute("counter")));
            writer.printf("url:%s\n",url);
            writer.println("</body>");
            writer.println("</html>");
        } catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void init(ServletConfig config) throws ServletException{
        log.info("before init!");
        super.init(config);
    }

    @Override
    protected void service(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {
        log.info("before service!");
        super.service(req,resp);
    }

    @Override
    public void destroy(){
        log.info("before destroy!");
        super.destroy();
    }
}
