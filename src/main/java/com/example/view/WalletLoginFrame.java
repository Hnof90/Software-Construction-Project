package com.example.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

import com.example.controller.WalletController;

public class WalletLoginFrame extends JFrame {

    private WalletController walletController;

    public WalletLoginFrame(WalletController walletController) {

        super("Wallet Application");

        this.walletController = walletController;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(224, 240, 236));

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(
            new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );
        contentPanel.setBackground(new Color(224, 240, 236));

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.X_AXIS)
        );
        headerPanel.setBackground(new Color(224, 240, 236));
        headerPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Card Panel
        RoundedPanel cardPanel = new RoundedPanel();
        cardPanel.setLayout(
            new BoxLayout(cardPanel, BoxLayout.Y_AXIS)
        );

        cardPanel.setMaximumSize(new Dimension(330, 300));
        cardPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 4));
        formPanel.setMaximumSize(new Dimension(280, 200));
        formPanel.setBackground(Color.WHITE);

        // Application Title
        JLabel appTitleLabel = new JLabel("Wallet Application");
        appTitleLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        appTitleLabel.setForeground(new Color(20, 61, 73));
        appTitleLabel.setFont(
            new Font("SansSerif", Font.BOLD, 24)
        );
        appTitleLabel.setHorizontalAlignment(JLabel.CENTER);

        // Wallet Logo
        ImageIcon walletIcon = new ImageIcon(
            getClass().getResource("/images/wallet-logo.png")
        );

        Image scaledImage = walletIcon.getImage()
            .getScaledInstance(65, 65, Image.SCALE_SMOOTH);

        JLabel logoLabel = new JLabel(new ImageIcon(scaledImage));

        headerPanel.add(logoLabel);
        headerPanel.add(Box.createHorizontalStrut(12));
        headerPanel.add(appTitleLabel);

        // Welcome Label
        JLabel welcomeLabel = new JLabel("Welcome Back!");
        welcomeLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        welcomeLabel.setForeground(new Color(8, 127, 120));
        welcomeLabel.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);

        // Account ID Label
        JLabel accountIdLabel = new JLabel("Account ID:");

        ImageIcon accountIcon = new ImageIcon(
            getClass().getResource("/images/Account.png")
        );

        Image scaledAccountIcon = accountIcon.getImage()
            .getScaledInstance(24, 24, Image.SCALE_SMOOTH);

        accountIdLabel.setIcon(new ImageIcon(scaledAccountIcon));
        accountIdLabel.setIconTextGap(8);

        // Account ID Field
        RoundedTextField accountIdField = new RoundedTextField();
        accountIdField.setPlaceholder("Enter your Account ID ...");
        accountIdField.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        // Login Button
        ImageIcon loginIcon = new ImageIcon(
            getClass().getResource("/images/login.png")
        );

        Image scaledLoginIcon = loginIcon.getImage()
            .getScaledInstance(20, 20, Image.SCALE_SMOOTH);

        RoundedButton loginButton = new RoundedButton(
            "Login",
            new ImageIcon(scaledLoginIcon)
        );

        loginButton.setIconTextGap(8);
        loginButton.setHorizontalTextPosition(JButton.RIGHT);
        loginButton.setHorizontalAlignment(JButton.CENTER);

        loginButton.setBackground(new Color(8, 127, 120));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setOpaque(true);
        loginButton.setContentAreaFilled(true);

        loginButton.addActionListener(e -> {

            String accountID = accountIdField.getText().trim();

            if (walletController.selectAccount(accountID)) {

                new WalletFrame(walletController);
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Account ID. Please try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Create Account Button
        ImageIcon createAccountIcon = new ImageIcon(
            getClass().getResource("/images/user.png")
        );

        Image scaledCreateAccountIcon = createAccountIcon.getImage()
            .getScaledInstance(15, 15, Image.SCALE_SMOOTH);

        RoundedButton createAccountButton = new RoundedButton(
            "Create Account",
            new ImageIcon(scaledCreateAccountIcon)
        );

        createAccountButton.setIconTextGap(10);
        createAccountButton.setHorizontalTextPosition(JButton.RIGHT);
        createAccountButton.setHorizontalAlignment(JButton.CENTER);

        createAccountButton.setBackground(new Color(48, 104, 108));
        createAccountButton.setForeground(Color.WHITE);
        createAccountButton.setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );
        createAccountButton.setFocusPainted(false);
        createAccountButton.setBorderPainted(false);
        createAccountButton.setOpaque(true);
        createAccountButton.setContentAreaFilled(true);

        createAccountButton.addActionListener(e -> {

            new WalletCreateAccountFrame(walletController);
            dispose();

        });

        // Add Components to Form
        formPanel.add(accountIdLabel);
        formPanel.add(accountIdField);
        formPanel.add(loginButton);
        formPanel.add(createAccountButton);

        // Add Components to Card
        cardPanel.add(welcomeLabel);
        cardPanel.add(Box.createVerticalStrut(20));
        cardPanel.add(formPanel);
        cardPanel.add(Box.createVerticalStrut(20));

        // Add Components to Content
        contentPanel.add(Box.createVerticalStrut(35));
        contentPanel.add(headerPanel);
        contentPanel.add(cardPanel);

        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }
}