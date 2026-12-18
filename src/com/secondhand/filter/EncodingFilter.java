package com.secondhand.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/** 统一编码过滤器：解决全站中文乱码 */
public class EncodingFilter implements Filter {
    private String encoding = "utf-8";

    public void init(FilterConfig config) {
        String e = config.getInitParameter("encoding");
        if (e != null && !e.trim().isEmpty()) encoding = e;
    }

    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        req.setCharacterEncoding(encoding);
        resp.setCharacterEncoding(encoding);
        chain.doFilter(req, resp);
    }

    public void destroy() {}
}
