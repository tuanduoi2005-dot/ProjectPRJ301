package controller;

import dao.ActivityDAO;
import dao.LogDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import model.Activities;
import model.Logs;
import model.User;

@WebServlet(name = "ActivityController", urlPatterns = {"/ActivityController"})
public class ActivityController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Thiết lập encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String planID = request.getParameter("planID");

        ActivityDAO dao = new ActivityDAO();
        LogDAO logDao = new LogDAO();

        try {
            if (action == null || action.equals("list")) {
                // Hiển thị danh sách hoạt động cho planID
                List<Activities> list = dao.getActivitiesByPlan(planID);
                double totalCost = dao.getTotalCostByPlan(planID);

                request.setAttribute("activityList", list);
                request.setAttribute("totalCost", totalCost);
                request.setAttribute("planID", planID);

                // Forward tới trang planDetail.jsp (theo cấu trúc project của bạn)
                request.getRequestDispatcher("planDetail.jsp").forward(request, response);
                return;
            }

            if ("edit".equals(action)) {
                // Hiển thị form sửa activity
                String activityID = request.getParameter("id");
                Activities act = dao.getActivityByID(activityID);
                request.setAttribute("activity", act);
                request.setAttribute("planID", planID);
                request.getRequestDispatcher("activityEdit.jsp").forward(request, response);
                return;
            }

            if ("delete".equals(action)) {
                // Xóa activity
                String activityID = request.getParameter("id");
                boolean ok = dao.deleteActivity(activityID);

                // Ghi log nếu có user đăng nhập
                HttpSession session = request.getSession(false);
                if (session != null) {
                    User user = (User) session.getAttribute("account");
                    if (user != null) {
                        // Tạo object Logs theo model của bạn và gọi insertLog(Logs)
                        Logs log = new Logs();
                        log.setUserID(user.getUserID());
                        log.setAction("Xóa hoạt động ID: " + activityID + " của kế hoạch ID: " + planID);
                        // logDate để DB set GETDATE(), nên không cần set
                        logDao.insertLog(log);
                    }
                }

                // Quay lại danh sách hoạt động của plan
                response.sendRedirect("ActivityController?planID=" + planID);
                return;
            }

            // Nếu action không hợp lệ
            response.sendRedirect("error.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Thiết lập encoding
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        ActivityDAO dao = new ActivityDAO();
        LogDAO logDao = new LogDAO();

        try {
            if ("add".equals(action)) {
                // Thêm hoạt động mới
                String planID = request.getParameter("planID");
                String description = request.getParameter("description");
                String location = request.getParameter("location");
                String activityDate = request.getParameter("activityDate"); // yyyy-MM-dd
                String cost = request.getParameter("cost");

                Activities a = new Activities(null, planID, description, location, activityDate, cost);
                dao.addActivity(a);

                // Ghi log
                HttpSession session = request.getSession(false);
                if (session != null) {
                    User user = (User) session.getAttribute("account");
                    if (user != null) {
                        Logs log = new Logs();
                        log.setUserID(user.getUserID());
                        log.setAction("Thêm hoạt động vào kế hoạch ID: " + planID + " - " + description);
                        logDao.insertLog(log);
                    }
                }

                response.sendRedirect("ActivityController?planID=" + planID);
                return;
            }

            if ("update".equals(action)) {
                // Cập nhật hoạt động
                String activityID = request.getParameter("activityID");
                String planID = request.getParameter("planID");
                String description = request.getParameter("description");
                String location = request.getParameter("location");
                String activityDate = request.getParameter("activityDate");
                String cost = request.getParameter("cost");

                Activities a = new Activities(activityID, planID, description, location, activityDate, cost);
                dao.updateActivity(a);

                // Ghi log
                HttpSession session = request.getSession(false);
                if (session != null) {
                    User user = (User) session.getAttribute("account");
                    if (user != null) {
                        Logs log = new Logs();
                        log.setUserID(user.getUserID());
                        log.setAction("Cập nhật hoạt động ID: " + activityID + " của kế hoạch ID: " + planID);
                        logDao.insertLog(log);
                    }
                }

                response.sendRedirect("ActivityController?planID=" + planID);
                return;
            }

            // Nếu action không hợp lệ
            response.sendRedirect("error.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
}
