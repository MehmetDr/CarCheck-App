package ui;

import dao.VehicleDAO;
import models.Vehicle;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AddVehicleDialog extends JDialog {

    private JTextField txtLicensePlate;
    private JTextField txtChassisNumber;
    private JTextField txtBrand;
    private JTextField txtModel;
    private JTextField txtYear;
    private JTextField txtMileage;
    private int customerId;
    private boolean isAdded = false;

    public AddVehicleDialog(JFrame parent, int customerId) {
        super(parent, "Add Vehicle", true);
        this.customerId = customerId;
        setSize(400, 350);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("License Plate:"));
        txtLicensePlate = new JTextField();
        panel.add(txtLicensePlate);

        panel.add(new JLabel("Chassis Number:"));
        txtChassisNumber = new JTextField();
        panel.add(txtChassisNumber);

        panel.add(new JLabel("Brand:"));
        txtBrand = new JTextField();
        panel.add(txtBrand);

        panel.add(new JLabel("Model:"));
        txtModel = new JTextField();
        panel.add(txtModel);

        panel.add(new JLabel("Year:"));
        txtYear = new JTextField();
        panel.add(txtYear);

        panel.add(new JLabel("Mileage:"));
        txtMileage = new JTextField();
        panel.add(txtMileage);

        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");

        btnCancel.addActionListener(e -> dispose());
        btnSave.addActionListener(this::saveVehicle);

        panel.add(btnCancel);
        panel.add(btnSave);

        add(panel);
    }

    private void saveVehicle(ActionEvent e) {
        String licensePlate = txtLicensePlate.getText().trim();
        String chassisNumber = txtChassisNumber.getText().trim();
        String brand = txtBrand.getText().trim();
        String model = txtModel.getText().trim();
        String yearStr = txtYear.getText().trim();
        String mileageStr = txtMileage.getText().trim();

        if (licensePlate.isEmpty() || brand.isEmpty() || model.isEmpty() || yearStr.isEmpty() || mileageStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int year;
        int mileage;
        try {
            year = Integer.parseInt(yearStr);
            mileage = Integer.parseInt(mileageStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year and Mileage must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Vehicle newVehicle = new Vehicle(0, licensePlate, chassisNumber, brand, model, year, mileage, null, customerId);
        VehicleDAO dao = new VehicleDAO();
        dao.insert(newVehicle);

        isAdded = true;
        JOptionPane.showMessageDialog(this, "Vehicle added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    public boolean isVehicleAdded() {
        return isAdded;
    }
}
