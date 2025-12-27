/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dao.CategoryDAO;
import dao.OrderDAO;
import dao.ProductDAO;
import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.servlet.RequestDispatcher;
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
@WebServlet(name = "DashboardServlet", urlPatterns = {"/admin/dashboard"})
public class DashboardServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();
    private ProductDAO productDAO = new ProductDAO();
    private OrderDAO orderDAO = new OrderDAO();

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
            out.println("<title>Servlet DashboardServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet DashboardServlet at " + request.getContextPath() + "</h1>");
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

        // 1. Lấy dữ liệu từ DAO
        // (Các thẻ này không cần thay đổi logic)
        int totalUsers = userDAO.getAllUsers().size();
        int totalCategories = categoryDAO.getAllCategories().size();
        int totalProducts = productDAO.getAllProducts().size();

        // ===== (SỬA LOGIC TÍNH TOÁN) =====
        // Sửa: Chỉ đếm các đơn hàng "Đã giao"
        int totalOrders = orderDAO.countCompletedOrders();

        // Sửa: Chỉ tính tổng doanh thu của các đơn "Đã giao"
        BigDecimal totalRevenue = orderDAO.getTotalCompletedRevenue();

        // (Giữ nguyên)
        NumberFormat currencyVN = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        String formattedRevenue = currencyVN.format(totalRevenue);

        // (Giữ nguyên) Đơn hàng gần đây vẫn hiển thị tất cả
        List<Order> recentOrders = orderDAO.getRecentOrders(5);

        // (Giữ nguyên) Hàm DAO đã được sửa để chỉ lấy đơn "Đã giao"
        Map<Integer, Double> monthlyRevenue = orderDAO.getMonthlyRevenue();

        // ===== BẮT ĐẦU PHẦN CHO BIỂU ĐỒ TRÒN =====
        List<String> categoryNames = new ArrayList<>();
        List<Integer> categoryCounts = new ArrayList<>();
        try {
            // (Giữ nguyên) Hàm DAO đã được sửa để chỉ lấy đơn "Đã giao"
            Map<String, Integer> orderCountMap = orderDAO.getOrderCountPerCategory();

            if (orderCountMap != null) {
                categoryNames = new ArrayList<>(orderCountMap.keySet());
                categoryCounts = new ArrayList<>(orderCountMap.values());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. Đặt dữ liệu vào request scope để JSP
        request.setAttribute("totalUsers", totalUsers);
        request.setAttribute("totalCategories", totalCategories);
        request.setAttribute("totalProducts", totalProducts);
        // Gửi đi dữ liệu đã được tính toán lại
        request.setAttribute("totalOrders", totalOrders);
        request.setAttribute("formattedRevenue", formattedRevenue);
        request.setAttribute("recentOrders", recentOrders);
        request.setAttribute("monthlyRevenue", monthlyRevenue);
        request.setAttribute("categoryNamesList", categoryNames);
        request.setAttribute("categoryOrderCounts", categoryCounts);

        // 3. Forward sang dashboard.jsp
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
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
