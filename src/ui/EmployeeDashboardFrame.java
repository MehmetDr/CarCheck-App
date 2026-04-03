package ui;

import javax.swing.*;
import java.awt.*;
import models.User;

public class EmployeeDashboardFrame extends JFrame {

    private User currentUser;

    public EmployeeDashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Car Check - Employee Dashboard [" + currentUser.getFullName() + "]");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JLabel lblWelcome = new JLabel("Welcome " + currentUser.getFullName() + " - Ready to inspect some vehicles?", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        lblWelcome.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // Future Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton btnRegisterVehicle = new JButton("Register New Vehicle");
        JButton btnAddReplacedPart = new JButton("Log Replaced Part");
        JButton btnLogout = new JButton("Logout");

        // Actions
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });

        btnRegisterVehicle.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Vehicle Registration module coming soon!");
        });

        btnPanel.add(btnRegisterVehicle);
        btnPanel.add(btnAddReplacedPart);
        btnPanel.add(btnLogout);

        mainPanel.add(lblWelcome, BorderLayout.NORTH);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        add(mainPanel);
    }
}
