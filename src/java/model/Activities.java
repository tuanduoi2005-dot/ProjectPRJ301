/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author minhtuan
 */
public class Activities {
//    SELECT TOP (1000000) [activityID]
//      ,[planID]
//      ,[description]
//      ,[location]
//      ,[activityDate]
//      ,[cost]
//  FROM [FamilyTravelDB].[dbo].[Activities]
    
    private String activityID, planID, description, location, activityDate, cost;

    public Activities() {
    }

    public Activities(String activityID, String planID, String description, String location, String activityDate, String cost) {
        this.activityID = activityID;
        this.planID = planID;
        this.description = description;
        this.location = location;
        this.activityDate = activityDate;
        this.cost = cost;
    }

    public String getActivityID() {
        return activityID;
    }

    public void setActivityID(String activityID) {
        this.activityID = activityID;
    }

    public String getPlanID() {
        return planID;
    }

    public void setPlanID(String planID) {
        this.planID = planID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(String activityDate) {
        this.activityDate = activityDate;
    }

    public String getCost() {
        return cost;
    }

    public void setCost(String cost) {
        this.cost = cost;
    }

    

}
