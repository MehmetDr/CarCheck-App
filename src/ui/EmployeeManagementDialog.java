package ui;

import dao.UserDAO;
import models.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class EmployeeManagementDialog extends JDialog {

    private User owner;
    private JTable dataTable;
    private DefaultTableModel tableModel;

    private JTextField txtFullName;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;

    public EmployeeManagementDialog(JFrame parent, User owner) {
        super(parent, "Manage Employees", true);
        this.owner = owner;
        setSize(800, 600); // Made window larger
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- Top: Add Employee Form (Vertical modern flow) ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Add New Employee"));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Settings for labels
        Font labelFont = new Font("Inter", Font.BOLD, 13);
        Font inputFont = new Font("Inter", Font.PLAIN, 14);

        JLabel lblName = new JLabel("Full Name:");
        lblName.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        formPanel.add(lblName, gbc);

        txtFullName = new JTextField();
        txtFullName.setFont(inputFont);
        txtFullName.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtFullName, gbc);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        formPanel.add(lblUser, gbc);

        txtUsername = new JTextField();
        txtUsername.setFont(inputFont);
        txtUsername.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtUsername, gbc);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        formPanel.add(lblPass, gbc);

        txtPassword = new JPasswordField();
        txtPassword.setFont(inputFont);
        txtPassword.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(txtPassword, gbc);

        JLabel lblRole = new JLabel("Role:");
        lblRole.setFont(labelFont);
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        formPanel.add(lblRole, gbc);

        cmbRole = new JComboBox<>(new String[]{"EMPLOYEE", "MECHANIC"});
        cmbRole.setFont(inputFont);
        cmbRole.setPreferredSize(new Dimension(200, 35));
        gbc.gridx = 1; gbc.weightx = 1.0;
        formPanel.add(cmbRole, gbc);

        JButton btnAdd = new JButton("Add Employee");
        btnAdd.setFont(new Font("Inter", Font.BOLD, 14));
        btnAdd.setPreferredSize(new Dimension(150, 40));
        btnAdd.setBackground(new Color(66, 135, 245));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setFocusPainted(false);
        btnAdd.addActionListener(this::addEmployee);
        
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0; gbc.anchor = GridBagConstraints.EAST; gbc.fill = GridBagConstraints.NONE;
        formPanel.add(btnAdd, gbc);

        // --- Center: Employee List Table ---
        String[] columnNames = {"ID", "Full Name", "Username", "Role"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        dataTable = new JTable(tableModel);
        dataTable.setRowHeight(30);
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Hide standard internal ID logic to user
        dataTable.removeColumn(dataTable.getColumnModel().getColumn(0)); 
        
        JTableHeader header = dataTable.getTableHeader();
        header.setFont(new Font("Inter", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Current Employees"));

        // --- Bottom: Actions ---
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        
        JButton btnDelete = new JButton("Delete Selected");
        btnDelete.setFont(new Font("Inter", Font.BOLD, 13));
        btnDelete.setBackground(new Color(220, 53, 69)); // Danger red
        btnDelete.setForeground(Color.WHITE);
        btnDelete.addActionListener(e -> deleteEmployee());
        
        JButton btnClose = new JButton("Close");
        btnClose.setFont(new Font("Inter", Font.PLAIN, 13));
        btnClose.addActionListener(e -> dispose());
        
        btnPanel.add(btnDelete);
        btnPanel.add(btnClose);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
        loadEmployees();
    }

    private void addEmployee(ActionEvent e) {
        String fullName = txtFullName.getText().trim();
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields to add an employee.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedRole = (String) cmbRole.getSelectedItem();

        UserDAO dao = new UserDAO();
        User newEmployee = new User(0, username, password, selectedRole, owner.getCompanyId(), fullName);
        
        boolean success = dao.insert(newEmployee);
        
        if (success) {
            JOptionPane.showMessageDialog(this, "Employee added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            txtFullName.setText("");
            txtUsername.setText("");
            txtPassword.setText("");
            loadEmployees(); // Immediately refresh the visible table
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add employee.\nEnsure the username is unique and try again.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteEmployee() {
        int selectedRow = dataTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an employee from the table to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int realRow = dataTable.convertRowIndexToModel(selectedRow);
        int employeeId = (int) tableModel.getValueAt(realRow, 0);
        String empName = (String) tableModel.getValueAt(realRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete employee: " + empName + "?\nThey will no longer be able to log in.", "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            UserDAO dao = new UserDAO();
            boolean success = dao.deleteEmployee(employeeId, owner.getCompanyId());
            if (success) {
                JOptionPane.showMessageDialog(this, "Employee deleted successfully.");
                loadEmployees();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete employee. System error.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadEmployees() {
        tableModel.setRowCount(0);
        UserDAO dao = new UserDAO();
        List<User> employees = dao.getAllEmployees(owner.getCompanyId());

        for (User emp : employees) {
            tableModel.addRow(new Object[]{
                    emp.getId(),
                    emp.getFullName(),
                    emp.getUsername(),
                    emp.getRole()
            });
        }
    }
}
