/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author minhtuan
 */
public class UserDAO extends DBContext {

    public User login(String username, String password) {
        String sql = "SELECT TOP (1000000) [userID]\n"
                + "      ,[username]\n"
                + "      ,[password]\n"
                + "      ,[role]\n"
                + "      ,[fullName]\n"
                + "      ,[email]\n"
                + "  FROM [FamilyTravelDB].[dbo].[Users]\n"
                + "  where username = ? and password = ?";
        try {
            PreparedStatement stm = c.prepareStatement(sql);
            stm.setString(1, username);
            stm.setString(2, password);
            ResultSet rs = stm.executeQuery();
            if(rs.next()){
                User u = new User(rs.getString("userID"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("role"),
                rs.getString("fullname"),
                rs.getString("email"));
                
                return u;
            }
        } catch (Exception e) {
        }
        return null;
    }
    
    public List<User> getAllUser(){
        String sql = "SELECT * FROM Users";
        List<User> list = new ArrayList<>();
        try {
            PreparedStatement stm = c.prepareStatement(sql);
            ResultSet rs = stm.executeQuery();
            while (rs.next()) {
                User u = new User(rs.getString("userID"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("fullname"),
                        rs.getString("email"));
                list.add(u);
            }
        } catch (Exception e) {
        }
        return list;
    }
    
    public User getUserByID(String id){
        String sql = "select * from Users where userID = ?";
        try {
            PreparedStatement stm = c.prepareStatement(sql);
            stm.setString(1, id);
            ResultSet rs = stm.executeQuery();
            if(rs.next()){
                User u = new User(rs.getString("userID"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("fullname"),
                        rs.getString("email")
                        
                );
                return u;
            }
        } catch (Exception e) {
        }
        return null;
    }
    
    public boolean addUser(User u) {
        String sql = "INSERT INTO [dbo].[Users]\n"
                + "           ([username]\n"
                + "           ,[password]\n"
                + "           ,[role]\n"
                + "           ,[fullName]\n"
                + "           ,[email])\n"
                + "     VALUES\n"
                + "           (?\n"
                + "           ,?\n"
                + "           ,?\n"
                + "           ,?\n"
                + "           ,?)";
        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRole());
            ps.setString(4, u.getFullname());
            ps.setString(5, u.getEmail());
            int rs = ps.executeUpdate();
            if(rs > 0){
                return true;
            }
        } catch (Exception e) {
        }
        return false;
    }
    
    public boolean updateUser(User u) {
        String sql = " UPDATE [dbo].[Users]\n"                
                + "      ,[password] = ?\n"
                + "      ,[role] = ?\n"
                + "      ,[fullName] = ?\n"
                + "      ,[email] = ?\n"
                + " WHERE userID = ?";
        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, u.getPassword());
            ps.setString(2, u.getRole());
            ps.setString(3, u.getFullname());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getUserID());
            int n = ps.executeUpdate();
            if(n > 0){
                return true;
            }
        } catch (Exception e) {
        }
        return false;
    }
  
    public boolean deleteUser(String id) {
        String sql = "DELETE FROM [dbo].[Users]\n"
                + "      WHERE userID = ?";
        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, id);
            int n = ps.executeUpdate();
            if(n > 0){
                return true;
            }
        } catch (Exception e) {
        }
        return false;
    }
    
    public boolean checkUsernameExists(String username){
        String sql = "SELECT COUNT(*) FROM Users WHERE username = ?";
        try {
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if(rs.next() && rs.getInt(1) > 0){
                return true;
            }
        } catch (Exception e) {
        }
        return false;
    }
    
    public boolean insertUser(User user) {
    String sql = "INSERT INTO Users (username, password, role, fullName, email) VALUES (?, ?, ?, ?, ?)";
    try (PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, user.getUsername());
        ps.setString(2, user.getPassword());
        ps.setString(3, user.getRole());
        ps.setString(4, user.getFullname());
        ps.setString(5, user.getEmail());
        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}

}
