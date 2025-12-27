/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.OrderDAO;
import java.io.IOException;
import java.io.PrintWriter;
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
@WebServlet(name = "CancelOrderServlet", urlPatterns = {"/cancel_order"})
public class CancelOrderServlet extends HttpServlet {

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
            out.println("<title>Servlet CancelOrderServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CancelOrderServlet at " + request.getContextPath() + "</h1>");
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
        processRequest(request, response);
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
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");

        // 1. Kiểm tra đăng nhập
        if (currentUser == null) {
            response.sendRedirect("login");
            return;
        }

        String maDH = request.getParameter("maDH");

        try {
            // 2. Kiểm tra đơn hàng có thuộc về user này không (Bảo mật)
            Order order = orderDAO.getOrderDetailByOrderIdAndUserId(maDH, currentUser.getMaND());

            if (order == null) {
                session.setAttribute("FLASH_ERROR", "Đơn hàng không tồn tại hoặc bạn không có quyền truy cập.");
                response.sendRedirect("account?tab=orders");
                return;
            }

            // 3. Kiểm tra trạng thái có được phép hủy không
            // Chỉ cho hủy khi đang "Chờ xử lý"
            if (!"Chờ xử lý".equals(order.getTrangThai())) {
                session.setAttribute("FLASH_ERROR", "Đơn hàng đã được xử lý, không thể hủy.");
                response.sendRedirect("order_detail?id=" + maDH);
                return;
            }

            // 4. Thực hiện hủy đơn hàng
            // Gọi hàm updateStatus trong OrderDAO
            boolean success = orderDAO.updateStatus(maDH, "Đã hủy");

            if (success) {
                // (Tùy chọn) Nếu lúc đặt hàng bạn đã trừ kho, thì lúc này phải gọi productDAO để cộng lại kho.
                // Nếu lúc đặt chưa trừ kho (chỉ trừ khi Admin duyệt), thì không cần làm gì thêm.

                session.setAttribute("FLASH_SUCCESS", "Đã hủy đơn hàng thành công.");
            } else {
                session.setAttribute("FLASH_ERROR", "Hủy đơn hàng thất bại. Vui lòng thử lại.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("FLASH_ERROR", "Lỗi hệ thống khi hủy đơn hàng.");
        }

        // Quay lại trang chi tiết đơn hàng
        response.sendRedirect("order_detail?id=" + maDH);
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
