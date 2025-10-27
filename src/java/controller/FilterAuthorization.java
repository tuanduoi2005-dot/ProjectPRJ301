package controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.User;
import dao.LogDAO;
import model.Logs;

@WebFilter("/*") // Áp dụng filter cho toàn bộ project
public class FilterAuthorization implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        req.setCharacterEncoding("UTF-8");
        res.setCharacterEncoding("UTF-8");

        // Lấy session & thông tin đăng nhập (nếu có)
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("account") : null;

        // Lấy đường dẫn servlet hiện tại
        String path = req.getServletPath();

        // 🟢 Cho phép các tài nguyên public không cần đăng nhập
        if (path.contains("login.jsp") ||
            path.contains("LoginController") ||
            path.contains("css") ||
            path.contains("js") ||
            path.contains("images")) {
            chain.doFilter(request, response);
            return;
        }

        // 🔴 Nếu chưa đăng nhập → quay về login
        if (user == null) {
            res.sendRedirect("LoginController");
            return;
        }

        // ⚖️ Phân quyền truy cập
        if (path.contains("AdminController") && !"admin".equalsIgnoreCase(user.getRole())) {
            // ❌ Người thường truy cập admin
            logUnauthorized(user, path);
            res.sendRedirect("error.jsp");
            return;
        }

        if (path.contains("PlanController") && !"member".equalsIgnoreCase(user.getRole())
                && !"user".equalsIgnoreCase(user.getRole())
                && !"admin".equalsIgnoreCase(user.getRole())) {
            // ❌ Trường hợp role không hợp lệ
            logUnauthorized(user, path);
            res.sendRedirect("error.jsp");
            return;
        }

        // ✅ Cho phép đi tiếp nếu hợp lệ
        chain.doFilter(request, response);
    }

    // 📝 Ghi log khi truy cập trái phép
    private void logUnauthorized(User user, String path) {
        try {
            LogDAO logDAO = new LogDAO();
            Logs log = new Logs();
            log.setUserID(user.getUserID());
            log.setAction("Cố gắng truy cập trái phép vào: " + path);
            logDAO.insertLog(log);
        } catch (Exception e) {
            System.out.println("❌ Không thể ghi log unauthorized: " + e.getMessage());
        }
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        System.out.println("🛡️ FilterAuthorization initialized.");
    }

    @Override
    public void destroy() {
        System.out.println("🧹 FilterAuthorization destroyed.");
    }
}
