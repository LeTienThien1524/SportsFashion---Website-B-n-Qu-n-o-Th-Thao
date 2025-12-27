/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.CategoryDAO;
import dao.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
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
@WebServlet(name = "HomeServlet", urlPatterns = {"/home", ""})
public class HomeServlet extends HttpServlet {

    ProductDAO productDAO = new ProductDAO();
    CategoryDAO categoryDAO = new CategoryDAO();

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
            out.println("<title>Servlet HomeServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet HomeServlet at " + request.getContextPath() + "</h1>");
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
            // 1. Lấy danh sách danh mục cho menu (Giả sử tên phương thức là vầy)
            //List<Category> listCategories = categoryDAO.getAllCategories();

            // 2. Lấy danh sách danh mục nổi bật
            List<Category> listFeaturedCategories = categoryDAO.getFeaturedCategories();

            // 3. Lấy danh sách sản phẩm mới
            List<Product> listNewProducts = productDAO.getNewProducts();

            // 4. Lấy sản phẩm bán chạy (Dùng LinkedHashMap như bạn import để giữ thứ tự danh mục)
            Map<Category, List<Product>> bestSellingMap = productDAO.getBestSellingProductsByCategory();

            // 5. Lấy sản phẩm Flash Sale
            List<Product> listFlashSale = productDAO.getFlashSaleProducts();

            // --- Đẩy dữ liệu sang JSP (View) ---
            //request.setAttribute("listCategories", listCategories);
            request.setAttribute("listFeaturedCategories", listFeaturedCategories);
            request.setAttribute("listNewProducts", listNewProducts);
            request.setAttribute("bestSellingMap", bestSellingMap);
            request.setAttribute("listFlashSale", listFlashSale);

            // 6. Chuyển tiếp (forward) request sang file index.jsp
            // (Vì file JSP của bạn tên là index.jsp)
            request.getRequestDispatcher("index.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            // TODO: Chuyển hướng đến một trang lỗi thân thiện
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
        // Hầu hết trang chủ không xử lý POST, nhưng nếu có, hãy gọi doGet
        doGet(request, response);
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
