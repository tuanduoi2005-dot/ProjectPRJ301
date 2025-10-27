/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Logs;

/**
 *
 * @author minhtuan
 */
public class LogDAO extends DBContext {

    public boolean insertLog(Logs log) {
        String sql = "INSERT INTO Logs (userID, action, logDate) VALUES (?, ?, GETDATE())";
        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, log.getUserID());
            ps.setString(2, log.getAction());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    public List<Logs> getAllLogs() {
        List<Logs> list = new ArrayList<>();
        String sql = "SELECT l.logID, l.userID, u.fullName, l.action, l.logDate "
                + "FROM Logs l LEFT JOIN Users u ON l.userID = u.userID "
                + "ORDER BY l.logDate DESC";
        try (
                PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Logs log = new Logs();
                log.setLogID(String.valueOf(rs.getInt("logID")));
                log.setUserID(String.valueOf(rs.getInt("userID")));
                log.setAction(rs.getString("action"));
                log.setLogDate(String.valueOf(rs.getTimestamp("logDate")));
                list.add(log);
            }
        } catch (Exception e) {
        }
        return list;
    }

    public List<Logs> getLogsByUser(String userID) {
        List<Logs> list = new ArrayList<>();
        String sql = "SELECT logID, userID, action, logDate FROM Logs WHERE userID = ? ORDER BY logDate DESC";
        try (
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, userID);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Logs log = new Logs();
                log.setLogID(String.valueOf(rs.getInt("logID")));
                log.setUserID(String.valueOf(rs.getInt("userID")));
                log.setAction(rs.getString("action"));
                log.setLogDate(String.valueOf(rs.getTimestamp("logDate")));
                list.add(log);
            }
        } catch (Exception e) {
        }
        return list;
    }

    public boolean deleteLog(String logID) {
        String sql = "DELETE FROM Logs WHERE logID = ?";
        try (
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, logID);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
        }
        return false;
    }

    public int deleteOldLogs(int days) {
        String sql = "DELETE FROM Logs WHERE logDate < DATEADD(day, -?, GETDATE())";
        try (
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, days);
            return ps.executeUpdate();
        } catch (Exception e) {
        }
        return 0;
    }

    public List<Logs> searchLogs(String keyword) {
        List<Logs> list = new ArrayList<>();
        String sql = "SELECT * FROM Logs WHERE userID LIKE ? OR action LIKE ? ORDER BY logDate DESC";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Logs(
                        rs.getString("logID"),
                        rs.getString("userID"),
                        rs.getString("action"),
                        rs.getString("logDate")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean clearAllLogs() {
        String sql = "DELETE FROM Logs";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
