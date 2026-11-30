/* 
package GUI.Panels;

import javax.swing.*;

import GUI.Panels.*;
import Manager.DepartmentManager;
import EmployeeManager.*;
import HashMap.EmpHashMap;

public class GUItest {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            EmpHashMap.uploadEmployees();


            // Create EmployeeManager
            EmployeeManager empManager = new EmployeeManager();
            DepartmentManager depManeger = new DepartmentManager();

            // Create Panels
            ViewEmployeePanel viewPanel = new ViewEmployeePanel(empManager);
            SearchEmployeePanel searchPanel = new SearchEmployeePanel(empManager);
            UpdateEmployeePanel update = new UpdateEmployeePanel(); 
            DepartmentPanel depPanel = new DepartmentPanel(update);
            AddEmployeePanel addEmpPanel = new AddEmployeePanel(empManager, depManeger, viewPanel, depPanel, update);

            // Create main frame
            JFrame frame = new JFrame("Employee Management System");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 600);
            frame.setLocationRelativeTo(null);

            // Tabs
            JTabbedPane tabs = new JTabbedPane();

            tabs.addTab("View Employees", viewPanel);
            tabs.addTab("Search Employees", searchPanel);
            tabs.addTab("Manage Departments", depPanel);
            tabs.addTab("Add Employees", addEmpPanel);
            tabs.addTab("Update Employees", update);

            frame.add(tabs);

            frame.setVisible(true);
        });
    }
}
*/