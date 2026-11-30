package GUI.main;

import javax.swing.SwingUtilities;
import EmployeeManager.EmployeeManager;
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            EmployeeManager employeeManager = new EmployeeManager();

            MainFrame frame = new MainFrame(employeeManager);

        });
    }
}