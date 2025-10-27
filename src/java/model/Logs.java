/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author minhtuan
 */
public class Logs {
//    SELECT TOP (1000000) [logID]
//      ,[userID]
//      ,[action]
//      ,[logDate]
//  FROM [FamilyTravelDB].[dbo].[Logs]
    private String logID;
    private String userID, action, logDate;

    public Logs() {
    }

    public Logs(String logID, String userID, String action, String logDate) {
        this.logID = logID;
        this.userID = userID;
        this.action = action;
        this.logDate = logDate;
    }

    public String getLogID() {
        return logID;
    }

    public void setLogID(String logID) {
        this.logID = logID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getLogDate() {
        return logDate;
    }

    public void setLogDate(String logDate) {
        this.logDate = logDate;
    }

    
}
