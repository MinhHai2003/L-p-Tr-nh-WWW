package fit.se.tuan2;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

@WebFilter(filterName = "ResponseFilter", urlPatterns = "/*")
public class ResponseFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Khởi tạo Filter
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        // Tiếp tục chuỗi Filter hoặc chuyển đến Servlet
        chain.doFilter(request, response);

        // Thao tác Response từ Server
        System.out.println("ResponseFilter: Response modified before sending to Client.");
    }

    @Override
    public void destroy() {
        // Hủy Filter
    }
}