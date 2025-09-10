package com.nhnacademy;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.logging.Logger;

@WebListener
public class CounterListener implements ServletContextListener {
    private Logger log = Logger.getLogger(CounterListener.class.getName());
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();
        String fileName = servletContext.getInitParameter("counterFileName");
        String filePath = "/WEB-INF/classes/" + fileName;
        String realFilePath = servletContext.getRealPath(filePath);

        File file = new File(realFilePath);
        if(file.exists()){
            try(
                    FileInputStream fileInputStream = new FileInputStream(file);
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    BufferedReader br = new BufferedReader(inputStreamReader);
                    ) {
                long c = Long.parseLong(br.readLine());
                servletContext.setAttribute("counter",c);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContext sc = sce.getServletContext();
        String fileName = sc.getInitParameter("counterFileName");
        String filePath = "/WEB-INF/classes/" + fileName;
        String realFilePath = sc.getRealPath(filePath);

        try(
                FileOutputStream fileOutputStream = new FileOutputStream(realFilePath);
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream,StandardCharsets.UTF_8);
                BufferedWriter fw = new BufferedWriter(outputStreamWriter);
        ){
            fw.write( String.valueOf(sc.getAttribute("counter")));
            log.warning(String.valueOf(sc.getAttribute("counter")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
