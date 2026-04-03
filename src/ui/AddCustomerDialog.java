package ui;

import dao.CustomerDAO;
import models.Customer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AddCustomerDialog extends JDialog {

    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtPhone;
    private JTextField txtEmail;
    private boolean isAdded = false;

    public AddCustomerDialog(JFrame parent) {
        super(parent, "Add New Customer", true); // Modal dialog
        setSize(350, 300);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Form Fields
        panel.add(new JLabel("First Name:"));
        txtFirstName = new JTextField();
        panel.add(txtFirstName);

        panel.add(new JLabel("Last Name:"));
        txtLastName = new JTextField();
        panel.add(txtLastName);

        panel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        panel.add(txtPhone);

        panel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panel.add(txtEmail);

        // Buttons
        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");

        btnCancel.addActionListener(e -> dispose());
        btnSave.addActionListener(this::saveCustomer);

        panel.add(btnCancel);
        panel.add(btnSave);

        add(panel);
    }

    private void saveCustomer(ActionEvent e) {
        String fName = txtFirstName.getText().trim();
        String lName = txtLastName.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();

        if (fName.isEmpty() || lName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "First Name and Last Name are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Customer newCustomer = new Customer(0, fName, lName, phone, email);
        CustomerDAO dao = new CustomerDAO();
        int newCustomerId = dao.insert(newCustomer);

        isAdded = true;
        
        if (newCustomerId != -1) {
            int result = JOptionPane.showConfirmDialog(this, "Customer added successfully!\nWould you like to add a vehicle for this customer now?", "Add Vehicle?", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                AddVehicleDialog vehicleDialog = new AddVehicleDialog((JFrame) getParent(), newCustomerId);
                vehicleDialog.setVisible(true);
            }
        }
        
        dispose();
    }

    public boolean isCustomerAdded() {
        return isAdded;
    }
}
