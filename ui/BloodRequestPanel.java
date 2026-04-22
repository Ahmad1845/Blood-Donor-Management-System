package ui;

import model.BloodRequest;
import model.Donor;
import service.BloodBank;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class BloodRequestPanel extends JPanel {

    private BloodBank bloodBank;

    public BloodRequestPanel(BloodBank bloodBank) {
        this.bloodBank = bloodBank;

        setBackground(Color.WHITE);
        setLayout(new BorderLayout(10, 10));

        // 🔴 Title
        JLabel title = new JLabel("Blood Request");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        // 📝 Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Blood Group
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Blood Group:"), gbc);

        JComboBox<String> bloodBox = new JComboBox<>(
                new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}
        );
        gbc.gridx = 1;
        formPanel.add(bloodBox, gbc);

        // City
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("City:"), gbc);

        JTextField cityField = new JTextField(15);
        gbc.gridx = 1;
        formPanel.add(cityField, gbc);

        // Quantity
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Quantity:"), gbc);

        JSpinner quantitySpinner =
                new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        gbc.gridx = 1;
        formPanel.add(quantitySpinner, gbc);

        // Search Button
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;

        JButton searchBtn = new JButton("Find Available Donors");
        searchBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(searchBtn, gbc);

        add(formPanel, BorderLayout.CENTER);

        // 📊 Result Table
        String[] columns = {
    "Name", "Blood Group", "City", "Phone", "Status"
};

        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        table.setRowHeight(22);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(700, 200));
        add(scrollPane, BorderLayout.SOUTH);

        // 🎯 Button Logic
        searchBtn.addActionListener(e -> {

            tableModel.setRowCount(0);

            if (cityField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter city",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            BloodRequest request = new BloodRequest(
                    bloodBox.getSelectedItem().toString(),
                    cityField.getText(),
                    (int) quantitySpinner.getValue()
            );

            ArrayList<Donor> matches =
                    bloodBank.findMatchingDonors(request);

            if (matches.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No available donors found",
                        "Result",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else if (matches.size() < request.getQuantity()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Only found " + matches.size() + " out of " + request.getQuantity() + " requested donors.",
                        "Partial Match",
                        JOptionPane.WARNING_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Found " + matches.size() + " requested donor(s).",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }

            for (Donor d : matches) {
                tableModel.addRow(new Object[]{
                        d.getName(),
                        d.getBloodGroup(),
                        d.getCity(),
                        d.getPhone(),
                        d.isAvailable() ? "Available" : "Not Available"
                });
            }
        });
    }
}
