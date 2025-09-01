package fit.se.tuan2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

@WebFilter(filterName = "RequestFilter", urlPatterns = "/*")
public class RequestFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Khởi tạo Filter
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // Chặn Request từ Client
        System.out.println("RequestFilter: Request intercepted before reaching Servlet.");

        // Tiếp tục chuỗi Filter hoặc chuyển đến Servlet
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Hủy Filter
    }
}