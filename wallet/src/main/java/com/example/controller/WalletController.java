package com.example.controller;

import com.example.DTO.AccountInfo;
import com.example.facade.WalletFacade;
import com.example.facade.WalletFacadeImpl;
import com.example.manager.WalletManager;
import com.example.model.Account;

public class WalletController {

    // Reference to the Model through the Facade
    private WalletFacade walletFacade;

    // Constructor to initialize the Controller
    public WalletController() {
        this.walletFacade = null; }

    // Constructor with an existing wallet
    public WalletController(WalletFacade walletFacade) {

        if (walletFacade == null) {
            throw new IllegalArgumentException(
                "Wallet cannot be null"); }

        this.walletFacade = walletFacade; }

    // Create Account
    // Create a new wallet account
    public AccountInfo createAccount( String name,String phoneNumber,String email) {

        // Create a new Account object
        Account account = new Account(name,phoneNumber,email);
        
        // Add the account to the WalletManager
        boolean isAdded = WalletManager.getInstance().addAccount(account);

        if (!isAdded) {
            throw new IllegalStateException(
                "Failed to add the account. Account ID may already exist."); }
        
        // Initialize the Facade for the new account
        walletFacade = new WalletFacadeImpl(account);

        // Return the new account information
        return walletFacade.getAccountInfo();
    }


    // View Account Information
    // Retrieve the current account information
    public AccountInfo viewAccountInfo() {

        if (walletFacade == null) {
            throw new IllegalStateException("No account has been created or selected");
        }

        return walletFacade.getAccountInfo();}



    // View Balance
    // Retrieve the current wallet balance
    public double viewBalance() {

        if (walletFacade == null) {
            throw new IllegalStateException(
                "No account has been created or selected" ); 
            }

        return walletFacade.getAccountInfo().balance();}


 
    // Deposit Money
    // Deposit money into the wallet
    public boolean deposit(double amount) {

        if (walletFacade == null || amount <= 0) {
            return false;
        }

        return walletFacade.deposite(amount);
    }


    //  Withdraw Money
    // Withdraw money from the wallet
    public boolean withdraw(double amount) {

        if (walletFacade == null || amount <= 0) {
            return false;
        }

        return walletFacade.withdraw(amount);
    }


    //Transfer Money
    // Transfer money to another account
    public boolean transferMoney(String receiver,double amount) {

        if (walletFacade == null ||
            receiver == null ||
            amount <= 0) {

            return false;
        }
        // Find the receiver's account by ID using the WalletManager
        Account receiverAccount = WalletManager.getInstance().findAccount(receiver);
        if (receiverAccount == null) {
            return false; // Receiver account not found
        }
        // Use the Facade to transfer money to the receiver's account
        return walletFacade.trnasferMoneyToAnotherAccount(
            receiverAccount,
            amount
        );
    }
    
    //-- Select Account
    // Select an existing account by ID
    public boolean selectAccount(String accountID){
        
        if (accountID == null || accountID.isBlank()) {
            return false;
        }

        // Find the account by ID using the WalletManager
        Account selectedAccount = WalletManager.getInstance().findAccount(accountID);
        if (selectedAccount == null) {
            return false; // Account not found
        }

        // Initialize the Facade for the selected account
        walletFacade = new WalletFacadeImpl(selectedAccount);
        return true;
    }

}
