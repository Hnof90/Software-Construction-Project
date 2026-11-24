package com.example.view;

import javax.swing.*;
import java.awt.*;

import com.example.DTO.AccountInfo;
import com.example.controller.WalletController;

public class WalletCreateAccountFrame extends JFrame {

    private WalletController walletController;

    public WalletCreateAccountFrame(WalletController walletController) {

        super("Wallet Application");

        this.walletController = walletController;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 650);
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

        cardPanel.setMaximumSize(new Dimension(380, 500));
        cardPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(8, 1, 5, 3));
        formPanel.setMaximumSize(new Dimension(330, 380));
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
        JLabel welcomeLabel = new JLabel("Create Your Account");
        welcomeLabel.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        welcomeLabel.setForeground(new Color(8, 127, 120));
        welcomeLabel.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );
        welcomeLabel.setHorizontalAlignment(JLabel.CENTER);

        // Full Name
        JLabel fullNameLabel = new JLabel("Full Name:");

        ImageIcon userIcon = new ImageIcon(
            getClass().getResource("/images/Account.png")
        );

        Image scaledUserIcon = userIcon.getImage()
            .getScaledInstance(22, 22, Image.SCALE_SMOOTH);

        fullNameLabel.setIcon(new ImageIcon(scaledUserIcon));
        fullNameLabel.setIconTextGap(8);

        RoundedTextField fullNameField = new RoundedTextField();
        fullNameField.setPlaceholder("Enter your full name ...");
        fullNameField.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        // Phone Number
        JLabel phoneLabel = new JLabel("Phone Number:");

        ImageIcon phoneIcon = new ImageIcon(
            getClass().getResource("/images/phone.png")
        );

        Image scaledPhoneIcon = phoneIcon.getImage()
            .getScaledInstance(22, 22, Image.SCALE_SMOOTH);

        phoneLabel.setIcon(new ImageIcon(scaledPhoneIcon));
        phoneLabel.setIconTextGap(8);

        RoundedTextField phoneField = new RoundedTextField();
        phoneField.setPlaceholder("Enter your phone number ...");
        phoneField.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        // Email Address
        JLabel emailLabel = new JLabel("Email Address:");

        ImageIcon emailIcon = new ImageIcon(
            getClass().getResource("/images/email.png")
        );

        Image scaledEmailIcon = emailIcon.getImage()
            .getScaledInstance(22, 22, Image.SCALE_SMOOTH);

        emailLabel.setIcon(new ImageIcon(scaledEmailIcon));
        emailLabel.setIconTextGap(8);

        RoundedTextField emailField = new RoundedTextField();
        emailField.setPlaceholder("Enter your email ...");
        emailField.setFont(
            new Font("SansSerif", Font.PLAIN, 14)
        );

        // Back to Login Button
        ImageIcon loginIcon = new ImageIcon(
            getClass().getResource("/images/login.png")
        );

        Image scaledLoginIcon = loginIcon.getImage()
            .getScaledInstance(20, 20, Image.SCALE_SMOOTH);

        RoundedButton loginButton = new RoundedButton(
            "Back to Login",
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

            new WalletLoginFrame(walletController);
            dispose();

        });

        // Create Account Button
        ImageIcon createAccountIcon = new ImageIcon(
            getClass().getResource("/images/user.png")
        );

        Image scaledCreateAccountIcon = createAccountIcon.getImage()
            .getScaledInstance(20, 20, Image.SCALE_SMOOTH);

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

            String fullName = fullNameField.getText().trim();
            String phoneNumber = phoneField.getText().trim();
            String email = emailField.getText().trim();

            try {

                AccountInfo accountInfo =
                    walletController.createAccount(
                        fullName,
                        phoneNumber,
                        email
                    );

                new WalletFrame(walletController);
                dispose();

            } catch (IllegalArgumentException |
                     IllegalStateException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Account Creation Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Add Components to Form
        formPanel.add(fullNameLabel);
        formPanel.add(fullNameField);

        formPanel.add(phoneLabel);
        formPanel.add(phoneField);

        formPanel.add(emailLabel);
        formPanel.add(emailField);

        formPanel.add(createAccountButton);
        formPanel.add(loginButton);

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