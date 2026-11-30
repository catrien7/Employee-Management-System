package GUI.Panels;

import java.awt.BorderLayout;
import javax.swing.JPanel;

import EmployeeManager.*;
import GUI.Components.EmployeeTable;
import HashMap.EmpHashMap;

public class ViewEmployeePanel extends JPanel {

    private EmployeeManager employeeManager;
    private EmployeeTable employeeTable;

    public ViewEmployeePanel(EmployeeManager employeeManager) {

        this.employeeManager = employeeManager;
        EmpHashMap.uploadEmployees();
        setLayout(new BorderLayout());

        employeeTable = new EmployeeTable();
        
        //it adds them to the table
        employeeTable.addEmployees(
            employeeManager.getAllEmployees()
        );

        add(employeeTable, BorderLayout.CENTER);
    }

    public void updateTable(){
        employeeTable.clearTable();
        employeeTable.addEmployees(employeeManager.getAllEmployees());
    }
}
