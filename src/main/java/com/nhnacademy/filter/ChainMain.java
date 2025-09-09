package com.nhnacademy.filter;

import com.nhnacademy.Member;
import com.nhnacademy.Role;

public class ChainMain {
    public static void main(String[] args) {
        Request myPageRequest = new Request("/mypage");
        myPageRequest.put("member",new Member("dk","동균","1234", Role.USER));

        Request adminPageRequest = new Request("/admin");
        adminPageRequest.put("member",new Member("admin","어드민","1234",Role.ADMIN));

        System.out.println("MyPage 요청");
        HttpRequest htp1 = new HttpRequest();
        htp1.doRequest(myPageRequest);

        System.out.println("Admin 요청");
        HttpRequest htp2 = new HttpRequest();
        htp2.doRequest(adminPageRequest);
    }
}
