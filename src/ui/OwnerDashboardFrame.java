package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import models.User;
import models.CustomerVehicleDTO;
import dao.VehicleDAO;

public class OwnerDashboardFrame extends JFrame {
    
    private User currentUser;
    private JTable dataTable;
    private DefaultTableModel tableModel;

    public OwnerDashboardFrame(User user) {
        this.currentUser = user;
        setTitle("Car Check Pro - Owner Dashboard [" + currentUser.getFullName() + "]");
        setSize(1024, 768); // Larger, more spacious window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // -- Header Section --
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel lblTitle = new JLabel("CAR CHECK PRO");
        lblTitle.setFont(new Font("Inter", Font.BOLD, 24));
        lblTitle.setForeground(new Color(66, 135, 245));
        
        JLabel lblSubtitle = new JLabel("Owner Dashboard - Welcome, " + currentUser.getFullName());
        lblSubtitle.setFont(new Font("Inter", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.GRAY);

        headerPanel.add(lblTitle, BorderLayout.NORTH);
        headerPanel.add(lblSubtitle, BorderLayout.CENTER);

        // -- Top Action Bar --
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        
        JButton btnManageEmployees = createSecondaryButton("Manage Employees");
        JButton btnAddCustomer = createPrimaryButton("Add Customer");
        JButton btnLogout = createDangerButton("Logout");
        
        actionPanel.add(btnManageEmployees);
        actionPanel.add(btnAddCustomer);
        actionPanel.add(btnLogout);
        headerPanel.add(actionPanel, BorderLayout.EAST);

        // -- Table Section --
        String[] columnNames = {"Vehicle ID", "Customer Name", "Phone", "License Plate", "Brand", "Model"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        dataTable = new JTable(tableModel);
        dataTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dataTable.setRowHeight(35); // Taller rows for readability
        dataTable.setFont(new Font("Inter", Font.PLAIN, 14));
        
        // Hide Vehicle ID column
        dataTable.removeColumn(dataTable.getColumnModel().getColumn(0)); 
        
        // Style Table Header
        JTableHeader header = dataTable.getTableHeader();
        header.setFont(new Font("Inter", Font.BOLD, 14));
        header.setPreferredSize(new Dimension(100, 40));
        
        JScrollPane scrollPane = new JScrollPane(dataTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(60, 63, 65))); // Subtle border

        // -- Bottom Action Bar for Table --
        JPanel bottomActionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        JButton btnAddService = createPrimaryButton("Add Service to Selected");
        JButton btnViewHistory = createSecondaryButton("View Service History");
        
        bottomActionPanel.add(btnAddService);
        bottomActionPanel.add(btnViewHistory);

        // -- Action Listeners --
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });

        btnManageEmployees.addActionListener(e -> {
            EmployeeManagementDialog dialog = new EmployeeManagementDialog(this, currentUser);
            dialog.setVisible(true);
        });

        btnAddCustomer.addActionListener(e -> {
            AddCustomerDialog dialog = new AddCustomerDialog(this);
            dialog.setVisible(true);
            refreshTableData();
        });

        btnAddService.addActionListener(e -> {
            int selectedRow = dataTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a vehicle from the table first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int realRow = dataTable.convertRowIndexToModel(selectedRow);
            int vehicleId = (int) tableModel.getValueAt(realRow, 0);
            
            AddServiceLogDialog serviceDialog = new AddServiceLogDialog(OwnerDashboardFrame.this, vehicleId);
            serviceDialog.setVisible(true);
        });

        btnViewHistory.addActionListener(e -> {
            int selectedRow = dataTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a vehicle from the table first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int realRow = dataTable.convertRowIndexToModel(selectedRow);
            int vehicleId = (int) tableModel.getValueAt(realRow, 0);
            
            ViewServiceHistoryDialog historyDialog = new ViewServiceHistoryDialog(OwnerDashboardFrame.this, vehicleId);
            historyDialog.setVisible(true);
        });

        // -- Assemble Main Panel --
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomActionPanel, BorderLayout.SOUTH);

        add(mainPanel);
        
        refreshTableData();
    }
    
    // UI Helpers
    private JButton createPrimaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Inter", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(180, 35));
        btn.setBackground(new Color(66, 135, 245));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }
    
    private JButton createSecondaryButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Inter", Font.PLAIN, 13));
        btn.setPreferredSize(new Dimension(160, 35));
        btn.setFocusPainted(false);
        return btn;
    }

    private JButton createDangerButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Inter", Font.PLAIN, 13));
        btn.setPreferredSize(new Dimension(100, 35));
        btn.setBackground(new Color(220, 53, 69));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        return btn;
    }

    private void refreshTableData() {
        tableModel.setRowCount(0); 
        VehicleDAO dao = new VehicleDAO();
        List<CustomerVehicleDTO> data = dao.getCustomerVehicles();
        
        for (CustomerVehicleDTO dto : data) {
            tableModel.addRow(new Object[]{
                dto.getVehicleId(),
                dto.getCustomerName(),
                dto.getCustomerPhone(),
                dto.getLicensePlate(),
                dto.getBrand(),
                dto.getModel()
            });
        }
    }
}
