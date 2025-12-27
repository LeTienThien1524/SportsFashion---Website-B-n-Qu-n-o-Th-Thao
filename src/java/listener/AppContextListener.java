/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listener;

/**
 *
 * @author Le Tien Thien
 */
import dao.CategoryDAO;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener; // <-- QUAN TRỌNG
import model.Category;

/**
 * ServletContextListener để tải dữ liệu chung khi ứng dụng khởi động.
 */
@WebListener // <-- Annotation này tự động đăng ký Listener
public class AppContextListener implements ServletContextListener {

    /**
     * Phương thức này được gọi KHI SERVER (TOMCAT) KHỞI ĐỘNG.
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("====== SERVER KHOI DONG: Bat dau tai du lieu chung =====");

        // 1. Lấy đối tượng ServletContext (Application Scope)
        ServletContext context = sce.getServletContext();

        // 2. Khởi tạo DAO
        CategoryDAO categoryDAO = new CategoryDAO();

        // 3. Tải danh sách danh mục TỪ DATABASE
        List<Category> listCategories = categoryDAO.getAllCategories();

        // 4. LƯU danh sách này vào APPLICATION SCOPE
        // Biến này sẽ tồn tại mãi mãi và TẤT CẢ các file JSP đều truy cập được
        context.setAttribute("LIST_CATEGORIES_GLOBAL", listCategories);

        System.out.println("====== TAI XONG " + listCategories.size() + " DANH MUC ======");
    }

    /**
     * Phương thức này được gọi KHI SERVER (TOMCAT) TẮT.
     */
    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // (Không cần làm gì ở đây)
    }
}
