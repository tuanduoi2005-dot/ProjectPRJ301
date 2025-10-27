package controller;

import dao.PlanDAO;
import dao.ActivityDAO;
import dao.LogDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Plans;
import model.Activities;
import model.Logs;
import model.User;

@WebServlet(name = "PlanController", urlPatterns = {"/PlanController"})
public class PlanController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("account") : null;

        if (user == null) {
            // Nếu chưa đăng nhập → quay lại login
            response.sendRedirect("LoginController");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        PlanDAO planDAO = new PlanDAO();
        ActivityDAO activityDAO = new ActivityDAO();
        LogDAO logDAO = new LogDAO();

        try {
            switch (action) {
                case "list":
                    // 📋 Hiển thị danh sách kế hoạch của user
                    List<Plans> planList = planDAO.getPlansByUser(user.getUserID());
                    request.setAttribute("planList", planList);
                    request.getRequestDispatcher("planList.jsp").forward(request, response);
                    break;

                case "detail":
                    // 🔍 Xem chi tiết 1 kế hoạch cụ thể
                    String planID = request.getParameter("id");
                    Plans plan = planDAO.getPlanByID(planID);
                    List<Activities> activities = activityDAO.getActivitiesByPlan(planID);

                    // Ghi log
                    Logs log = new Logs();
                    log.setUserID(user.getUserID());
                    log.setAction("Xem chi tiết kế hoạch " + plan.getPlanName());
                    logDAO.insertLog(log);

                    request.setAttribute("plan", plan);
                    request.setAttribute("activityList", activities);
                    request.getRequestDispatcher("planDetail.jsp").forward(request, response);
                    break;

                case "delete":
                    // 🗑️ Xóa kế hoạch (tùy chọn)
                    String deleteID = request.getParameter("id");
                    planDAO.deletePlan(deleteID);

                    Logs deleteLog = new Logs();
                    deleteLog.setUserID(user.getUserID());
                    deleteLog.setAction("Xóa kế hoạch có ID: " + deleteID);
                    logDAO.insertLog(deleteLog);

                    response.sendRedirect("PlanController?action=list");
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

        HttpSession session = request.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("account") : null;

        if (user == null) {
            response.sendRedirect("LoginController");
            return;
        }

        PlanDAO planDAO = new PlanDAO();
        LogDAO logDAO = new LogDAO();

        try {
            // ➕ Thêm kế hoạch mới
            String planName = request.getParameter("planName");
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            String budget = request.getParameter("budget");

            Plans plan = new Plans();
            plan.setPlanName(planName);
            plan.setStartDate(startDate);
            plan.setEndDate(endDate);
            plan.setBudget(budget);
            plan.setCreatedBy(user.getUserID());

            boolean success = planDAO.addPlan(plan);

            if (success) {
                Logs log = new Logs();
                log.setUserID(user.getUserID());
                log.setAction("Tạo kế hoạch mới: " + planName);
                logDAO.insertLog(log);

                response.sendRedirect("PlanController?action=list");
            } else {
                request.setAttribute("error", "Không thể thêm kế hoạch mới!");
                request.getRequestDispatcher("planList.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
