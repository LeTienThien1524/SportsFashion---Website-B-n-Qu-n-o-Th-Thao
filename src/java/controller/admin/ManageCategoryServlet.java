/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dao.CategoryDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Category;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "ManageCategoryServlet", urlPatterns = {"/admin/manage-category"})
public class ManageCategoryServlet extends HttpServlet {

    private CategoryDAO categoryDAO = new CategoryDAO();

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
            out.println("<title>Servlet ManageCategoryServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ManageCategoryServlet at " + request.getContextPath() + "</h1>");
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

        List<Category> allCategories = categoryDAO.getAllCategories();

        switch (action) {
            case "add":
                request.setAttribute("ALL_CATEGORIES", allCategories);
                request.getRequestDispatcher("add_category.jsp").forward(request, response);
                break;
            case "edit":
                String id = request.getParameter("id");
                Category cat = categoryDAO.getCategoryById(id);
                request.setAttribute("CATEGORY", cat);
                request.setAttribute("ALL_CATEGORIES", allCategories);
                request.getRequestDispatcher("edit_category.jsp").forward(request, response);
                break;

            // ========================================
            // ===== (SỬA) THÊM CASE TÌM KIẾM =====
            // ========================================
            case "search":
                String query = request.getParameter("query");
                // *** BẠN CẦN TẠO HÀM NÀY TRONG CategoryDAO ***
                List<Category> catListSearch = categoryDAO.searchByName(query);
                request.setAttribute("CAT_LIST", catListSearch);
                request.setAttribute("query", query); // Giữ lại từ khóa tìm kiếm
                request.getRequestDispatcher("manage_categories.jsp").forward(request, response);
                break;

            case "list":
            default:
                request.setAttribute("CAT_LIST", allCategories);
                request.getRequestDispatcher("manage_categories.jsp").forward(request, response);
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

        HttpSession session = request.getSession(); // (SỬA) Lấy session

        switch (action) {
            case "doAdd": {
                String maDM = request.getParameter("maDM");
                String tenDM = request.getParameter("tenDM");
                String maDMCha = request.getParameter("maDMCha");

                // (SỬA) BƯỚC 1: KIỂM TRA TRÙNG MÃ DM
                // (Giả sử bạn đã thêm hàm này vào CategoryDAO)
                if (categoryDAO.isCategoryExist(maDM)) {
                    // (SỬA) Báo lỗi qua Session và redirect về trang ADD
                    session.setAttribute("FLASH_ERROR", "Mã danh mục '" + maDM + "' đã tồn tại.");
                    response.sendRedirect("manage-category?action=add");

                } else {
                    // (SỬA) Thêm thành công và báo qua Session
                    if ("".equals(maDMCha)) {
                        maDMCha = null; // Nếu rỗng thì set là NULL
                    }
                    Category newCat = new Category(maDM, tenDM, maDMCha);
                    categoryDAO.insert(newCat);
                    session.setAttribute("FLASH_SUCCESS", "Thêm danh mục thành công!");
                    response.sendRedirect("manage-category");
                }
                break;
            }
            case "doUpdate": {
                String maDM = request.getParameter("maDM");
                String tenDM = request.getParameter("tenDM");
                String maDMCha = request.getParameter("maDMCha");
                if ("".equals(maDMCha)) {
                    maDMCha = null;
                }

                Category updatedCat = new Category(maDM, tenDM, maDMCha);
                categoryDAO.update(updatedCat);
                session.setAttribute("FLASH_SUCCESS", "Cập nhật danh mục thành công!");
                response.sendRedirect("manage-category");
                break;
            }
            case "doDelete": {
                String id = request.getParameter("id");
                categoryDAO.delete(id);
                session.setAttribute("FLASH_SUCCESS", "Xóa danh mục thành công!");
                response.sendRedirect("manage-category");
                break;
            }
            default:
                response.sendRedirect("manage-category");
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
