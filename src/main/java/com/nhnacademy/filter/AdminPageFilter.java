package com.nhnacademy.filter;

import com.nhnacademy.Member;
import com.nhnacademy.Role;
import java.util.Objects;

public class AdminPageFilter implements Filter{
    @Override
    public void doFilter(Request request,FilterChain filterChain){
        if(request.getPath().equals("/admin")){
            Member member = (Member) request.get("member");
            if(Objects.nonNull(member)){
                if(member.getRole() == Role.ADMIN){
                    System.out.println("path:" + request.getPath() + " : has ADMIN");
                    filterChain.doFilter(request);

                } else {
                    System.out.println("path:" + request.getPath() + " : has not ADMIN");
                }
            }
        } else{
            System.out.println("AdminPageFilter : 다음 필터로 넘김! ");
            filterChain.doFilter(request);
        }
    }
}
