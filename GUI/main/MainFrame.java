
package GUI.main;
import EmployeeManager.*;
import GUI.Panels.*;
import HashMap.EmpHashMap;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;


public class MainFrame extends JFrame {

   
    private EmployeeManager employeeManager;
    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private LoginPanel loginPanel;
    private DashboardPanel dashboardpanel ;     
  public MainFrame(EmployeeManager employeeManager) {
    super("Employee Management System");    
        EmpHashMap.uploadEmployees();
        this.employeeManager = employeeManager;
        loginPanel=new LoginPanel(this);
        dashboardpanel =new DashboardPanel();
         
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setSize(900, 600);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout());
         content.add(loginPanel, "login");
         content.add(dashboardpanel, "dashboard");
         add(content, BorderLayout.CENTER);
         //accessSystem();
        
         
        setVisible(true);     
}

  public void accessSystem(){
   if(loginPanel.authenticateUser()){
    cards.show(content,"dashboard");}}   



  }



       



