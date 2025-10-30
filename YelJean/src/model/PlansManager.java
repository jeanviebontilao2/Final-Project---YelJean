/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.IdGenerator;

/**
 *
 * @author User
 */
public class PlansManager {
    private HashMap<String, Plans> plan;
    private final String FILE_PATH = "planslist.ser";
    
    public PlansManager(){
        plan = new HashMap();
    }
    
    public void addPlans (Plans plans){
        String s = plans.getDate().substring(0, 4);
        String id = IdGenerator.generateId(Integer.parseInt(s));
        if (plan != null) {
            while (plan.containsKey(id)) {
                id = IdGenerator.generateId(Integer.parseInt(s));
            }
        }
        plans.setPlansID(id);
        plan.put(id,plans);
    }
    
    public Plans deletePlans(String ID){
        return plan.remove(ID);
    }
    
    public Plans findPlans(String ID){
        return plan.get(ID);
    }
    
    public HashMap<String, Plans> findAll(){
        return plan;
    }
    
    public void setPlans(Plans plans){
        plan.replace(plans.getPlansID(), plans);
    }
    
    public void loadPlans() {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(FILE_PATH);
            try (ObjectInputStream ois = new ObjectInputStream(fis)) {
                Object readObj = ois.readObject();
                this.plan = (HashMap<String, Plans>) readObj;
            }
            fis.close();
        } catch (IOException | ClassNotFoundException e) {
            Logger.getLogger(PlansManager.class.getName()).log(Level.SEVERE, null, e);
        }
    }
    
    public int savePlans() {
        FileOutputStream fos = null;
        int errorCode = 0; //0-success; 1-error
        try {
            fos = new FileOutputStream(this.FILE_PATH);                
            try ( ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(plan);
            }
            fos.close();
        } catch (IOException e) {
            errorCode = 1;
            Logger.getLogger(PlansManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return errorCode;
    }
}
