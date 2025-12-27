/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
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
@WebServlet(name = "ManageUserServlet", urlPatterns = {"/admin/manage-user"})
public class ManageUserServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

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
            out.println("<title>Servlet UserServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet UserServlet at " + request.getContextPath() + "</h1>");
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
            case "add":
                // Chuyển đến trang JSP để hiển thị form
                request.getRequestDispatcher("add_user.jsp").forward(request, response);
                break;
            case "edit":
                // Lấy ID user, tìm user, gửi sang form edit
                int id = Integer.parseInt(request.getParameter("id"));
                User user = userDAO.getUserById(id);
                request.setAttribute("USER", user);
                request.getRequestDispatcher("edit_user.jsp").forward(request, response);
                break;
            case "search":
                String query = request.getParameter("query");
                List<User> userListSearch = userDAO.searchUsers(query);
                request.setAttribute("USER_LIST", userListSearch);
                request.setAttribute("query", query);
                request.getRequestDispatcher("manage_users.jsp").forward(request, response);
                break;

            case "list":
            default:
                // Lấy danh sách và hiển thị
                List<User> userList = userDAO.getAllUsers();
                request.setAttribute("USER_LIST", userList);
                request.getRequestDispatcher("manage_users.jsp").forward(request, response);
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

        HttpSession session = request.getSession();

        switch (action) {
            case "doAdd": {
                String tenND = request.getParameter("tenND");
                String matKhau = request.getParameter("matKhau");
                String email = request.getParameter("email");
                String soDienThoai = request.getParameter("soDienThoai");
                String diaChi = request.getParameter("diaChi");
                String quyen = request.getParameter("quyen");

                if (userDAO.isEmailExist(email)) {
                    session.setAttribute("FLASH_ERROR", "Email '" + email + "' đã tồn tại. Vui lòng dùng email khác.");
                    response.sendRedirect("manage-user?action=add");
                } else {
                    User newUser = new User(0, tenND, matKhau, email, soDienThoai, diaChi, quyen);
                    userDAO.register(newUser);
                    session.setAttribute("FLASH_SUCCESS", "Thêm người dùng thành công!");
                    response.sendRedirect("manage-user");
                }
                break;
            }

            case "doUpdate": {
                int maND = Integer.parseInt(request.getParameter("maND"));
                String tenND = request.getParameter("tenND");
                String email = request.getParameter("email");
                String soDienThoai = request.getParameter("soDienThoai");
                String diaChi = request.getParameter("diaChi");
                String quyen = request.getParameter("quyen");

                // BƯỚC 1: KIỂM TRA EMAIL TRÙNG VỚI NGƯỜI KHÁC?
                // (Bạn cần thêm hàm isEmailExistsForAnotherUser vào DAO)
                if (userDAO.isEmailExistForAnotherUser(email, maND)) {

                    // BƯỚC 2A: Báo lỗi và chuyển hướng về trang EDIT
                    session.setAttribute("FLASH_ERROR", "Email '" + email + "' đã thuộc về một người dùng khác.");
                    // Chuyển hướng về đúng trang edit của user đó
                    response.sendRedirect("manage-user?action=edit&id=" + maND);

                } else {
                    // BƯỚC 2B: Email hợp lệ, tiến hành cập nhật
                    User oldUser = userDAO.getUserById(maND);
                    User updatedUser = new User(maND, tenND, oldUser.getMatKhau(), email, soDienThoai, diaChi, quyen);
                    userDAO.updateUser(updatedUser);

                    session.setAttribute("FLASH_SUCCESS", "Cập nhật người dùng thành công!");
                    response.sendRedirect("manage-user");
                }
                break;
            }

            case "doDelete": {
                int id = Integer.parseInt(request.getParameter("id"));

                // KIỂM TRA NGƯỜI DÙNG CÓ ĐƠN HÀNG KHÔNG
                if (userDAO.hasOrders(id)) {
                    session.setAttribute("FLASH_ERROR", "Không thể xóa người dùng vì đã phát sinh đơn hàng!");
                    response.sendRedirect("manage-user");
                    break;
                }

                // Không có đơn hàng => cho phép xóa
                userDAO.delete(id);
                session.setAttribute("FLASH_SUCCESS", "Xóa người dùng thành công!");
                response.sendRedirect("manage-user");
                break;
            }

            default:
                response.sendRedirect("manage-user");
                break;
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
