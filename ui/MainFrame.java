package ui;

import javax.swing.*;
import java.awt.*;
import service.BloodBank;

public class MainFrame extends JFrame {

    // Theme colors
    private final Color PRIMARY_RED = new Color(178, 34, 34);
    private final Color LIGHT_GRAY = new Color(245, 245, 245);

    // Layout
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // Backend
    private BloodBank bloodBank;

    // Panels (IMPORTANT: stored as variables)
    private AvailabilityPanel availabilityPanel;

    public MainFrame() {
        setTitle("Blood Donor Management System");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        bloodBank = new BloodBank();

        add(createHeader(), BorderLayout.NORTH);
        add(createMenu(), BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(new AddDonorPanel(bloodBank), "ADD");
        contentPanel.add(new BloodRequestPanel(bloodBank), "REQUEST");

        availabilityPanel = new AvailabilityPanel(bloodBank);
        contentPanel.add(availabilityPanel, "STATUS");

        add(contentPanel, BorderLayout.CENTER);
    }

    // 🔴 Header
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setBackground(PRIMARY_RED);
        header.setPreferredSize(new Dimension(100, 70));

        JLabel title = new JLabel("Blood Donor Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        header.add(title);
        return header;
    }

    // 📋 Menu
    private JPanel createMenu() {
        JPanel menu = new JPanel();
        menu.setBackground(LIGHT_GRAY);
        menu.setPreferredSize(new Dimension(200, 100));
        menu.setLayout(new GridLayout(6, 1, 10, 10));

        JButton addBtn = createMenuButton("Add Donor");
        addBtn.addActionListener(e ->
                cardLayout.show(contentPanel, "ADD"));

        JButton requestBtn = createMenuButton("Blood Request");
        requestBtn.addActionListener(e ->
                cardLayout.show(contentPanel, "REQUEST"));

        JButton statusBtn = createMenuButton("Availability Status");
        statusBtn.addActionListener(e -> {
            availabilityPanel.refreshTable(); // 🔥 FIX
            cardLayout.show(contentPanel, "STATUS");
        });

        JButton exitBtn = createMenuButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));

        menu.add(addBtn);
        menu.add(requestBtn);
        menu.add(statusBtn);
        menu.add(exitBtn);

        return menu;
    }

    private JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        return btn;
    }
}
