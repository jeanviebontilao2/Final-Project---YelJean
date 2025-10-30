/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Plans;

/**
 *
 * @author User
 */
public class PlansTableModel extends AbstractTableModel {
    private List<Plans> plan;
    private final String[] COLUMN_NAMES = {"Plans ID", "Date",
        "Time", "Description", "Status"};

    public PlansTableModel(){
        this.plan = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return this.plan.size();
    }

    @Override
    public int getColumnCount() {
        return this.COLUMN_NAMES.length;
    }

    @Override
    public String getColumnName(int index) {
        return COLUMN_NAMES[index]; 
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Plans plans = plan.get(rowIndex);
        return switch (columnIndex){
            case 0 -> plans.getPlansID();
            case 1 -> plans.getDate();
            case 2 -> plans.getTime();
            case 3 -> plans.getDescription();
            case 4 -> plans.getStatus();
            default -> null;
        };
    }
    
    public void setPlans(List<Plans> plans){
        this.plan = plans;
        fireTableDataChanged();
    }
    
    public String getPlansId(int rowIndex){
        return plan.get(rowIndex).getPlansID();
    }
    
}
