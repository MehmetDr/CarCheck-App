package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import dao.UserDAO;
import models.User;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {
        setTitle("Car Check Pro - Login");
        setSize(450, 450); // Increased height to prevent overlap
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window
        setResizable(false);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Header Section
        JPanel headerPanel = new JPanel(new BorderLayout(0, 10));

        // Texts Panel
        JPanel textsPanel = new JPanel(new BorderLayout());
        JLabel lblTitle = new JLabel("CAR CHECK PRO", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Inter", Font.BOLD, 28));
        lblTitle.setForeground(new Color(66, 135, 245)); // Nice Automotive Blue
        JLabel lblSubtitle = new JLabel("Service Management System", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Inter", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.GRAY);
        
        textsPanel.add(lblTitle, BorderLayout.NORTH);
        textsPanel.add(lblSubtitle, BorderLayout.CENTER);
        
        headerPanel.add(textsPanel, BorderLayout.CENTER);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        // Form Section (GridBagLayout for modern aesthetics)
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Inter", Font.BOLD, 12));
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0); // Small gap below label
        formPanel.add(lblUsername, gbc);

        txtUsername = new JTextField();
        txtUsername.setPreferredSize(new Dimension(300, 42)); // Fixed height
        txtUsername.setFont(new Font("Inter", Font.PLAIN, 15));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 15, 0); // Gap before next label
        formPanel.add(txtUsername, gbc);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Inter", Font.BOLD, 12));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 5, 0); // Small gap below label
        formPanel.add(lblPassword, gbc);

        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(300, 42)); // Fixed height EXACTLY identical to Username
        txtPassword.setFont(new Font("Inter", Font.PLAIN, 15));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 0, 0); // Reset
        formPanel.add(txtPassword, gbc);

        // Buttons Section
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(25, 0, 0, 0));

        btnLogin = new JButton("Login");
        btnLogin.setPreferredSize(new Dimension(150, 45));
        btnLogin.setFont(new Font("Inter", Font.BOLD, 14));
        btnLogin.setBackground(new Color(66, 135, 245)); // Primary Action Blue
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);

        JButton btnExit = new JButton("Exit");
        btnExit.setPreferredSize(new Dimension(150, 45));
        btnExit.setFont(new Font("Inter", Font.PLAIN, 14));

        btnPanel.add(btnLogin);
        btnPanel.add(btnExit);

        // Action Listeners
        btnExit.addActionListener(e -> System.exit(0));
        btnLogin.addActionListener(e -> performLogin());

        // Assemble
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
        
        // Root pane default button so hitting ENTER logs you in
        getRootPane().setDefaultButton(btnLogin);
    }

    private void performLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (username.trim().isEmpty() || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Username and Password.", "Authentication Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(username, password);

        if (user != null) {
            this.dispose();
            if ("OWNER".equalsIgnoreCase(user.getRole())) {
                SwingUtilities.invokeLater(() -> new OwnerDashboardFrame(user).setVisible(true));
            } else {
                SwingUtilities.invokeLater(() -> new EmployeeDashboardFrame(user).setVisible(true));
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
