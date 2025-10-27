/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author minhtuan
 */
public class Plans {
//    SELECT [planID]
//      ,[planName]
//      ,[startDate]
//      ,[endDate]
//      ,[budget]
//      ,[createdBy]
//  FROM [dbo].[Plans]
    private String planID;
    private String planName, startDate, endDate, budget, createdBy;
    
    public Plans() {
    }

    public Plans(String planID, String planName, String startDate, String endDate, String budget, String createdBy) {
        this.planID = planID;
        this.planName = planName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.createdBy = createdBy;
    }

    public String getPlanID() {
        return planID;
    }

    public void setPlanID(String planID) {
        this.planID = planID;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    
}
