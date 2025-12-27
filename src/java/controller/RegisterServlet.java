/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.User;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "RegisterServlet", urlPatterns = {"/register"})
public class RegisterServlet extends HttpServlet {

    UserDAO userDAO = new UserDAO();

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
            out.println("<title>Servlet RegisterServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RegisterServlet at " + request.getContextPath() + "</h1>");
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
        request.getRequestDispatcher("/register.jsp").forward(request, response);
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

        String tenND = request.getParameter("TenND");
        String matKhau = request.getParameter("MatKhau");
        String email = request.getParameter("Email");
        String soDienThoai = request.getParameter("SoDienThoai");
        String diaChi = request.getParameter("DiaChi");
        String quyen = "Khách hàng";

        if (userDAO.isEmailExist(email)) {
            request.setAttribute("errorMessage", "Email '" + email + "' đã được sử dụng. Vui lòng chọn email khác.");

            // ===== SỬA LỖI 2: Gửi lại thông tin đã nhập (Sticky form) =====
            request.setAttribute("TenND_Input", tenND);
            request.setAttribute("Email_Input", email);
            request.setAttribute("SoDienThoai_Input", soDienThoai);
            request.setAttribute("DiaChi_Input", diaChi);
            // ==========================================================

            request.getRequestDispatcher("register.jsp").forward(request, response);
            return; // Dừng xử lý
        }

        // (Giả sử bạn có model User)
        User newUser = new User(0, tenND, matKhau, email, soDienThoai, diaChi, quyen);

        boolean registerSuccess = userDAO.register(newUser);

        if (registerSuccess) {
            HttpSession session = request.getSession();
            session.setAttribute("successMessage", "Đăng ký thành công! Vui lòng đăng nhập.");

            // ===== SỬA LỖI 1: Chuyển hướng đến Servlet /login =====
            response.sendRedirect("login");

        } else {
            request.setAttribute("errorMessage", "Đã có lỗi xảy ra trong quá trình đăng ký. Vui lòng thử lại.");

            // ===== SỬA LỖI 2 (Lặp lại): Gửi lại thông tin đã nhập =====
            request.setAttribute("TenND_Input", tenND);
            request.setAttribute("Email_Input", email);
            request.setAttribute("SoDienThoai_Input", soDienThoai);
            request.setAttribute("DiaChi_Input", diaChi);
            // =====================================================

            request.getRequestDispatcher("register.jsp").forward(request, response);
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
