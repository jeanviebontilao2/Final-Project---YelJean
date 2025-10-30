/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.Plans;
import model.PlansManager;
import ui.DailyPlanner;

/**
 *
 * @author User
 */
public class PlansController {
    
    private final PlansManager model;
    private DailyPlanner view;
    
    public PlansController (PlansManager model){
        this.model = model;
    }
    
    public void setView(DailyPlanner view){
        this.view = view;
    }
    
    public void handleAddPlans(String description, String time){
        if (description.trim().isEmpty() || time.trim().isEmpty()) {
            return;
        }
        Plans plans = new Plans();
        plans.setDescription(description);
        plans.setTime(time);
        this.model.addPlans(plans);
        this.model.savePlans();
        if (this.view != null) {
            this.view.refreshPlansList();
        }
    }
    
    public boolean handleDeletePlans(String id){
        Plans plans = this.model.deletePlans(id);
        if (plans != null) {
            this.model.savePlans();
            System.out.println("Deleted Plans: " + plans.getDescription());
            if (this.view != null) {
                this.view.refreshPlansList();
            }
            return true;
        }else {
            System.out.println("Task not found");
            return false;
        }
    }
    
    public boolean handleUpdatePlans(String id, String time, String description, String status ){
        if (description.trim().isEmpty() || time.trim().isEmpty()
            || status.trim().isEmpty()){
            return false;
        }
        Plans plans = this.model.findPlans(id);
        if (plans == null) {
            return false;
        }
        
        plans.setDescription(description);
        plans.setTime(time);
        plans.setStatus(status);
        this.model.savePlans();
        if (this.view != null) {
            this.view.refreshPlansList();
        }
        return true;
    }
    
    public List<Plans> getAllPlans(){
        Collection<Plans> planFromMap = this.model.findAll().values();
        ArrayList<Plans> plansList = new ArrayList<>(planFromMap);
        return plansList;
    }
    
    public Plans getPlansDetails(String id){
        return this.model.findPlans(id);
    }
}
