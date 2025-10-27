package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Plans;


public class PlanDAO extends DBContext {

    // ✅ 1. Lấy toàn bộ danh sách kế hoạch
    public List<Plans> getAllPlans() {
        List<Plans> list = new ArrayList<>();
        String sql = "SELECT * FROM Plans ORDER BY startDate DESC";
        try (
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Plans p = new Plans();
                p.setPlanID(String.valueOf(rs.getInt("planID")));
                p.setPlanName(rs.getString("planName"));
                p.setStartDate(String.valueOf(rs.getDate("startDate")));
                p.setEndDate(String.valueOf(rs.getDate("endDate")));
                p.setBudget(String.valueOf(rs.getDouble("budget")));
                p.setCreatedBy(String.valueOf(rs.getInt("createdBy")));
                list.add(p);
            }
        } catch (Exception e) {
            System.out.println("❌ Lỗi khi lấy danh sách kế hoạch: " + e.getMessage());
        }
        return list;
    }

    // ✅ 2. Lấy kế hoạch theo ID (hiển thị chi tiết)
    public Plans getPlanByID(String planID) {
        String sql = "SELECT * FROM Plans WHERE planID = ?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, planID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Plans(
                    String.valueOf(rs.getInt("planID")),
                    rs.getString("planName"),
                    String.valueOf(rs.getDate("startDate")),
                    String.valueOf(rs.getDate("endDate")),
                    String.valueOf(rs.getDouble("budget")),
                    String.valueOf(rs.getInt("createdBy"))
                );
            }
        } catch (Exception e) {
        }
        return null;
    }

    // ✅ 3. Tìm kiếm kế hoạch theo tên hoặc người tạo
    public List<Plans> searchPlans(String keyword) {
        List<Plans> list = new ArrayList<>();
        String sql = "SELECT * FROM Plans WHERE planName LIKE ? OR createdBy IN " +
                     "(SELECT userID FROM Users WHERE fullName LIKE ?)";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Plans p = new Plans(
                    String.valueOf(rs.getInt("planID")),
                    rs.getString("planName"),
                    String.valueOf(rs.getDate("startDate")),
                    String.valueOf(rs.getDate("endDate")),
                    String.valueOf(rs.getDouble("budget")),
                    String.valueOf(rs.getInt("createdBy"))
                );
                list.add(p);
            }
        } catch (Exception e) {
        }
        return list;
    }

    // ✅ 4. Thêm kế hoạch mới
    public boolean addPlan(Plans p) {
        String sql = "INSERT INTO Plans (planName, startDate, endDate, budget, createdBy) VALUES (?, ?, ?, ?, ?)";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getPlanName());
            ps.setString(2, p.getStartDate());
            ps.setString(3, p.getEndDate());
            ps.setString(4, p.getBudget());
            ps.setString(5, p.getCreatedBy());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    // ✅ 5. Cập nhật kế hoạch
    public boolean updatePlan(Plans p) {
        String sql = "UPDATE Plans SET planName=?, startDate=?, endDate=?, budget=? WHERE planID=?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getPlanName());
            ps.setString(2, p.getStartDate());
            ps.setString(3, p.getEndDate());
            ps.setString(4, p.getBudget());
            ps.setString(5, p.getPlanID());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    // ✅ 6. Xóa kế hoạch
    public boolean deletePlan(String planID) {
        String sql = "DELETE FROM Plans WHERE planID = ?";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, planID);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    // ✅ 7. Lấy danh sách kế hoạch theo người tạo (userID)
    public List<Plans> getPlansByUser(String userID) {
        List<Plans> list = new ArrayList<>();
        String sql = "SELECT * FROM Plans WHERE createdBy = ? ORDER BY startDate DESC";
        try (
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Plans p = new Plans(
                    String.valueOf(rs.getInt("planID")),
                    rs.getString("planName"),
                    String.valueOf(rs.getDate("startDate")),
                    String.valueOf(rs.getDate("endDate")),
                    String.valueOf(rs.getDouble("budget")),
                    String.valueOf(rs.getInt("createdBy"))
                );
                list.add(p);
            }
        } catch (Exception e) {
        }
        return list;
    }
}

