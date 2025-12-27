package controller;

import dao.CartDAO;
import dao.CartDetailDAO;
import dao.ProductDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Cart;
import model.CartDetail;
import model.Product;
import model.User;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    CartDAO cartDAO = new CartDAO();
    CartDetailDAO cartDetailDAO = new CartDetailDAO();
    ProductDAO productDAO = new ProductDAO();

    /**
     * Xử lý AJAX Thêm Giỏ hàng từ Quick View Modal
     */
    private void handleAjaxAdd(HttpServletRequest request, HttpServletResponse response, HttpSession session, User user, Cart cart)
            throws IOException {

        // 1. Thiết lập phản hồi là JSON (BẮT BUỘC cho AJAX)
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String pid = request.getParameter("pid");
            String size = request.getParameter("size");
            String quantityStr = request.getParameter("quantity");
            int quantity = Integer.parseInt(quantityStr);

            // Kiểm tra Đăng nhập
            if (user == null) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // 401
                out.print("{\"error\": \"Vui lòng đăng nhập để thêm sản phẩm.\"}");
                return;
            }

            // Kiểm tra tham số
            if (size == null || size.isEmpty() || quantity <= 0) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST); // 400
                out.print("{\"error\": \"Thông số size/số lượng không hợp lệ.\"}");
                return;
            }

            // Lấy lại Cart nếu session bị null (biện pháp an toàn)
            if (cart == null) {
                cart = cartDAO.getOrCreateCart(user.getMaND());
            }

            // 2. THỰC HIỆN THÊM VÀO GIỎ HÀNG (Lưu DB)
            boolean success = cartDetailDAO.addToCart(cart.getMaGH(), pid, size, quantity);

            if (success) {
                // 3. TẢI LẠI GIỎ HÀNG MỚI NHẤT VÀ LƯU VÀO SESSION (KHẮC PHỤC LỖI GIỎ TRỐNG)
                Cart updatedCart = cartDAO.getOrCreateCart(user.getMaND());
                session.setAttribute("cart", updatedCart);

                // Phản hồi thành công 200 OK cho AJAX (Tạo JSON thủ công)
                response.setStatus(HttpServletResponse.SC_OK);
                out.print("{\"success\": \"Đã thêm vào giỏ hàng!\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR); // 500
                out.print("{\"error\": \"Lỗi DB khi thêm sản phẩm.\"}");
            }

        } catch (NumberFormatException e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.print("{\"error\": \"Số lượng không hợp lệ.\"}");
        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\": \"Lỗi không xác định: " + e.getMessage() + "\"}");
        } finally {
            out.flush();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("currentUser");
        Cart cart = null;

        // --- TẢI GIỎ HÀNG ---
        if (user != null) {
            cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = cartDAO.getOrCreateCart(user.getMaND());
                session.setAttribute("cart", cart);
            }
        } else {
            request.setAttribute("loginRequired", true);
            request.setAttribute("cartError", "Vui lòng đăng nhập để xem giỏ hàng của bạn.");
        }

        String action = request.getParameter("action");
        String pid = request.getParameter("pid");

        // Cần kiểm tra đủ tham số size/quantity để phân biệt yêu cầu AJAX
        boolean isAjaxAddRequest = "add".equals(action)
                && pid != null
                && request.getParameter("size") != null
                && request.getParameter("quantity") != null;

        try {
            // --- XỬ LÝ AJAX THÊM GIỎ HÀNG (Popup Quick View) ---
            if (isAjaxAddRequest) {
                handleAjaxAdd(request, response, session, user, cart);
                return; // Ngăn chặn hiển thị trang cart.jsp
            }

            // --- XỬ LÝ REMOVE ---
            if (user != null && "remove".equals(action)) {
                String size = request.getParameter("size");
                cartDetailDAO.removeFromCart(cart.getMaGH(), pid, size);
                session.setAttribute("cart", cartDAO.getOrCreateCart(user.getMaND()));
                response.sendRedirect("cart");
                return;
            }

            // --- XỬ LÝ LINK ADD CŨ (Nếu click vào link 'cart?action=add&pid=X' mà không có size/qty) ---
            if ("add".equals(action)) {
                // Chuyển hướng về trang chi tiết để chọn size
                response.sendRedirect("product_detail?pid=" + pid + "&error=PleaseSelectSize");
                return;
            }

            // --- HIỂN THỊ TRANG GIỎ HÀNG ---
            request.setAttribute("cartData", cart);
            request.getRequestDispatcher("cart.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("currentUser");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = cartDAO.getOrCreateCart(user.getMaND());
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {
                String pid = request.getParameter("pid");
                String size = request.getParameter("size");
                int quantity = 1;

                try {
                    quantity = Integer.parseInt(request.getParameter("quantity"));
                } catch (Exception ignored) {
                }

                if (size == null || size.isEmpty()) {
                    response.sendRedirect("product_detail?pid=" + pid + "&error=PleaseSelectSize");
                    return;
                }

                String purchaseType = request.getParameter("purchaseType");

                // Logic MUA NGAY (POST từ trang chi tiết)
                if ("buy_now".equals(purchaseType)) {
                    Product product = productDAO.getProductByIdWithDetails(pid);

                    Cart tempCart = new Cart();
                    tempCart.setMaGH(-1);

                    CartDetail item = new CartDetail();
                    item.setMaSP(pid);
                    item.setTenSP(product.getTenSP());
                    item.setHinhAnh(product.getHinhAnh());
                    item.setGia(product.getGia());
                    item.setSize(size);
                    item.setSoLuong(quantity);

                    List<CartDetail> list = new ArrayList<>();
                    list.add(item);
                    tempCart.setCartDetails(list);

                    session.setAttribute("buyNowCart", tempCart);
                    response.sendRedirect("checkout?mode=buy_now");
                    return;
                }

                // Logic THÊM VÀO GIỎ (POST từ trang chi tiết)
                boolean success = cartDetailDAO.addToCart(cart.getMaGH(), pid, size, quantity);

                if (success) {
                    // SỬA: Đảm bảo Session được cập nhật sau khi thêm thành công vào DB
                    Cart updatedCart = cartDAO.getOrCreateCart(user.getMaND());
                    session.setAttribute("cart", updatedCart);

                    response.sendRedirect("product_detail?pid=" + pid + "&actionResult=added"); // Báo thành công trên trang chi tiết
                } else {
                    session.setAttribute("cartError", "Không thể thêm sản phẩm vào giỏ hàng. Vui lòng thử lại.");
                    response.sendRedirect("product_detail?pid=" + pid);
                }
                return;
            }

            if ("update".equals(action)) {
                String pid = request.getParameter("pid");
                String size = request.getParameter("size");
                int quantity = Integer.parseInt(request.getParameter("quantity"));

                if (quantity <= 0) {
                    cartDetailDAO.removeFromCart(cart.getMaGH(), pid, size);
                } else {
                    cartDetailDAO.updateQuantity(cart.getMaGH(), pid, size, quantity);
                }
                session.setAttribute("cart", cartDAO.getOrCreateCart(user.getMaND()));
                response.sendRedirect("cart");
                return;
            }

        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("cartError", "Đã xảy ra lỗi hệ thống.");
            response.sendRedirect("error.jsp");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }
}
