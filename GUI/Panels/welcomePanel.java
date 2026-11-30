package GUI.Panels;

import java.awt.BorderLayout;
import java.awt.Image;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class welcomePanel extends JPanel {

    public welcomePanel() {
    //JPanel welcome =new JPanel();
    setLayout(new BorderLayout());

setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

JLabel welcomeLabel = new JLabel("Welcome to Employees and Departments System");



ImageIcon original = new ImageIcon(
     "C:\\Users\\Habiba\\Pictures\\Screenshots\\Screenshot 2026-11-29 232829.png"
);

Image scaled = original.getImage().getScaledInstance(
    450, 350, Image.SCALE_SMOOTH
);

ImageIcon resized = new ImageIcon(scaled);

JLabel imageLabel = new JLabel(resized);
add(imageLabel);

//JLabel imageLabel = new JLabel(image);

add(welcomeLabel, BorderLayout.NORTH);
add(imageLabel, BorderLayout.CENTER);



    }
 
           
               




}
