package com.example.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import com.example.controller.WalletController;
import com.example.DTO.AccountInfo;

public class WalletFrame extends JFrame {

    private WalletController walletController;
    private AccountInfo accountInfo;

    public WalletFrame(WalletController walletController) {

        super("Wallet Application");

        this.walletController = walletController;
        this.accountInfo = walletController.viewAccountInfo();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 800);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(224, 240, 236));

        add(mainPanel);

        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(
            new BoxLayout(headerPanel, BoxLayout.X_AXIS)
        );
        headerPanel.setBackground(new Color(224, 240, 236));
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Wallet Logo
        ImageIcon walletIcon = new ImageIcon(
            getClass().getResource("/images/wallet-logo.png")
        );

        Image scaledImage = walletIcon.getImage()
            .getScaledInstance(50, 50, Image.SCALE_SMOOTH);

        JLabel logoLabel = new JLabel(new ImageIcon(scaledImage));

        // Application Title
        JLabel appTitleLabel = new JLabel("Wallet Application");
        appTitleLabel.setForeground(new Color(20, 61, 73));
        appTitleLabel.setFont(
            new Font("SansSerif", Font.BOLD, 24)
        );

        // Account Status
        JLabel statusLabel = new JLabel();
        statusLabel.setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );

        updateAccountStatus(statusLabel);

        headerPanel.add(logoLabel);
        headerPanel.add(Box.createHorizontalStrut(10));
        headerPanel.add(appTitleLabel);
        headerPanel.add(Box.createHorizontalGlue());
        headerPanel.add(statusLabel);

        // Welcome Label
        JLabel welcomeLabel = new JLabel("Welcome Back!");
        welcomeLabel.setForeground(new Color(8, 127, 120));
        welcomeLabel.setFont(
            new Font("SansSerif", Font.BOLD, 24)
        );
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Content Panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(
            new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );
        contentPanel.setBackground(new Color(224, 240, 236));
        contentPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 25, 20, 25)
        );

        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(headerPanel);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(welcomeLabel);

        // Balance Card
        RoundedPanel balancePanel = new RoundedPanel();
        balancePanel.setLayout(
            new BoxLayout(balancePanel, BoxLayout.Y_AXIS)
        );
        balancePanel.setBackground(new Color(8, 127, 120));
        balancePanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        balancePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Available Balance Title
        JLabel balanceTitle = new JLabel("Available Balance");
        balanceTitle.setForeground(Color.WHITE);
        balanceTitle.setFont(
            new Font("SansSerif", Font.PLAIN, 16)
        );

        ImageIcon balanceIcon = new ImageIcon(
            getClass().getResource("/images/Wallet.png")
        );

        Image scaledBalanceIcon = balanceIcon.getImage()
            .getScaledInstance(22, 22, Image.SCALE_SMOOTH);

        balanceTitle.setIcon(new ImageIcon(scaledBalanceIcon));
        balanceTitle.setIconTextGap(8);

        // Balance Amount
        JLabel balanceLabel = new JLabel(
            String.format("%.2f SAR", accountInfo.balance())
        );

        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(
            new Font("SansSerif", Font.BOLD, 28)
        );

        balancePanel.add(balanceTitle);
        balancePanel.add(Box.createVerticalStrut(12));
        balancePanel.add(balanceLabel);

        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(balancePanel);

        // Account Information Card
        RoundedPanel accountInfoPanel = new RoundedPanel();
        accountInfoPanel.setLayout(
            new BoxLayout(accountInfoPanel, BoxLayout.Y_AXIS)
        );

        accountInfoPanel.setBackground(Color.WHITE);
        accountInfoPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );
        accountInfoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Account Information Title
        JLabel accountInfoTitle =
            new JLabel("Account Information");

        ImageIcon userIcon = new ImageIcon(
            getClass().getResource("/images/Account.png")
        );

        Image scaledUserIcon = userIcon.getImage()
            .getScaledInstance(22, 22, Image.SCALE_SMOOTH);

        accountInfoTitle.setIcon(new ImageIcon(scaledUserIcon));
        accountInfoTitle.setIconTextGap(8);
        accountInfoTitle.setFont(
            new Font("SansSerif", Font.BOLD, 18)
        );
        accountInfoTitle.setForeground(new Color(30, 55, 80));
        accountInfoTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Account Information Labels
        JLabel fullNameLabel = new JLabel(
            "Full Name: " + accountInfo.fullName()
        );

        JLabel accountIDLabel = new JLabel(
            "Account ID: " + accountInfo.accountID()
        );

        JLabel phoneNumLabel = new JLabel(
            "Phone Number: " + accountInfo.phoneNumber()
        );

        JLabel emailLabel = new JLabel(
            "Email: " + accountInfo.email()
        );

        JLabel[] infoLabels = {
            fullNameLabel,
            accountIDLabel,
            phoneNumLabel,
            emailLabel
        };

        for (JLabel label : infoLabels) {

            label.setFont(
                new Font("SansSerif", Font.PLAIN, 14)
            );

            label.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        accountInfoPanel.add(accountInfoTitle);
        accountInfoPanel.add(Box.createVerticalStrut(15));
        accountInfoPanel.add(fullNameLabel);
        accountInfoPanel.add(Box.createVerticalStrut(15));
        accountInfoPanel.add(accountIDLabel);
        accountInfoPanel.add(Box.createVerticalStrut(15));
        accountInfoPanel.add(phoneNumLabel);
        accountInfoPanel.add(Box.createVerticalStrut(15));
        accountInfoPanel.add(emailLabel);

        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(accountInfoPanel);

        // Wallet Services Title
        JLabel servicesTitle = new JLabel("Wallet Services");
        servicesTitle.setFont(
            new Font("SansSerif", Font.BOLD, 20)
        );
        servicesTitle.setForeground(new Color(20, 61, 73));
        servicesTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        ImageIcon servicesIcon = new ImageIcon(
            getClass().getResource("/images/settings.png")
        );

        Image scaledServicesIcon = servicesIcon.getImage()
            .getScaledInstance(22, 22, Image.SCALE_SMOOTH);

        servicesTitle.setIcon(new ImageIcon(scaledServicesIcon));
        servicesTitle.setIconTextGap(8);

        // Services Panel
        JPanel servicesPanel = new JPanel(new GridBagLayout());
        servicesPanel.setBackground(new Color(224, 240, 236));
        servicesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // =====================================
        // Create Account Dialog
        // =====================================

        JDialog createAccountDialog =
            new JDialog(this, "Create New Account", true);

        createAccountDialog.setSize(400, 350);
        createAccountDialog.setLayout(new BorderLayout());

        JPanel dialogPanel = new JPanel();
        dialogPanel.setLayout(
            new BoxLayout(dialogPanel, BoxLayout.Y_AXIS)
        );
        dialogPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        dialogPanel.setBackground(Color.WHITE);

        JLabel dialogTitle = new JLabel("Create New Account");
        dialogTitle.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );
        dialogTitle.setForeground(new Color(20, 61, 73));
        dialogTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        dialogPanel.add(dialogTitle);
        dialogPanel.add(Box.createVerticalStrut(20));

        JTextField fullNameField = new JTextField();
        fullNameField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 35)
        );
        fullNameField.setBorder(
            BorderFactory.createTitledBorder("Full Name")
        );

        dialogPanel.add(fullNameField);
        dialogPanel.add(Box.createVerticalStrut(15));

        JTextField phoneField = new JTextField();
        phoneField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 35)
        );
        phoneField.setBorder(
            BorderFactory.createTitledBorder("Phone Number")
        );

        dialogPanel.add(phoneField);
        dialogPanel.add(Box.createVerticalStrut(15));

        JTextField emailField = new JTextField();
        emailField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 35)
        );
        emailField.setBorder(
            BorderFactory.createTitledBorder("Email")
        );

        dialogPanel.add(emailField);

        createAccountDialog.add(dialogPanel, BorderLayout.CENTER);

        JPanel buttonsPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        JButton createButton = new JButton("Create Account");
        JButton cancelButton = new JButton("Cancel");

        styleActionButton(createButton);
        styleActionButton(cancelButton);

        buttonsPanel.add(createButton);
        buttonsPanel.add(cancelButton);

        createAccountDialog.add(buttonsPanel, BorderLayout.SOUTH);
        styleDialog(createAccountDialog);

        cancelButton.addActionListener(e ->
            createAccountDialog.dispose()
        );

        createButton.addActionListener(e -> {

            String fullName = fullNameField.getText().trim();
            String phoneNumber = phoneField.getText().trim();
            String email = emailField.getText().trim();

            try {

                AccountInfo newAccountInfo =
                    walletController.createAccount(
                        fullName,
                        phoneNumber,
                        email
                    );

                accountInfo = newAccountInfo;

                balanceLabel.setText(
                    String.format("%.2f SAR", accountInfo.balance())
                );

                fullNameLabel.setText(
                    "Full Name: " + accountInfo.fullName()
                );

                accountIDLabel.setText(
                    "Account ID: " + accountInfo.accountID()
                );

                phoneNumLabel.setText(
                    "Phone Number: " + accountInfo.phoneNumber()
                );

                emailLabel.setText(
                    "Email: " + accountInfo.email()
                );

                updateAccountStatus(statusLabel);

                JOptionPane.showMessageDialog(
                    createAccountDialog,
                    "Account created successfully!\nAccount ID: "
                        + newAccountInfo.accountID(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

                createAccountDialog.dispose();

            } catch (IllegalArgumentException |
                     IllegalStateException ex) {

                JOptionPane.showMessageDialog(
                    createAccountDialog,
                    ex.getMessage(),
                    "Account Creation Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Create Account Service Card
        RoundedPanel createAccountCard = new RoundedPanel();
        createAccountCard.setLayout(
            new BoxLayout(createAccountCard, BoxLayout.Y_AXIS)
        );

        JLabel createAccountLabel = new JLabel("Create Account");

        ImageIcon createIcon = new ImageIcon(
            getClass().getResource("/images/user.png")
        );

        Image scaledCreateIcon = createIcon.getImage()
            .getScaledInstance(36, 36, Image.SCALE_SMOOTH);

        createAccountLabel.setIcon(new ImageIcon(scaledCreateIcon));

        createAccountCard.add(createAccountLabel);
        styleServiceCard(createAccountCard, createAccountLabel);

        MouseAdapter openCreateDialog = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                createAccountDialog.setLocationRelativeTo(WalletFrame.this);
                createAccountDialog.setVisible(true);
            }
        };

        createAccountCard.addMouseListener(openCreateDialog);
        createAccountLabel.addMouseListener(openCreateDialog);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;

        servicesPanel.add(createAccountCard, gbc);

        // =====================================
        // Deposit Money Dialog
        // =====================================

        JDialog depositDialog =
            new JDialog(this, "Deposit Money", true);

        depositDialog.setSize(400, 250);
        depositDialog.setLayout(new BorderLayout());

        JPanel depositPanel = new JPanel();
        depositPanel.setLayout(
            new BoxLayout(depositPanel, BoxLayout.Y_AXIS)
        );
        depositPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        depositPanel.setBackground(Color.WHITE);

        JLabel depositTitle = new JLabel("Deposit Money");
        depositTitle.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );
        depositTitle.setForeground(new Color(20, 61, 73));
        depositTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        depositPanel.add(depositTitle);
        depositPanel.add(Box.createVerticalStrut(25));

        JTextField depositAmountField = new JTextField();
        depositAmountField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 40)
        );
        depositAmountField.setBorder(
            BorderFactory.createTitledBorder("Amount (SAR)")
        );

        depositPanel.add(depositAmountField);

        depositDialog.add(depositPanel, BorderLayout.CENTER);

        JPanel depositButtonsPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );
        depositButtonsPanel.setBackground(Color.WHITE);
        depositButtonsPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        JButton depositButton = new JButton("Deposit");
        JButton cancelDepositButton = new JButton("Cancel");

        styleActionButton(depositButton);
        styleActionButton(cancelDepositButton);

        depositButtonsPanel.add(depositButton);
        depositButtonsPanel.add(cancelDepositButton);

        depositDialog.add(depositButtonsPanel, BorderLayout.SOUTH);
        styleDialog(depositDialog);

        cancelDepositButton.addActionListener(e ->
            depositDialog.dispose()
        );

        depositButton.addActionListener(e -> {

            String amountText = depositAmountField.getText().trim();

            try {

                double amount = Double.parseDouble(amountText);

                if (amount <= 0) {
                    throw new IllegalArgumentException(
                        "Amount must be greater than zero."
                    );
                }

                boolean isDeposited =
                    walletController.deposit(amount);

                if (isDeposited) {

                    accountInfo = walletController.viewAccountInfo();

                    balanceLabel.setText(
                        String.format("%.2f SAR", accountInfo.balance())
                    );

                    JOptionPane.showMessageDialog(
                        depositDialog,
                        "Deposit completed successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    depositDialog.dispose();

                } else {

                    JOptionPane.showMessageDialog(
                        depositDialog,
                        "Deposit failed. Please try again.",
                        "Deposit Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    depositDialog,
                    "Please enter a valid amount.",
                    "Invalid Amount",
                    JOptionPane.ERROR_MESSAGE
                );

            } catch (IllegalArgumentException |
                     IllegalStateException ex) {

                JOptionPane.showMessageDialog(
                    depositDialog,
                    ex.getMessage(),
                    "Deposit Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Deposit Money Service Card
        RoundedPanel depositMoneyCard = new RoundedPanel();
        depositMoneyCard.setLayout(
            new BoxLayout(depositMoneyCard, BoxLayout.Y_AXIS)
        );

        JLabel depositMoneyLabel = new JLabel("Deposit Money");

        ImageIcon depositIcon = new ImageIcon(
            getClass().getResource("/images/deposit.png")
        );

        Image scaledDepositIcon = depositIcon.getImage()
            .getScaledInstance(36, 36, Image.SCALE_SMOOTH);

        depositMoneyLabel.setIcon(new ImageIcon(scaledDepositIcon));

        depositMoneyCard.add(depositMoneyLabel);
        styleServiceCard(depositMoneyCard, depositMoneyLabel);

        MouseAdapter openDepositDialog = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                depositDialog.setLocationRelativeTo(WalletFrame.this);
                depositDialog.setVisible(true);
            }
        };

        depositMoneyCard.addMouseListener(openDepositDialog);
        depositMoneyLabel.addMouseListener(openDepositDialog);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;

        servicesPanel.add(depositMoneyCard, gbc);

        // =====================================
        // Withdraw Money Dialog
        // =====================================

        JDialog withdrawDialog =
            new JDialog(this, "Withdraw Money", true);

        withdrawDialog.setSize(400, 250);
        withdrawDialog.setLayout(new BorderLayout());

        JPanel withdrawPanel = new JPanel();
        withdrawPanel.setLayout(
            new BoxLayout(withdrawPanel, BoxLayout.Y_AXIS)
        );
        withdrawPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        withdrawPanel.setBackground(Color.WHITE);

        JLabel withdrawTitle = new JLabel("Withdraw Money");
        withdrawTitle.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );
        withdrawTitle.setForeground(new Color(20, 61, 73));
        withdrawTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        withdrawPanel.add(withdrawTitle);
        withdrawPanel.add(Box.createVerticalStrut(25));

        JTextField withdrawAmountField = new JTextField();
        withdrawAmountField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 40)
        );
        withdrawAmountField.setBorder(
            BorderFactory.createTitledBorder("Amount (SAR)")
        );

        withdrawPanel.add(withdrawAmountField);

        withdrawDialog.add(withdrawPanel, BorderLayout.CENTER);

        JPanel withdrawButtonsPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );
        withdrawButtonsPanel.setBackground(Color.WHITE);
        withdrawButtonsPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        JButton withdrawButton = new JButton("Withdraw");
        JButton cancelWithdrawButton = new JButton("Cancel");

        styleActionButton(withdrawButton);
        styleActionButton(cancelWithdrawButton);

        withdrawButtonsPanel.add(withdrawButton);
        withdrawButtonsPanel.add(cancelWithdrawButton);

        withdrawDialog.add(withdrawButtonsPanel, BorderLayout.SOUTH);
        styleDialog(withdrawDialog);

        cancelWithdrawButton.addActionListener(e ->
            withdrawDialog.dispose()
        );

        withdrawButton.addActionListener(e -> {

            String amountText = withdrawAmountField.getText().trim();

            try {

                double amount = Double.parseDouble(amountText);

                if (amount <= 0) {
                    throw new IllegalArgumentException(
                        "Amount must be greater than zero."
                    );
                }

                boolean isWithdrawn =
                    walletController.withdraw(amount);

                if (isWithdrawn) {

                    accountInfo = walletController.viewAccountInfo();

                    balanceLabel.setText(
                        String.format("%.2f SAR", accountInfo.balance())
                    );

                    JOptionPane.showMessageDialog(
                        withdrawDialog,
                        "Withdrawal completed successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    withdrawDialog.dispose();

                } else {

                    JOptionPane.showMessageDialog(
                        withdrawDialog,
                        "Withdrawal failed. Please check your balance.",
                        "Withdrawal Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    withdrawDialog,
                    "Please enter a valid amount.",
                    "Invalid Amount",
                    JOptionPane.ERROR_MESSAGE
                );

            } catch (IllegalArgumentException |
                     IllegalStateException ex) {

                JOptionPane.showMessageDialog(
                    withdrawDialog,
                    ex.getMessage(),
                    "Withdrawal Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Withdraw Money Service Card
        RoundedPanel withdrawMoneyCard = new RoundedPanel();
        withdrawMoneyCard.setLayout(
            new BoxLayout(withdrawMoneyCard, BoxLayout.Y_AXIS)
        );

        JLabel withdrawMoneyLabel = new JLabel("Withdraw Money");

        ImageIcon withdrawIcon = new ImageIcon(
            getClass().getResource("/images/withdraw.png")
        );

        Image scaledWithdrawIcon = withdrawIcon.getImage()
            .getScaledInstance(36, 36, Image.SCALE_SMOOTH);

        withdrawMoneyLabel.setIcon(new ImageIcon(scaledWithdrawIcon));

        withdrawMoneyCard.add(withdrawMoneyLabel);
        styleServiceCard(withdrawMoneyCard, withdrawMoneyLabel);

        MouseAdapter openWithdrawDialog = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                withdrawDialog.setLocationRelativeTo(WalletFrame.this);
                withdrawDialog.setVisible(true);
            }
        };

        withdrawMoneyCard.addMouseListener(openWithdrawDialog);
        withdrawMoneyLabel.addMouseListener(openWithdrawDialog);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;

        servicesPanel.add(withdrawMoneyCard, gbc);

        // =====================================
        // Transfer Money Dialog
        // =====================================

        JDialog transferDialog =
            new JDialog(this, "Transfer Money", true);

        transferDialog.setSize(400, 320);
        transferDialog.setLayout(new BorderLayout());

        JPanel transferPanel = new JPanel();
        transferPanel.setLayout(
            new BoxLayout(transferPanel, BoxLayout.Y_AXIS)
        );
        transferPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        transferPanel.setBackground(Color.WHITE);

        JLabel transferTitle = new JLabel("Transfer Money");
        transferTitle.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );
        transferTitle.setForeground(new Color(20, 61, 73));
        transferTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        transferPanel.add(transferTitle);
        transferPanel.add(Box.createVerticalStrut(15));

        JTextField receiverField = new JTextField();
        receiverField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 40)
        );
        receiverField.setBorder(
            BorderFactory.createTitledBorder("Receiver Account ID")
        );

        transferPanel.add(receiverField);
        transferPanel.add(Box.createVerticalStrut(10));

        JTextField transferAmountField = new JTextField();
        transferAmountField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 40)
        );
        transferAmountField.setBorder(
            BorderFactory.createTitledBorder("Amount (SAR)")
        );

        transferPanel.add(transferAmountField);

        transferDialog.add(transferPanel, BorderLayout.CENTER);

        JPanel transferButtonsPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );
        transferButtonsPanel.setBackground(Color.WHITE);
        transferButtonsPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        JButton transferButton = new JButton("Transfer");
        JButton cancelTransferButton = new JButton("Cancel");

        styleActionButton(transferButton);
        styleActionButton(cancelTransferButton);

        transferButtonsPanel.add(transferButton);
        transferButtonsPanel.add(cancelTransferButton);

        transferDialog.add(transferButtonsPanel, BorderLayout.SOUTH);
        styleDialog(transferDialog);

        cancelTransferButton.addActionListener(e ->
            transferDialog.dispose()
        );

        transferButton.addActionListener(e -> {

            String receiver = receiverField.getText().trim();
            String amountText = transferAmountField.getText().trim();

            try {

                if (receiver.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Please enter the receiver account ID."
                    );
                }

                double amount = Double.parseDouble(amountText);

                if (amount <= 0) {
                    throw new IllegalArgumentException(
                        "Amount must be greater than zero."
                    );
                }

                boolean isTransferred =
                    walletController.transferMoney(receiver, amount);

                if (isTransferred) {

                    accountInfo = walletController.viewAccountInfo();

                    balanceLabel.setText(
                        String.format("%.2f SAR", accountInfo.balance())
                    );

                    JOptionPane.showMessageDialog(
                        transferDialog,
                        "Money transferred successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                    transferDialog.dispose();

                } else {

                    JOptionPane.showMessageDialog(
                        transferDialog,
                        "Transfer failed. Please check the receiver account and your balance.",
                        "Transfer Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    transferDialog,
                    "Please enter a valid amount.",
                    "Invalid Amount",
                    JOptionPane.ERROR_MESSAGE
                );

            } catch (IllegalArgumentException |
                     IllegalStateException ex) {

                JOptionPane.showMessageDialog(
                    transferDialog,
                    ex.getMessage(),
                    "Transfer Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Transfer Money Service Card
        RoundedPanel transferMoneyCard = new RoundedPanel();
        transferMoneyCard.setLayout(
            new BoxLayout(transferMoneyCard, BoxLayout.Y_AXIS)
        );

        JLabel transferMoneyLabel = new JLabel("Transfer Money");

        ImageIcon transferIcon = new ImageIcon(
            getClass().getResource("/images/transfer.png")
        );

        Image scaledTransferIcon = transferIcon.getImage()
            .getScaledInstance(36, 36, Image.SCALE_SMOOTH);

        transferMoneyLabel.setIcon(new ImageIcon(scaledTransferIcon));

        transferMoneyCard.add(transferMoneyLabel);
        styleServiceCard(transferMoneyCard, transferMoneyLabel);

        MouseAdapter openTransferDialog = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                transferDialog.setLocationRelativeTo(WalletFrame.this);
                transferDialog.setVisible(true);
            }
        };

        transferMoneyCard.addMouseListener(openTransferDialog);
        transferMoneyLabel.addMouseListener(openTransferDialog);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;

        servicesPanel.add(transferMoneyCard, gbc);

        // =====================================
        // Select Account Dialog
        // =====================================

        JDialog selectAccountDialog =
            new JDialog(this, "Select Account", true);

        selectAccountDialog.setSize(400, 220);
        selectAccountDialog.setLayout(new BorderLayout());

        JPanel selectPanel = new JPanel();
        selectPanel.setLayout(
            new BoxLayout(selectPanel, BoxLayout.Y_AXIS)
        );
        selectPanel.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );
        selectPanel.setBackground(Color.WHITE);

        JLabel selectTitle = new JLabel("Select Account");
        selectTitle.setFont(
            new Font("SansSerif", Font.BOLD, 22)
        );
        selectTitle.setForeground(new Color(20, 61, 73));
        selectTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        selectPanel.add(selectTitle);
        selectPanel.add(Box.createVerticalStrut(15));

        JTextField selectAccountField = new JTextField();
        selectAccountField.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 40)
        );
        selectAccountField.setBorder(
            BorderFactory.createTitledBorder("Account ID")
        );

        selectPanel.add(selectAccountField);

        selectAccountDialog.add(selectPanel, BorderLayout.CENTER);

        JPanel selectButtonsPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 15, 10)
        );
        selectButtonsPanel.setBackground(Color.WHITE);
        selectButtonsPanel.setBorder(
            BorderFactory.createEmptyBorder(0, 10, 10, 20)
        );

        JButton selectButton = new JButton("Select");
        JButton cancelSelectButton = new JButton("Cancel");

        styleActionButton(selectButton);
        styleActionButton(cancelSelectButton);

        selectButtonsPanel.add(selectButton);
        selectButtonsPanel.add(cancelSelectButton);

        selectAccountDialog.add(selectButtonsPanel, BorderLayout.SOUTH);
        styleDialog(selectAccountDialog);

        cancelSelectButton.addActionListener(e ->
            selectAccountDialog.dispose()
        );

        selectButton.addActionListener(e -> {

            String accountID = selectAccountField.getText().trim();

            if (accountID.isEmpty()) {

                JOptionPane.showMessageDialog(
                    selectAccountDialog,
                    "Please enter an Account ID.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            try {

                boolean isSelected =
                    walletController.selectAccount(accountID);

                if (isSelected) {

                    accountInfo = walletController.viewAccountInfo();

                    balanceLabel.setText(
                        String.format("%.2f SAR", accountInfo.balance())
                    );

                    fullNameLabel.setText(
                        "Full Name: " + accountInfo.fullName()
                    );

                    accountIDLabel.setText(
                        "Account ID: " + accountInfo.accountID()
                    );

                    phoneNumLabel.setText(
                        "Phone Number: " + accountInfo.phoneNumber()
                    );

                    emailLabel.setText(
                        "Email: " + accountInfo.email()
                    );

                    updateAccountStatus(statusLabel);

                    selectAccountDialog.dispose();

                    JOptionPane.showMessageDialog(
                        this,
                        "Account selected successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        selectAccountDialog,
                        "Account not found. Please check the Account ID.",
                        "Selection Failed",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

            } catch (IllegalStateException ex) {

                JOptionPane.showMessageDialog(
                    selectAccountDialog,
                    ex.getMessage(),
                    "Selection Failed",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        // Select Account Service Card
        RoundedPanel selectAccountCard = new RoundedPanel();
        selectAccountCard.setLayout(
            new BoxLayout(selectAccountCard, BoxLayout.Y_AXIS)
        );

        JLabel selectAccountLabel = new JLabel("Select Account");

        ImageIcon selectIcon = new ImageIcon(
            getClass().getResource("/images/selectAccount.png")
        );

        Image scaledSelectIcon = selectIcon.getImage()
            .getScaledInstance(36, 36, Image.SCALE_SMOOTH);

        selectAccountLabel.setIcon(new ImageIcon(scaledSelectIcon));

        selectAccountCard.add(selectAccountLabel);
        styleServiceCard(selectAccountCard, selectAccountLabel);

        MouseAdapter openSelectAccountDialog = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectAccountDialog.setLocationRelativeTo(WalletFrame.this);
                selectAccountDialog.setVisible(true);
            }
        };

        selectAccountCard.addMouseListener(openSelectAccountDialog);
        selectAccountLabel.addMouseListener(openSelectAccountDialog);

        // Select Account - Full Width
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        servicesPanel.add(selectAccountCard, gbc);

        // =====================================
        // Logout Button
        // =====================================

        ImageIcon logoutIcon = new ImageIcon(
            getClass().getResource("/images/logout.png")
        );

        Image scaledLogoutIcon = logoutIcon.getImage()
            .getScaledInstance(24, 24, Image.SCALE_SMOOTH);

        JButton logoutButton = new JButton(
            "Logout",
            new ImageIcon(scaledLogoutIcon)
        );

        logoutButton.setFont(
            new Font("SansSerif", Font.BOLD, 15)
        );

        logoutButton.setForeground(Color.WHITE);
        logoutButton.setBackground(new Color(8, 127, 120));

        logoutButton.setOpaque(true);
        logoutButton.setContentAreaFilled(true);
        logoutButton.setBorderPainted(true);
        logoutButton.setFocusPainted(false);

        logoutButton.setBorder(
        BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(
            new Color(5, 100, 95), 2, true
        ),
        BorderFactory.createEmptyBorder(8, 15, 8, 15)
            )
        );

        logoutButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        logoutButton.setIconTextGap(10);

        logoutButton.setPreferredSize(new Dimension(280, 55));

        logoutButton.addActionListener(e -> {

            new WalletLoginFrame(walletController);
            dispose();

        });

        // Add Logout below Select Account
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        servicesPanel.add(logoutButton, gbc);

        // Add Services Title
        contentPanel.add(Box.createVerticalStrut(25));
        contentPanel.add(servicesTitle);

        // Add Services Panel
        contentPanel.add(Box.createVerticalStrut(15));
        contentPanel.add(servicesPanel);

        // Scroll Pane
        JScrollPane scrollPane = new JScrollPane(contentPanel);

        scrollPane.setVerticalScrollBarPolicy(
            JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    // =====================================
    // Update Account Status
    // =====================================

    private void updateAccountStatus(JLabel statusLabel) {

        if (accountInfo.active()) {

            statusLabel.setText("● Active");
            statusLabel.setForeground(new Color(34, 139, 94));

        } else {

            statusLabel.setText("● Inactive");
            statusLabel.setForeground(Color.RED);
        }
    }

    // =====================================
    // Style Service Cards
    // =====================================

    private void styleServiceCard(
        RoundedPanel card,
        JLabel label
    ) {

        card.setPreferredSize(new Dimension(280, 130));
        card.setBackground(Color.WHITE);

        card.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        card.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);

        // Icon above the text
        label.setHorizontalTextPosition(SwingConstants.CENTER);
        label.setVerticalTextPosition(SwingConstants.BOTTOM);

        label.setIconTextGap(12);

        label.setFont(
            new Font("SansSerif", Font.BOLD, 15)
        );

        label.setForeground(new Color(30, 55, 80));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    // =====================================
    // Style Action Buttons
    // =====================================

    private void styleActionButton(JButton button) {

        button.setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );

        button.setForeground(Color.WHITE);
        button.setBackground(new Color(8, 127, 120));

        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(new Dimension(135, 42));

        button.setBorder(
            BorderFactory.createEmptyBorder(8, 15, 8, 15)
        );
    }

    // =====================================
    // Style Dialogs
    // =====================================

    private void styleDialog(JDialog dialog) {

        dialog.getContentPane().setBackground(Color.WHITE);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
    }
}