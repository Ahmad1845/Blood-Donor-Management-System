package ui;

import model.Donor;
import service.BloodBank;
import service.InputValidator;

import javax.swing.*;
import java.awt.*;

public class AddDonorPanel extends JPanel {

    private JTextField nameField, phoneField, cityField;
    private JComboBox<String> bloodGroupBox;
    private JCheckBox availabilityBox;

    public AddDonorPanel(BloodBank bloodBank) {

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        nameField = new JTextField(15);
        phoneField = new JTextField(15);
        cityField = new JTextField(15);

        bloodGroupBox = new JComboBox<>(
                new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}
        );

        availabilityBox = new JCheckBox("Available", true);
        JButton saveBtn = new JButton("Save Donor");

        gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy++; add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy++; add(new JLabel("City:"), gbc);
        gbc.gridx = 1; add(cityField, gbc);

        gbc.gridx = 0; gbc.gridy++; add(new JLabel("Blood Group:"), gbc);
        gbc.gridx = 1; add(bloodGroupBox, gbc);

        gbc.gridx = 1; gbc.gridy++; add(availabilityBox, gbc);
        gbc.gridy++; add(saveBtn, gbc);

        // ✅ VALIDATION + SAVE
        saveBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String city = cityField.getText().trim();
            String bg = bloodGroupBox.getSelectedItem().toString();
            boolean available = availabilityBox.isSelected();

            if (!InputValidator.isValidName(name)) {
                error("Invalid name!");
                return;
            }
            if (!InputValidator.isValidPhone(phone)) {
                error("Invalid phone number!");
                return;
            }
            if (!InputValidator.isValidCity(city)) {
                error("Invalid city!");
                return;
            }
            if (!InputValidator.isValidBloodGroup(bg)) {
                error("Invalid blood group!");
                return;
            }

            Donor donor = new Donor(name, phone, city, bg, available);
            boolean added = bloodBank.addOrUpdateDonor(donor);

            JOptionPane.showMessageDialog(this,
                    added
                            ? "Donor added successfully!"
                            : "Donor already exists. Availability updated.");

            clear();
        });
    }

    private void error(String msg) {
        JOptionPane.showMessageDialog(this, msg,
                "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    private void clear() {
        nameField.setText("");
        phoneField.setText("");
        cityField.setText("");
        availabilityBox.setSelected(true);
    }
}
