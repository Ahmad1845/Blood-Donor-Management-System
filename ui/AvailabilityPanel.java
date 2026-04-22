package ui;

import model.Donor;
import service.BloodBank;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AvailabilityPanel extends JPanel {

    private BloodBank bloodBank;
    private DefaultTableModel tableModel;
    private JTable table;

    public AvailabilityPanel(BloodBank bloodBank) {
        this.bloodBank = bloodBank;

        setBackground(Color.WHITE);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Availability Status");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        String[] columns = {
                "Name", "Blood Group", "City", "Phone", "Available"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return col == 4; // Only availability editable
            }
        };

        table = new JTable(tableModel) {
            @Override
            public Class<?> getColumnClass(int column) {
                return column == 4 ? Boolean.class : String.class;
            }
        };

        table.setRowHeight(22);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // 🔘 Buttons panel
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton saveBtn = new JButton("Save");
        JButton deleteBtn = new JButton("Delete Donor");

        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));

        btnPanel.add(deleteBtn);
        btnPanel.add(saveBtn);

        add(btnPanel, BorderLayout.SOUTH);

        loadDonors();

        saveBtn.addActionListener(e -> saveAvailability());
        deleteBtn.addActionListener(e -> deleteSelectedDonor());
    }

    public void refreshTable() {
        loadDonors();
    }

    private void loadDonors() {
        tableModel.setRowCount(0);

        ArrayList<Donor> donors = bloodBank.getAllDonors();
        for (Donor d : donors) {
            tableModel.addRow(new Object[]{
                    d.getName(),
                    d.getBloodGroup(),
                    d.getCity(),
                    d.getPhone(),
                    d.isAvailable()
            });
        }
    }

    private void saveAvailability() {
        ArrayList<Donor> donors = bloodBank.getAllDonors();

        for (int i = 0; i < donors.size(); i++) {
            boolean available = (Boolean) table.getValueAt(i, 4);
            donors.get(i).setAvailable(available);
        }

        bloodBank.saveChanges();

        JOptionPane.showMessageDialog(
                this,
                "Availability updated successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void deleteSelectedDonor() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please select a donor to delete.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this donor?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            bloodBank.deleteDonor(selectedRow);
            loadDonors();

            JOptionPane.showMessageDialog(
                    this,
                    "Donor deleted successfully!",
                    "Deleted",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
