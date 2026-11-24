package com.example.manager;
import java.util.HashMap;
import java.util.Map;

import com.example.model.Account;
import com.example.DTO.AccountInfo;

public class WalletManager {

    // Private static instance of WalletManager
    private static WalletManager instance;


    //Account Storage
    // Store all wallet accounts using their IDs
    private Map<String, Account> accounts;


    // Prevent creating objects from outside this class
    private WalletManager() {
        accounts = new HashMap<>();}


    //Public Static Accessor
    // Return the only instance of WalletManager
    public static synchronized WalletManager getInstance() {

        // Lazy instantiation
        if (instance == null) {
            instance = new WalletManager();}

        return instance; }


    // Add a new account to the account collection
    public boolean addAccount(Account account) {

        if (account == null) {
            return false;}

        String accountID = account.getAccountID();

        if (accounts.containsKey(accountID)) {
            return false; }

        accounts.put(accountID, account);

        return true;}


    // Find an account using its unique ID
    public Account findAccount(String accountID) {

        if (accountID == null || accountID.isBlank()) {
            return null;
        }

        return accounts.get(accountID);
    }


    // Check whether an account exists
    public boolean accountExists(String accountID) {

        if (accountID == null) {
            return false;
        }

        return accounts.containsKey(accountID);
    }

}

