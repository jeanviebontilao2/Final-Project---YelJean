/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author User
 */
public class Plans implements Serializable {
    private String plansID;
    private String date;
    private String time;
    private String description;
    private String status;
    private static final long serialVersionUID = 1L;
    
    public Plans() {        
        this.status = "Pending"; //set default to pending
        setDate();
    }

    public String getPlansID() {
        return plansID;
    }

    public void setPlansID(String plansID) {
        this.plansID = plansID;
    }

    public String getDate() {
        return date;
    }

    public void setDate() {
         LocalDate now = LocalDate.now();
        this.date = now.toString();
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Plans{" + "plansID=" + plansID + ", date=" + date + ", time=" + time + ", description=" + description + ", status=" + status + '}';
    }
}
