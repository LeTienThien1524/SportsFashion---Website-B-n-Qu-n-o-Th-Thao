/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Filter.java to edit this template
 */
package filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;

// Filter này chỉ áp dụng cho các URL bắt đầu bằng /admin/
@WebFilter(urlPatterns = {"/admin/*"})
public class AdminAuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Không cần code
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false); // Lấy session, không tạo mới

        User currentUser = (session != null) ? (User) session.getAttribute("currentUser") : null;
        String userRole = (currentUser != null) ? currentUser.getQuyen() : null;

        if (userRole != null && "Admin".equalsIgnoreCase(userRole.trim())) {
            // 1. Nếu đúng là Admin, cho phép đi tiếp
            chain.doFilter(request, response);
        } else {
            // 2. Nếu không phải Admin (hoặc chưa đăng nhập)

            // Sửa lỗi NullPointerException (từ lần trước)
            if (session == null) {
                session = httpRequest.getSession(true);
            }

            // Lưu lại nơi họ định đến
            session.setAttribute("redirectUrl", httpRequest.getRequestURI());

            // Chuyển hướng về trang login (bên ngoài /admin/)
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
        // Không cần code
    }
}
