package ui;

import dao.ReplacedPartDAO;
import models.ReplacedPart;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AddServiceLogDialog extends JDialog {

    private JTextField txtPartId;
    private JTextField txtDate;
    private JTextField txtPrice;
    private JTextField txtLaborCost;
    private JTextArea txtNotes;
    private int vehicleId;

    public AddServiceLogDialog(JFrame parent, int vehicleId) {
        super(parent, "Add Service Log / Part Replacement", true);
        this.vehicleId = vehicleId;
        setSize(400, 300);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        
        // Simulating CarPart selection with a text field for MVP.
        // In a full version, this would be a JComboBox fetching from CarPartDAO.
        formPanel.add(new JLabel("Part ID (0 if N/A):"));
        txtPartId = new JTextField("0"); 
        formPanel.add(txtPartId);

        formPanel.add(new JLabel("Part Price ($/₺):"));
        txtPrice = new JTextField("0.0");
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("Labor Cost ($/₺):"));
        txtLaborCost = new JTextField("0.0");
        formPanel.add(txtLaborCost);

        formPanel.add(new JLabel("Date (YYYY-MM-DD):"));
        // Autofill today's date if possible, but keep it simple text for now
        txtDate = new JTextField(java.time.LocalDate.now().toString());
        formPanel.add(txtDate);

        formPanel.add(new JLabel("Notes/Service Details:"));
        txtNotes = new JTextArea(3, 20);
        txtNotes.setLineWrap(true);
        txtNotes.setWrapStyleWord(true);
        JScrollPane scrollNotes = new JScrollPane(txtNotes);
        // Add scroll directly to form grid for nice sizing
        formPanel.add(scrollNotes);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSave = new JButton("Save Service");
        JButton btnCancel = new JButton("Cancel");

        btnCancel.addActionListener(e -> dispose());
        btnSave.addActionListener(this::saveServiceLog);

        btnPanel.add(btnCancel);
        btnPanel.add(btnSave);

        panel.add(formPanel, BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
    }

    private void saveServiceLog(ActionEvent e) {
        String partIdStr = txtPartId.getText().trim();
        String date = txtDate.getText().trim();
        String notes = txtNotes.getText().trim();

        if (date.isEmpty() || notes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Date and Notes are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int partId;
        double price;
        double laborCost;
        try {
            partId = Integer.parseInt(partIdStr);
            price = Double.parseDouble(txtPrice.getText().trim());
            laborCost = Double.parseDouble(txtLaborCost.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Part ID must be an integer, Price and Labor Cost must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ReplacedPartDAO dao = new ReplacedPartDAO();
        // Mechanic ID and Company ID can be fetched from the logged-in User, but for MVP we use dummy 1
        ReplacedPart log = new ReplacedPart(0, vehicleId, partId, date, 1, 1, notes, price, laborCost);
        dao.insert(log);

        JOptionPane.showMessageDialog(this, "Service log added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }
}
