//package com.nhnacademy.filter;
//
//import jakarta.servlet.Filter;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.FilterConfig;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.ServletRequest;
//import jakarta.servlet.ServletResponse;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.logging.Logger;
//
//public class LoginCheckFilter implements Filter {
//    private final List<String> excludeUrls = new ArrayList<>();
//    private final Logger log = Logger.getLogger(LoginCheckFilter.class.getName());
//    @Override
//    public void init(FilterConfig filterConfig)throws ServletException {
//        String[] excludeUrlsArr = filterConfig.getInitParameter("exclude-urls").split("\n");
//        for(String str : excludeUrlsArr){
//            excludeUrls.add(str);
//        }
//    }
//
//    @Override
//    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain filterChain)
//            throws IOException, ServletException {
//        String reqUri = ((HttpServletRequest) req).getRequestURI();
//        for(String str : excludeUrls){
//            if(str.contains(reqUri)){
//                filterChain.doFilter(req,resp);
//                return;
//            }
//        }
//        HttpSession session = ((HttpServletRequest) req).getSession(false);
//        if(session == null){
//            ((HttpServletResponse) resp).sendRedirect("/login.html");
//            log.warning("Redirect!");
//            return;
//        }
//        filterChain.doFilter(req,resp);
//    }
//}
