package ui;

import dao.ReplacedPartDAO;
import models.ReplacedPart;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewServiceHistoryDialog extends JDialog {

    private int vehicleId;
    private JTable dataTable;
    private DefaultTableModel tableModel;
    private JLabel lblGrandTotal;

    public ViewServiceHistoryDialog(JFrame parent, int vehicleId) {
        super(parent, "Service History [Vehicle ID: " + vehicleId + "]", true);
        this.vehicleId = vehicleId;
        setSize(850, 500); // Expanded size to fit wide notes
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] columnNames = {"Date", "Part ID", "Operation / Notes", "Part Price", "Labor Cost", "Total"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        dataTable = new JTable(tableModel);
        dataTable.setRowHeight(30); // Taller rows for readability
        dataTable.getTableHeader().setFont(new Font("Inter", Font.BOLD, 13));

        // Adjust column widths to make "Notes" highly visible
        dataTable.getColumnModel().getColumn(0).setPreferredWidth(90);  // Date
        dataTable.getColumnModel().getColumn(1).setPreferredWidth(60);  // Part ID
        dataTable.getColumnModel().getColumn(2).setPreferredWidth(350); // Operation / Notes (very wide)
        dataTable.getColumnModel().getColumn(3).setPreferredWidth(85);  // Price
        dataTable.getColumnModel().getColumn(4).setPreferredWidth(85);  // Labor
        dataTable.getColumnModel().getColumn(5).setPreferredWidth(95);  // Total

        JScrollPane scrollPane = new JScrollPane(dataTable);

        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());

        lblGrandTotal = new JLabel("Grand Total: $0.00");
        lblGrandTotal.setFont(new Font("Inter", Font.BOLD, 14));
        lblGrandTotal.setForeground(new Color(40, 167, 69)); // Success green

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.add(btnClose);
        
        bottomPanel.add(lblGrandTotal, BorderLayout.WEST);
        bottomPanel.add(btnPanel, BorderLayout.EAST);

        panel.add(new JLabel("Past Services and Displaced Parts:"), BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        loadServiceHistory();
    }

    private void loadServiceHistory() {
        ReplacedPartDAO dao = new ReplacedPartDAO();
        List<ReplacedPart> logs = dao.getReplacedPartsByVehicleId(vehicleId);

        double grandTotal = 0.0;

        for (ReplacedPart log : logs) {
            double rowTotal = log.getPrice() + log.getLaborCost();
            grandTotal += rowTotal;
            
            tableModel.addRow(new Object[]{
                    log.getReplacementDate(),
                    log.getPartId() == 0 ? "N/A" : log.getPartId(),
                    log.getNotes(),
                    String.format("%.2f", log.getPrice()),
                    String.format("%.2f", log.getLaborCost()),
                    String.format("%.2f", rowTotal)
            });
        }
        
        lblGrandTotal.setText(String.format("Grand Total Spent on Vehicle: $%.2f", grandTotal));
    }
}
