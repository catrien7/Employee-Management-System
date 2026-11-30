package GUI.Panels;

import java.awt.BorderLayout;

import javax.swing.*;

import GUI.Panels.*;
import Manager.DepartmentManager;
import EmployeeManager.*;
import HashMap.EmpHashMap;

public class DashboardPanel extends JPanel{
     
    EmployeeManager empManager = new EmployeeManager();
    DepartmentManager depManeger = new DepartmentManager();
           welcomePanel welcomePanel=new welcomePanel();
           // Create Panels
            ViewEmployeePanel viewPanel = new ViewEmployeePanel(empManager);
            SearchEmployeePanel searchPanel = new SearchEmployeePanel(empManager);
            UpdateEmployeePanel update = new UpdateEmployeePanel(viewPanel); 
            DepartmentPanel depPanel = new DepartmentPanel(update);
            AddEmployeePanel addEmpPanel = new AddEmployeePanel(empManager, depManeger, viewPanel, depPanel, update);
            
            JTabbedPane tabs = new JTabbedPane();
          
          
          
        public DashboardPanel(){
          //EmpHashMap.uploadEmployees();
           setLayout(new BorderLayout());
           tabs.addTab("welcome", welcomePanel);
           tabs.addTab("View Employees", viewPanel);
           tabs.addTab("Search Employees", searchPanel);
           tabs.addTab("Manage Departments", depPanel);
           tabs.addTab("Add Employees", addEmpPanel);
           tabs.addTab("Update Employees", update);
    
          add(tabs, BorderLayout.CENTER);

          }
        }

