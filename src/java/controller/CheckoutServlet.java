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
import model.Cart;
import model.Order;
import model.User;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {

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
            out.println("<title>Servlet CheckoutServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CheckoutServlet at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession(false);

        User user = (session != null) ? (User) session.getAttribute("currentUser") : null;

        // 1. Kiểm tra đăng nhập
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        // 2. Xác định nguồn giỏ hàng (Mua ngay hay Giỏ thường)
        String mode = request.getParameter("mode");
        Cart checkoutCart = null;

        if ("buy_now".equals(mode)) {
            checkoutCart = (Cart) session.getAttribute("buyNowCart");
        } else {
            checkoutCart = (Cart) session.getAttribute("cart");
        }

        // 3. Kiểm tra giỏ hàng rỗng
        if (checkoutCart == null || checkoutCart.getTotalQuantity() == 0) {
            session.setAttribute("FLASH_ERROR", "Không có sản phẩm nào để thanh toán.");
            response.sendRedirect(mode != null && mode.equals("buy_now") ? "home" : "cart");
            return;
        }

        // 4. Gửi dữ liệu sang JSP (Dùng biến "currentCart")
        request.setAttribute("currentCart", checkoutCart);
        request.setAttribute("checkoutMode", mode); // Gửi mode sang để form POST biết đường xử lý

        request.getRequestDispatcher("checkout.jsp").forward(request, response);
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
        HttpSession session = request.getSession(false);

        User user = (session != null) ? (User) session.getAttribute("currentUser") : null;

        // 1. Lấy lại mode từ form gửi lên
        String mode = request.getParameter("checkoutMode");
        Cart cartToPay = null;

        if ("buy_now".equals(mode)) {
            cartToPay = (Cart) session.getAttribute("buyNowCart");
        } else {
            cartToPay = (Cart) session.getAttribute("cart");
        }

        if (user == null || cartToPay == null || cartToPay.getTotalQuantity() == 0) {
            response.sendRedirect("cart");
            return;
        }

        try {
            String receiverName = request.getParameter("tenNguoiNhan");
            String phone = request.getParameter("sdt");
            String address = request.getParameter("diaChi");
            String paymentMethod = request.getParameter("phuongThucThanhToan");

            // 2. Gọi DAO đặt hàng
            Order newOrder = orderDAO.placeOrderTransaction(cartToPay, user, receiverName, phone, address, paymentMethod);

            if (newOrder != null) {
                // 3. Xử lý sau khi thành công (Chỉ xóa giỏ tương ứng)
                if ("buy_now".equals(mode)) {
                    session.removeAttribute("buyNowCart");
                    // Giỏ chính ("cart") VẪN GIỮ NGUYÊN -> ĐÚNG LOGIC
                } else {
                    session.removeAttribute("cart"); // Xóa giỏ chính
                }

                request.setAttribute("order", newOrder);
                request.setAttribute("orderItems", cartToPay.getCartDetails());
                request.setAttribute("receiverName", newOrder.getTenNguoiNhan());
                request.setAttribute("shippingAddress", newOrder.getDiaChiGiaoHang());
                request.setAttribute("shippingPhone", newOrder.getSoDienThoai());
                request.setAttribute("paymentMethod", newOrder.getPhuongThucTT());

                request.getRequestDispatcher("order_success.jsp").forward(request, response);
            } else {
                session.setAttribute("FLASH_ERROR", "Đặt hàng thất bại. Vui lòng thử lại.");
                response.sendRedirect("checkout?mode=" + (mode != null ? mode : ""));
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("FLASH_ERROR", "Lỗi hệ thống khi xử lý thanh toán.");
            response.sendRedirect("checkout");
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
