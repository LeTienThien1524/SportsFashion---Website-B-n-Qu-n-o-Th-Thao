/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller.admin;

import dao.CategoryDAO;
import dao.ProductDAO;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import model.Category;
import model.Product;
import model.ProductDetail;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(name = "ManageProductServlet", urlPatterns = {"/admin/manage-product"})
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 2, // 2MB
        maxFileSize = 1024 * 1024 * 10, // 10MB
        maxRequestSize = 1024 * 1024 * 50 // 50MB
)
public class ManageProductServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();
    private static final String UPLOAD_DIR = "assets" + File.separator + "image";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        List<Category> categories = categoryDAO.getAllCategories();

        switch (action) {
            case "add":
                request.setAttribute("CAT_LIST", categories);
                request.getRequestDispatcher("add_product.jsp").forward(request, response);
                break;
            case "edit":
                String id = request.getParameter("id");
                Product prod = productDAO.getProductByIdWithDetails(id);
                request.setAttribute("PRODUCT", prod);
                request.setAttribute("CAT_LIST", categories);
                request.getRequestDispatcher("edit_product.jsp").forward(request, response);
                break;
            case "search":
                String query = request.getParameter("query");
                List<Product> prodListSearch = productDAO.searchByName(query);
                request.setAttribute("PROD_LIST", prodListSearch);
                request.setAttribute("query", query);
                request.getRequestDispatcher("manage_products.jsp").forward(request, response);
                break;
            case "list":
            default:
                List<Product> prodList = productDAO.getAllProducts();
                request.setAttribute("PROD_LIST", prodList);
                request.getRequestDispatcher("manage_products.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        switch (action) {
            case "doAdd":
                String maSP = request.getParameter("maSP");
                if (productDAO.isProductExist(maSP)) {
                    session.setAttribute("FLASH_ERROR", "Mã sản phẩm '" + maSP + "' đã tồn tại.");
                    response.sendRedirect("manage-product?action=add");
                } else {
                    handleAddOrUpdate(request, response, false);
                    session.setAttribute("FLASH_SUCCESS", "Thêm sản phẩm thành công!");
                    response.sendRedirect("manage-product");
                }
                break;
            case "doUpdate":
                handleAddOrUpdate(request, response, true);
                session.setAttribute("FLASH_SUCCESS", "Cập nhật sản phẩm thành công!");
                response.sendRedirect("manage-product");
                break;
            case "doDelete":
                String id = request.getParameter("id");
                Product prod = productDAO.getProductById(id);
                if (prod != null) {
                    deleteOldImage(prod.getHinhAnh(), request);
                }
                productDAO.delete(id);
                session.setAttribute("FLASH_SUCCESS", "Xóa sản phẩm thành công!");
                response.sendRedirect("manage-product");
                break;
            default:
                response.sendRedirect("manage-product");
                break;
        }
    }

    private void handleAddOrUpdate(HttpServletRequest request, HttpServletResponse response, boolean isUpdate)
            throws IOException, ServletException {

        // 1. Lấy thông tin cơ bản
        String maSP = request.getParameter("maSP");
        String tenSP = request.getParameter("tenSP");
        String maDM = request.getParameter("maDM");
        BigDecimal gia = new BigDecimal(request.getParameter("gia"));
        String moTa = request.getParameter("moTa");

        // 2. Xử lý Upload Ảnh
        String hinhAnhPath = request.getParameter("hinhAnhCu");
        Part filePart = request.getPart("hinhAnhMoi");
        String fileName = getFileName(filePart);

        if (fileName != null && !fileName.isEmpty()) {
            if (isUpdate && hinhAnhPath != null && !hinhAnhPath.isEmpty()) {
                deleteOldImage(hinhAnhPath, request);
            }
            String applicationPath = request.getServletContext().getRealPath("");
            String uploadFilePath = applicationPath + File.separator + UPLOAD_DIR;
            File uploadDir = new File(uploadFilePath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            filePart.write(uploadFilePath + File.separator + fileName);
            hinhAnhPath = fileName;
        }

        // Nếu tạo mới mà không up ảnh, gán ảnh mặc định (nếu cần)
        if (!isUpdate && (hinhAnhPath == null || hinhAnhPath.isEmpty())) {
            hinhAnhPath = "default_product.png";
        }

        Product product = new Product(maSP, tenSP, maDM, gia, moTa, hinhAnhPath);

        // 3. Lấy chi tiết size/số lượng
        String[] sizes = request.getParameterValues("size");
        String[] soLuongs = request.getParameterValues("soLuong");
        List<ProductDetail> details = new ArrayList<>();

        if (sizes != null && soLuongs != null) {
            for (int i = 0; i < sizes.length; i++) {
                String s = sizes[i].trim();
                String slStr = soLuongs[i].trim();

                // Nếu size trống nhưng là phụ kiện (Logic JS gửi về "Freesize" nhưng check thêm cho chắc)
                if (s.isEmpty()) {
                    s = "Freesize";
                }

                if (!slStr.isEmpty()) {
                    try {
                        int soLuong = Integer.parseInt(slStr);
                        details.add(new ProductDetail(maSP, s, soLuong));
                    } catch (NumberFormatException e) {
                        // Bỏ qua dòng lỗi số lượng
                    }
                }
            }
        }
        product.setDetails(details);

        // 4. Gọi DAO
        if (isUpdate) {
            productDAO.updateProductWithDetails(product);
        } else {
            productDAO.addProductWithDetails(product);
        }
    }

    private void deleteOldImage(String oldFileName, HttpServletRequest request) {
        if (oldFileName == null || oldFileName.isEmpty()) {
            return;
        }
        String applicationPath = request.getServletContext().getRealPath("");
        File oldFile = new File(applicationPath + File.separator + UPLOAD_DIR + File.separator + oldFileName);
        if (oldFile.exists()) {
            oldFile.delete();
        }
    }

    private String getFileName(Part part) {
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf("=") + 2, token.length() - 1);
            }
        }
        return null;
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
