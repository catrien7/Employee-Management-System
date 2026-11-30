package GUI.Panels;
import EmployeeManager.Login;
import GUI.main.MainFrame;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;


public class LoginPanel extends JPanel implements ActionListener {

    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton exitButton;
    private Login login;
    private MainFrame mainFrame;
    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame=mainFrame;
        login = new Login();

       
        setLayout(new BorderLayout(10,20));
        setBorder(
                BorderFactory.createEmptyBorder(90,100,90,100)
        );

        
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameField = new JTextField(12);
        passwordField = new JPasswordField(12);
        
        JPanel frontPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        
        frontPanel.setPreferredSize(new Dimension(400, 100));
        frontPanel.add(usernameLabel);
        frontPanel.add(usernameField);

        frontPanel.add(passwordLabel);
        frontPanel.add(passwordField);

        
        
        
        JPanel buttonsPanel = new JPanel(new FlowLayout());

        loginButton = new JButton("Login");
        
        exitButton = new JButton("Exit");
       
        buttonsPanel.add(loginButton);
        buttonsPanel.add(exitButton);
        
        
        add(frontPanel, BorderLayout.CENTER);
        add(buttonsPanel, BorderLayout.SOUTH);
        // Login Action
        loginButton.addActionListener( this);

        // Exit Action
        exitButton.addActionListener(e -> {
            Window window = SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        });
    }

    public  boolean authenticateUser() {

        String username = usernameField.getText();

        String password =
                new String(passwordField.getPassword());

        if (login.authenticate(username, password)) {

           
             return true;
            // Open Dashboard later.

        } else {

           
            return false;
        }
    }

    public void actionPerformed(ActionEvent e) {
     if (e.getSource()==loginButton) {
        if(authenticateUser()){
             JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
           mainFrame.accessSystem();
        }
       else{
         JOptionPane.showMessageDialog(
                    this,
                    "Incorrect Username or Password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
       }



     }

    








        
    }




}