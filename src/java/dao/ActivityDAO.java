package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Activities;


public class ActivityDAO extends DBContext {

    // ✅ 1. Lấy danh sách hoạt động theo planID
    public List<Activities> getActivitiesByPlan(String planID) {
        List<Activities> list = new ArrayList<>();
        String sql = "SELECT * FROM Activities WHERE planID = ? ORDER BY activityDate ASC";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, planID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Activities a = new Activities();
                a.setActivityID(String.valueOf(rs.getInt("activityID")));
                a.setPlanID(String.valueOf(rs.getInt("planID")));
                a.setDescription(rs.getString("description"));
                a.setLocation(rs.getString("location"));
                a.setActivityDate(String.valueOf(rs.getDate("activityDate")));
                a.setCost(String.valueOf(rs.getDouble("cost")));
                list.add(a);
            }
        } catch (Exception e) {
        }
        return list;
    }

    // ✅ 2. Lấy chi tiết 1 hoạt động (theo activityID)
    public Activities getActivityByID(String activityID) {
        String sql = "SELECT * FROM Activities WHERE activityID = ?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, activityID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Activities(
                        String.valueOf(rs.getInt("activityID")),
                        String.valueOf(rs.getInt("planID")),
                        rs.getString("description"),
                        rs.getString("location"),
                        String.valueOf(rs.getDate("activityDate")),
                        String.valueOf(rs.getDouble("cost"))
                );
            }
        } catch (Exception e) {
        }
        return null;
    }

    // ✅ 3. Thêm hoạt động mới
    public boolean addActivity(Activities a) {
        String sql = "INSERT INTO Activities (planID, description, location, activityDate, cost) VALUES (?, ?, ?, ?, ?)";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getPlanID());
            ps.setString(2, a.getDescription());
            ps.setString(3, a.getLocation());
            ps.setString(4, a.getActivityDate());
            ps.setString(5, a.getCost());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    // ✅ 4. Cập nhật hoạt động
    public boolean updateActivity(Activities a) {
        String sql = "UPDATE Activities SET description=?, location=?, activityDate=?, cost=? WHERE activityID=?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getDescription());
            ps.setString(2, a.getLocation());
            ps.setString(3, a.getActivityDate());
            ps.setString(4, a.getCost());
            ps.setString(5, a.getActivityID());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    // ✅ 5. Xóa hoạt động
    public boolean deleteActivity(String activityID) {
        String sql = "DELETE FROM Activities WHERE activityID = ?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, activityID);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    // ✅ 6. Tính tổng chi phí của 1 kế hoạch
    public double getTotalCostByPlan(String planID) {
        String sql = "SELECT SUM(cost) AS total FROM Activities WHERE planID = ?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, planID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (Exception e) {
        }
        return 0.0;
    }
}
