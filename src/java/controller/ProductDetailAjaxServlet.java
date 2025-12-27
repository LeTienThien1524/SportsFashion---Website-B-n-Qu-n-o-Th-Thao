package controller;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import dao.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Product;
import model.ProductDetail;

/**
 *
 * @author Le Tien Thien
 */
@WebServlet(urlPatterns = {"/get_product_details"})
public class ProductDetailAjaxServlet extends HttpServlet {

    ProductDAO productDAO = new ProductDAO();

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
            out.println("<title>Servlet ProductDetailAjaxServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductDetailAjaxServlet at " + request.getContextPath() + "</h1>");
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
        // 1. Thiết lập phản hồi là JSON và encoding UTF-8
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String productId = request.getParameter("pid");
        PrintWriter out = response.getWriter();

        // Sử dụng StringBuilder để xây dựng chuỗi JSON
        StringBuilder jsonBuilder = new StringBuilder();

        try {
            Product product = productDAO.getProductByIdWithDetails(productId);

            if (product != null) {
                // Tái tạo HashMap tồn kho thực tế từ ProductDetails
                Map<String, Integer> stockMap = new java.util.HashMap<>();
                if (product.getDetails() != null) {
                    for (ProductDetail detail : product.getDetails()) {
                        stockMap.put(detail.getSize(), detail.getSoLuong());
                    }
                }

                // Tái tạo logic phân loại size
                String tenSPUpper = product.getTenSP().toUpperCase();
                List<String> sizeList = new ArrayList<>();

                // Logic phân loại size (như trong product_detail.jsp)
                if (tenSPUpper.contains("GIÀY") || tenSPUpper.contains("GIAY")
                        || tenSPUpper.contains("SHOE") || tenSPUpper.contains("SNEAKER")
                        || tenSPUpper.contains("BOOT")) {
                    sizeList = List.of("36", "37", "38", "39", "40", "41", "42", "43", "44");
                } else if (tenSPUpper.contains("ÁO") || tenSPUpper.contains("AO")
                        || tenSPUpper.contains("SHIRT") || tenSPUpper.contains("JERSEY")
                        || tenSPUpper.contains("HOODIE") || tenSPUpper.contains("JACKET")
                        || tenSPUpper.contains("QUẦN") || tenSPUpper.contains("QUAN")
                        || tenSPUpper.contains("SHORT") || tenSPUpper.contains("PANTS")
                        || tenSPUpper.contains("TROUSERS")) {
                    sizeList = List.of("S", "M", "L", "XL", "XXL");
                } else {
                    sizeList = List.of("Freesize");
                }

                // Bắt đầu xây dựng JSON thủ công: {"sizeStock": [ ... ]}
                jsonBuilder.append("{\"sizeStock\": [");

                for (int i = 0; i < sizeList.size(); i++) {
                    String sizeOption = sizeList.get(i);
                    int soLuong = stockMap.getOrDefault(sizeOption, 0);

                    // Tạo đối tượng JSON cho mỗi size: {"size": "S", "stock": 5}
                    jsonBuilder.append("{");
                    jsonBuilder.append("\"size\": \"").append(sizeOption).append("\",");
                    jsonBuilder.append("\"stock\": ").append(soLuong);
                    jsonBuilder.append("}");

                    // Thêm dấu phẩy nếu không phải là phần tử cuối cùng
                    if (i < sizeList.size() - 1) {
                        jsonBuilder.append(",");
                    }
                }

                jsonBuilder.append("]}"); // Kết thúc mảng sizeStock và đối tượng JSON

                // Gửi chuỗi JSON đã tạo về trình duyệt
                out.print(jsonBuilder.toString());

            } else {
                // Sản phẩm không tìm thấy
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"error\": \"Product not found\"}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Xử lý lỗi server
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Internal server error\"}");
        } finally {
            out.flush();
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
