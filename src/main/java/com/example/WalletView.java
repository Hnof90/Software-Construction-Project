/*package com.example;
import java.util.Scanner;

import com.example.controller.WalletController;
import com.example.DTO.AccountInfo;
// View class for the wallet application
public class WalletView {
   //This class is responsible for displaying information to the user and interacting with the WalletController
   // Reference to the WalletController
   Scanner scanner = new Scanner(System.in);
    private WalletController walletController; 

   // Constructor to initialize the WalletView with a WalletController 
   public WalletView(WalletController walletController) {
       this.walletController = walletController;
   }

   // Start the wallet application
    public void start() {
         // Display welcome message
         System.out.println("Welcome to the Wallet Application!");

        int choice;
        do{
            System.out.println("Choose an option:");
            System.out.println("1. Create Account");
            System.out.println("2. View Account Information");
            System.out.println("3. View Balance");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money to Another Account");
            System.out.println("7. Select Account");
            System.out.println("8. Exit");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            if(choice==1){
                System.out.println("Enter your name:");
                String name = scanner.nextLine();
                System.out.println("Enter your phone number:");
                String phoneNumber = scanner.nextLine();
                System.out.println("Enter your email:");
                String email = scanner.nextLine();

                // try-catch block to handle exceptions during account creation
                try {
                    // Create a new account using the WalletController
                    AccountInfo accountInfo = walletController.createAccount(name, phoneNumber, email);
                    System.out.println("Account created successfully!");
                    System.out.println("Account ID: " + accountInfo.accountID());
                    System.out.println("Full Name: " + accountInfo.fullName());
                    System.out.println("Email: " + accountInfo.email());
                    System.out.println("Phone Number: " + accountInfo.phoneNumber());
                    System.out.println("Balance: " + accountInfo.balance());
                    System.out.println("Active: " + accountInfo.active());
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Error creating account: " + e.getMessage());
                }

            }

            else if(choice==2){
                // try-catch block to handle exceptions during account information retrieval
                try {
                    // View account information using the WalletController
                    AccountInfo accountInfo = walletController.viewAccountInfo();
                    System.out.println("Account ID: " + accountInfo.accountID());
                    System.out.println("Full Name: " + accountInfo.fullName());
                    System.out.println("Email: " + accountInfo.email());
                    System.out.println("Phone Number: " + accountInfo.phoneNumber());
                    System.out.println("Balance: " + accountInfo.balance());
                    System.out.println("Active: " + accountInfo.active());
                } catch (IllegalStateException e) {
                    System.out.println("Error viewing account information: " + e.getMessage());
                }
            }
            else if(choice==3){
                // try-catch block to handle exceptions during balance retrieval
                try {
                    // View balance using the WalletController
                    double balance = walletController.viewBalance();
                    System.out.println("Your current balance is: " + balance);
                } catch (IllegalStateException e) {
                    System.out.println("Error viewing balance: " + e.getMessage());
                }
            }

            else if(choice==4){
                System.out.println("Enter the amount to deposit:");
                double amount = scanner.nextDouble();
                scanner.nextLine(); // Consume the newline character
                
                boolean success = walletController.deposit(amount);

                if(success){
                    System.out.println("Deposit successful.");
                }else{
                    System.out.println("Deposit failed. Please check the amount and try again.");
                }
            }
            
            else if(choice==5){
                System.out.println("Enter the amount to withdraw:");
                double amount = scanner.nextDouble();
                scanner.nextLine(); // Consume the newline character

                boolean success = walletController.withdraw(amount);

                if(success){
                    System.out.println("Withdrawal successful.");
                }else{
                    System.out.println("Withdrawal failed. Please check the amount and try again.");
                }
            }

            else if(choice==6){
                System.out.println("Enter the receiver's account ID:");
                String receiverAccountID = scanner.nextLine();

                System.out.println("Enter the amount to transfer:");    
                double amount = scanner.nextDouble();
                scanner.nextLine(); // Consume the newline character

                boolean success = walletController.transferMoney(receiverAccountID, amount);

                if(success){
                    System.out.println("Transfer successful.");
                }else{
                    System.out.println("Transfer failed. Please check the account ID and amount, and try again.");
                }
            }
            else if(choice==7){
                System.out.println("Enter the account ID to select:");
                String accountID = scanner.nextLine();
                boolean success = walletController.selectAccount(accountID);

                if(success){
                    System.out.println("Account selected successfully.");
                }else{
                    System.out.println("Failed to select account. Please check the account ID and try again.");
                }
            }
            else if (choice < 1 || choice > 8) {
                 System.out.println("Invalid choice. Please try again.");
            }
        }while(choice!=8);
        
        System.out.println("Thank you for using the Wallet Application. Goodbye!");
        
    }
       
}
*/