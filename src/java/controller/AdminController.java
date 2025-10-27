package controller;

import dao.LogDAO;
import dao.PlanDAO;
import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Logs;
import model.Plans;
import model.User;

@WebServlet(name = "AdminController", urlPatterns = {"/AdminController"})
public class AdminController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "dashboard"; // Mặc định vào trang adminDashboard
        }

        UserDAO userDAO = new UserDAO();
        PlanDAO planDAO = new PlanDAO();
        LogDAO logDAO = new LogDAO();

        try {
            switch (action) {
                case "dashboard":
                    // 🏠 Trang tổng quan admin
                    List<User> userList = userDAO.getAllUser();
                    List<Plans> planList = planDAO.getAllPlans();
                    List<Logs> logList = logDAO.getAllLogs();

                    request.setAttribute("userList", userList);
                    request.setAttribute("planList", planList);
                    request.setAttribute("logList", logList);

                    request.getRequestDispatcher("adminDashboard.jsp").forward(request, response);
                    break;

                case "deleteUser":
                    // 🗑️ Xóa user
                    String userID = request.getParameter("id");
                    userDAO.deleteUser(userID);

                    // Ghi log admin
                    HttpSession session = request.getSession(false);
                    if (session != null) {
                        User admin = (User) session.getAttribute("account");
                        if (admin != null) {
                            Logs log = new Logs();
                            log.setUserID(admin.getUserID());
                            log.setAction("Admin đã xóa tài khoản userID = " + userID);
                            logDAO.insertLog(log);
                        }
                    }

                    response.sendRedirect("AdminController?action=dashboard");
                    break;

                case "viewLogs":
                    // 📜 Xem danh sách log chi tiết
                    List<Logs> logs = logDAO.getAllLogs();
                    request.setAttribute("logList", logs);
                    request.getRequestDispatcher("adminLogs.jsp").forward(request, response);
                    break;

                case "deleteLog":
                    // 🧹 Xóa 1 log cụ thể
                    String logID = request.getParameter("id");
                    logDAO.deleteLog(logID);
                    response.sendRedirect("AdminController?action=viewLogs");
                    break;

                default:
                    response.sendRedirect("error.jsp");
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        UserDAO userDAO = new UserDAO();
        LogDAO logDAO = new LogDAO();

        try {
            if ("addUser".equals(action)) {
                // ➕ Thêm người dùng mới (chức năng dành cho admin)
                String username = request.getParameter("username");
                String password = request.getParameter("password");
                String role = request.getParameter("role");
                String fullname = request.getParameter("fullname");
                String email = request.getParameter("email");

                User u = new User(null, username, password, role, fullname, email);
                userDAO.addUser(u);

                // Ghi log admin
                HttpSession session = request.getSession(false);
                if (session != null) {
                    User admin = (User) session.getAttribute("account");
                    if (admin != null) {
                        Logs log = new Logs();
                        log.setUserID(admin.getUserID());
                        log.setAction("Admin thêm user mới: " + username);
                        logDAO.insertLog(log);
                    }
                }

                response.sendRedirect("AdminController?action=dashboard");
                return;
            }

            response.sendRedirect("error.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
