/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dao.OrderDAO;
import dao.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Order;
import model.OrderDetail;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "ManageOrderServlet", urlPatterns = {"/admin/manage-order"})
public class ManageOrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAO();
    private ProductDAO productDAO = new ProductDAO();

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
            out.println("<title>Servlet ManageOrderServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ManageOrderServlet at " + request.getContextPath() + "</h1>");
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
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "detail":
                String id = request.getParameter("id");
                Order order = orderDAO.getOrderWithDetails(id);
                request.setAttribute("ORDER_DETAIL", order);
                request.getRequestDispatcher("order_detail.jsp").forward(request, response);
                break;

            case "search":
                String query = request.getParameter("query");
                List<Order> orderListSearch = orderDAO.searchOrders(query);
                request.setAttribute("ORDER_LIST", orderListSearch);
                request.setAttribute("query", query);
                request.getRequestDispatcher("manage_orders.jsp").forward(request, response);
                break;

            case "list":
            default:
                List<Order> orderList = orderDAO.getAllOrdersWithDetails();
                request.setAttribute("ORDER_LIST", orderList);
                request.getRequestDispatcher("manage_orders.jsp").forward(request, response);
                break;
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
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        String maDH = request.getParameter("maDH");
        HttpSession session = request.getSession();

        if ("updateStatus".equals(action)) {
            String newStatus = request.getParameter("trangThai");

            // Nếu người dùng không chọn gì (ví dụ: dropdown bị disable và gửi form)
            if (newStatus == null || maDH == null) {
                response.sendRedirect("manage-order");
                return;
            }

            try {
                // Lấy đơn hàng CŨ (trước khi cập nhật) để biết trạng thái cũ và chi tiết sản phẩm
                Order order = orderDAO.getOrderWithDetails(maDH);
                if (order == null) {
                    session.setAttribute("FLASH_ERROR", "Lỗi: Không tìm thấy đơn hàng.");
                    response.sendRedirect("manage-order");
                    return;
                }
                String oldStatus = order.getTrangThai();

                // ===== LOGIC 1: KIỂM TRA TRẠNG THÁI KHÓA (THEO YÊU CẦU) =====
                // Nếu trạng thái cũ là "Đã giao" hoặc "Đã hủy" -> Không cho cập nhật
                if (oldStatus.equals("Đã giao") || oldStatus.equals("Đã hủy")) {
                    session.setAttribute("FLASH_ERROR", "Đơn hàng đã ở trạng thái \"" + oldStatus + "\", không thể cập nhật.");
                    response.sendRedirect("manage-order?action=detail&id=" + maDH);
                    return; // Dừng xử lý
                }

                // ===== LOGIC 2: KIỂM TRA CHUYỂN TRẠNG THÁI HỢP LỆ (THEO YÊU CẦU) =====
                // (Chờ xử lý) chỉ -> (Đang giao) hoặc (Đã hủy)
                if (oldStatus.equals("Chờ xử lý") && !(newStatus.equals("Đang giao") || newStatus.equals("Đã hủy") || newStatus.equals("Chờ xử lý"))) {
                    session.setAttribute("FLASH_ERROR", "Từ 'Chờ xử lý' chỉ có thể chuyển sang 'Đang giao' hoặc 'Đã hủy'.");
                    response.sendRedirect("manage-order?action=detail&id=" + maDH);
                    return;
                }
                // (Đang giao) chỉ -> (Đã giao) hoặc (Đã hủy)
                if (oldStatus.equals("Đang giao") && !(newStatus.equals("Đã giao") || newStatus.equals("Đã hủy") || newStatus.equals("Đang giao"))) {
                    session.setAttribute("FLASH_ERROR", "Từ 'Đang giao' chỉ có thể chuyển sang 'Đã giao' hoặc 'Đã hủy'.");
                    response.sendRedirect("manage-order?action=detail&id=" + maDH);
                    return;
                }

                // Nếu trạng thái không đổi thì không làm gì cả
                if (oldStatus.equals(newStatus)) {
                    response.sendRedirect("manage-order?action=detail&id=" + maDH);
                    return;
                }

                // ===== LOGIC 3: XỬ LÝ KHO (TRỪ/HOÀN HÀNG THEO YÊU CẦU) =====
                boolean stockLogicSuccess = true;

                // A. Trừ kho: Khi chuyển từ "Chờ xử lý" -> "Đang giao"
                if (oldStatus.equals("Chờ xử lý") && newStatus.equals("Đang giao")) {
                    if (order.getOrderDetails() != null) {
                        for (OrderDetail detail : order.getOrderDetails()) {
                            stockLogicSuccess = productDAO.decreaseStock(detail.getMaSP(), detail.getSize(), detail.getSoLuong());
                            if (!stockLogicSuccess) {
                                // Nếu trừ kho thất bại (hết hàng)
                                session.setAttribute("FLASH_ERROR", "Lỗi trừ kho! Sản phẩm " + detail.getMaSP() + " (Size: " + detail.getSize() + ") không đủ số lượng tồn.");
                                break;
                            }
                        }
                    }
                } // B. Hoàn kho: Khi chuyển từ "Đang giao" -> "Đã hủy"
                else if (oldStatus.equals("Đang giao") && newStatus.equals("Đã hủy")) {
                    if (order.getOrderDetails() != null) {
                        for (OrderDetail detail : order.getOrderDetails()) {
                            // Gọi hàm hoàn kho (không cần kiểm tra vì là cộng thêm)
                            productDAO.increaseStock(detail.getMaSP(), detail.getSize(), detail.getSoLuong());
                        }
                    }
                }

                // ===== LOGIC 4: CẬP NHẬT TRẠNG THÁI TRONG DB =====
                // Chỉ cập nhật nếu logic kho thành công (hoặc không cần xử lý kho)
                if (stockLogicSuccess) {
                    boolean updateSuccess = orderDAO.updateStatus(maDH, newStatus);
                    if (updateSuccess) {
                        session.setAttribute("FLASH_SUCCESS", "Cập nhật trạng thái thành công!");
                    } else {
                        session.setAttribute("FLASH_ERROR", "Cập nhật trạng thái thất bại.");
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
                session.setAttribute("FLASH_ERROR", "Đã xảy ra lỗi hệ thống: " + e.getMessage());
            }

            // Quay lại trang chi tiết sau khi cập nhật
            response.sendRedirect("manage-order?action=detail&id=" + maDH);
        } else {
            response.sendRedirect("manage-order");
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
