/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CategoryDAO;
import dao.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Category;
import model.Product;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "ProductServlet", urlPatterns = {"/product"})
public class ProductServlet extends HttpServlet {

    ProductDAO productDAO = new ProductDAO();
    CategoryDAO categoryDAO = new CategoryDAO();

    // ===== THÊM MỚI: Đặt số sản phẩm mỗi trang =====
    private static final int PAGE_SIZE = 12; // 12 sản phẩm mỗi trang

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
            out.println("<title>Servlet ProductServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductServlet at " + request.getContextPath() + "</h1>");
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

        try {
            // 1. Lấy tất cả các tham số lọc
            String categoryId = request.getParameter("cid");
            String priceRange = request.getParameter("priceRange");
            String[] sizes = request.getParameterValues("size");

            // ===== SỬA 1: LẤY SỐ TRANG (page) =====
            String pageStr = request.getParameter("page");
            int pageIndex = 1; // Mặc định là trang 1
            if (pageStr != null && !pageStr.isEmpty()) {
                try {
                    pageIndex = Integer.parseInt(pageStr);
                } catch (NumberFormatException e) {
                    pageIndex = 1;
                }
            }

            // 2. Gọi DAO hàm ĐẾM
            int totalItems = productDAO.getFilteredProductsCount(categoryId, priceRange, sizes);

            // 3. Tính toán số trang
            int totalPages = (int) Math.ceil((double) totalItems / PAGE_SIZE);

            // 4. Gọi DAO hàm LẤY SẢN PHẨM (đã thêm pageIndex và PAGE_SIZE)
            List<Product> listProducts = productDAO.getFilteredProducts(categoryId, priceRange, sizes, pageIndex, PAGE_SIZE);

            // 5. Lấy danh sách danh mục (cho sidebar)
            List<Category> listCategories = categoryDAO.getAllCategories();

            // 6. Gửi TẤT CẢ dữ liệu sang JSP
            request.setAttribute("listProducts", listProducts);
            request.setAttribute("listCategoriesForFilter", listCategories);

            // 7. Gửi dữ liệu PHÂN TRANG
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("currentPage", pageIndex);

            // 8. Gửi lại các giá trị đã lọc (để giữ "sticky")
            request.setAttribute("selectedCid", categoryId);
            request.setAttribute("selectedPriceRange", priceRange);
            Set<String> selectedSizes = (sizes != null)
                    ? new HashSet<>(Arrays.asList(sizes)) : Collections.emptySet();
            request.setAttribute("selectedSizes", selectedSizes);

            request.getRequestDispatcher("product.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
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
