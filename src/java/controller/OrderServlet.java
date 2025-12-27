/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CartDAO;
import dao.OrderDAO;
import dao.OrderDetailDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Cart;
import model.CartDetail;
import model.Order;
import model.OrderDetail;
import model.User;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "OrderServlet", urlPatterns = {"/order"})
public class OrderServlet extends HttpServlet {

    OrderDAO orderDAO = new OrderDAO();
    OrderDetailDAO orderDetailDAO = new OrderDetailDAO();
    CartDAO cartDAO = new CartDAO();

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
            out.println("<title>Servlet OrderServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet OrderServlet at " + request.getContextPath() + "</h1>");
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
    private void viewOrders(HttpServletRequest request, HttpServletResponse response, int maND) throws ServletException, IOException {
        // Lấy danh sách đơn hàng kèm chi tiết sản phẩm
        var orders = orderDAO.getOrdersByUserWithDetails(maND);
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("checkout.jsp").forward(request, response);
    }

    private void checkout(HttpServletRequest request, HttpServletResponse response, int maND) throws IOException {
        // Lấy giỏ hàng hiện tại của user
        Cart cart = cartDAO.getCartByUserWithDetails(maND);
        if (cart == null || cart.getCartDetails().isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        // Tính tổng tiền
        BigDecimal tongTien = BigDecimal.ZERO;
        for (CartDetail cd : cart.getCartDetails()) {
            tongTien = tongTien.add(cd.getGia().multiply(BigDecimal.valueOf(cd.getSoLuong())));
        }

        // Tạo đơn hàng mới
        Order order = new Order();
        order.setMaDH("DH" + System.currentTimeMillis());
        order.setMaND(maND);
        order.setNgayDat(new Date());
        order.setTrangThai("Chờ xử lý");
        order.setTongTien(tongTien);

        orderDAO.insert(order);

        // Thêm chi tiết đơn hàng từ giỏ hàng
        for (CartDetail cd : cart.getCartDetails()) {
            OrderDetail od = new OrderDetail();
            od.setMaDH(order.getMaDH());
            od.setMaSP(cd.getMaSP());
            od.setSize(cd.getSize());
            od.setSoLuong(cd.getSoLuong());
            od.setGiaBan(cd.getGia());
            orderDetailDAO.insert(od);
        }

        // Cập nhật trạng thái giỏ hàng đã đặt
        cartDAO.updateStatus(cart.getMaGH(), "Đã đặt");

        response.sendRedirect("order");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        User currentUser = (User) session.getAttribute("currentUser");

        if (currentUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if ("checkout".equals(action)) {
            checkout(request, response, currentUser.getMaND());
        } else {
            viewOrders(request, response, currentUser.getMaND());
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
        processRequest(request, response);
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
