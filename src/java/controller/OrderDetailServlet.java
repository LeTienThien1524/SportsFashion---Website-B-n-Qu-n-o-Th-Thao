/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.OrderDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Order;
import model.User;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "OrderDetailServlet", urlPatterns = {"/order_detail"})
public class OrderDetailServlet extends HttpServlet {

    OrderDAO orderDAO = new OrderDAO();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet OrderDetailServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderDetailServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");

        // 1. Kiểm tra đăng nhập
        if (currentUser == null) {
            session.setAttribute("FLASH_ERROR", "Bạn cần đăng nhập để xem chi tiết đơn hàng.");
            response.sendRedirect("login");
            return;
        }

        String maDH = request.getParameter("id");

        // 2. Kiểm tra mã đơn hàng
        if (maDH == null || maDH.trim().isEmpty()) {
            session.setAttribute("FLASH_ERROR", "Không tìm thấy mã đơn hàng.");
            response.sendRedirect("account?tab=orders");
            return;
        }

        try {
            // 3. Lấy chi tiết đơn hàng
            Order order = orderDAO.getOrderDetailByOrderIdAndUserId(maDH, currentUser.getMaND());

            if (order != null) {
                // Lấy thông tin giao hàng gốc từ Database (để giữ lại Phương thức TT, Phí vận chuyển...)
                Map<String, String> shippingInfo = orderDAO.getShippingInfo(maDH);

                // --- [THAY ĐỔI] GHI ĐÈ BẰNG THÔNG TIN TÀI KHOẢN HIỆN TẠI ---
                // Theo yêu cầu: Hiển thị thông tin cá nhân từ tài khoản
                if (currentUser != null) {
                    shippingInfo.put("tenNguoiNhan", currentUser.getTenND());
                    shippingInfo.put("sdt", currentUser.getSoDienThoai());
                    shippingInfo.put("diaChi", currentUser.getDiaChi());
                }
                // -----------------------------------------------------------

                request.setAttribute("order", order);
                request.setAttribute("shippingInfo", shippingInfo);

                request.getRequestDispatcher("order_detail.jsp").forward(request, response);
            } else {
                session.setAttribute("FLASH_ERROR", "Đơn hàng không tồn tại hoặc bạn không có quyền truy cập.");
                response.sendRedirect("account?tab=orders");
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("FLASH_ERROR", "Lỗi hệ thống khi tải chi tiết đơn hàng.");
            response.sendRedirect("account?tab=orders");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
