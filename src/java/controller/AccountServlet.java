/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.OrderDAO;
import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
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
@WebServlet(name = "AccountServlet", urlPatterns = {"/account"})
public class AccountServlet extends HttpServlet {

    UserDAO userDAO = new UserDAO();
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
            out.println("<title>Servlet AccountServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AccountServlet at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // 1. Lấy tham số trạng thái từ URL (mặc định là "All")
        String statusFilter = request.getParameter("status");
        if (statusFilter == null || statusFilter.isEmpty()) {
            statusFilter = "All";
        }

        // 2. Lấy danh sách đơn hàng từ DAO (Bạn cần thêm hàm getOrdersByUserIdAndStatus vào DAO hoặc lọc thủ công)
        // Cách đơn giản nhất (Lọc thủ công trong Java để không sửa DAO):
        List<Order> allOrders = orderDAO.getOrdersByUserId(currentUser.getMaND());
        List<Order> filteredOrders = new ArrayList<>();

        if ("All".equals(statusFilter)) {
            filteredOrders = allOrders;
        } else {
            for (Order o : allOrders) {
                if (o.getTrangThai().equalsIgnoreCase(statusFilter)) {
                    filteredOrders.add(o);
                }
            }
        }

        // 3. Gửi dữ liệu sang JSP
        request.setAttribute("orderHistory", filteredOrders);
        request.setAttribute("currentStatus", statusFilter); // Để JSP biết đang ở Tab nào

        request.getRequestDispatcher("/account.jsp").forward(request, response);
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

        if (currentUser == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        if ("updateProfile".equals(action)) {
            String tenND = request.getParameter("tenND");
            String email = request.getParameter("email");
            String sdt = request.getParameter("soDienThoai");
            String diaChi = request.getParameter("diaChi");

            if (userDAO.isEmailExistForAnotherUser(email, currentUser.getMaND())) {
                session.setAttribute("FLASH_ERROR", "Email '" + email + "' đã thuộc về một người dùng khác.");
                response.sendRedirect("account?tab=profile");
                return;
            }

            currentUser.setTenND(tenND);
            currentUser.setEmail(email);
            currentUser.setSoDienThoai(sdt);
            currentUser.setDiaChi(diaChi);

            boolean updateSuccess = userDAO.updateUser(currentUser);

            if (updateSuccess) {
                session.setAttribute("FLASH_SUCCESS", "Cập nhật thông tin thành công!");
                session.setAttribute("currentUser", currentUser);
            } else {
                session.setAttribute("FLASH_ERROR", "Có lỗi xảy ra khi cập nhật thông tin!");
            }
            response.sendRedirect("account?tab=profile");

        } else if ("changePassword".equals(action)) {
            String currentPass = request.getParameter("currentPassword");
            String newPass = request.getParameter("newPassword");
            String confirmPass = request.getParameter("confirmPassword");

            if (!currentUser.getMatKhau().equals(currentPass)) {
                session.setAttribute("FLASH_ERROR", "Mật khẩu hiện tại không đúng!");
                response.sendRedirect("account?tab=security");
                return;
            }

            if (!newPass.equals(confirmPass)) {
                session.setAttribute("FLASH_ERROR", "Mật khẩu mới và xác nhận không khớp!");
                response.sendRedirect("account?tab=security");
                return;
            }

            boolean updateSuccess = userDAO.updatePassword(currentUser.getMaND(), newPass);

            if (updateSuccess) {
                session.setAttribute("FLASH_SUCCESS", "Đổi mật khẩu thành công!");
                currentUser.setMatKhau(newPass);
                session.setAttribute("currentUser", currentUser);
            } else {
                session.setAttribute("FLASH_ERROR", "Có lỗi xảy ra khi đổi mật khẩu!");
            }

            response.sendRedirect("account?tab=security");
        } else {
            response.sendRedirect("account");
        }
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
