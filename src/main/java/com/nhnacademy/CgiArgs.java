package com.nhnacademy;

import com.beust.jcommander.Parameter;

public class CgiArgs {

    @Parameter(names = {"-content-type"})
    private String contentType = "text/html";

    @Parameter(names = {"-method","method"})
    private String method = "get";

    @Parameter(names ={"-query-string"} )
    private String queryString = "?page=2&id=marco";

    @Parameter(names = {"-server-name"})
    private String serverName = "my-server";

    @Parameter(names = {"-server-port"})
    private String port = "8080";

    @Parameter(names = {"-path"})
    private String path = "/index.html";

    @Parameter(names = {"-body"})
    private String body = "hello";

    public String getContentType() {
        return contentType;
    }

    public String getMethod() {
        return method;
    }

    public String getQueryString() {
        return queryString;
    }

    public String getServerName() {
        return serverName;
    }

    public String getPort() {
        return port;
    }

    public String getPath() {
        return path;
    }

    public String getBody() {
        return body;
    }

}
