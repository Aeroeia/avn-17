package com.aer.common.config.filter;

import com.aer.common.config.filter.wrapper.CustomizeRequestWrapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class RequestWrapperFilter extends OncePerRequestFilter {
    /*
    RequestWrapperFilter过滤器的作用是：
    将原始HTTP请求包装成CustomizeRequestWrapper
    使请求体内容可以被多次读取
    这样设计解决了HTTP请求体只能读取一次的限制，为后续的业务处理提供了便利。


     */
    @Override
    protected void doFilterInternal(final HttpServletRequest request, final HttpServletResponse response, 
                                    final FilterChain filterChain) throws ServletException, IOException {
        CustomizeRequestWrapper requestWrapper = new CustomizeRequestWrapper(request);
        filterChain.doFilter(requestWrapper,response);
    }
}
