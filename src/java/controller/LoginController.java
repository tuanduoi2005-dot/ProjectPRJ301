package controller;

import dao.LogDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import model.Logs;
import model.User;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Khi user gõ trực tiếp URL /LoginController, chuyển về trang login.jsp
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();
        LogDAO logDAO = new LogDAO();

        try {
            // 🔑 Kiểm tra thông tin đăng nhập
            User user = userDAO.login(username, password);

            if (user != null) {
                // ✅ Đăng nhập thành công
                HttpSession session = request.getSession();
                session.setAttribute("account", user);

                // 📝 Ghi log
                Logs log = new Logs();
                log.setUserID(user.getUserID());
                log.setAction("Đăng nhập thành công vào hệ thống");
                logDAO.insertLog(log);

                // ⚖️ Phân quyền
                if ("admin".equalsIgnoreCase(user.getRole())) {
                    response.sendRedirect("AdminController?action=dashboard");
                } else {
                    response.sendRedirect("PlanController");
                }
            } else {
                // ❌ Sai tài khoản hoặc mật khẩu
                request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
