//This is the cotroller

public class WalletController {
    // Reference to the Wallet Facade
    private WalletFacade walletFacade;
    // Referance to the account manager
    private WalletAccountManager accountManager;
    // Reference to the transaction manager
private TransactionManager transactionManager;
 // Controller constructor
public WalletController(WalletFacade walletFacade,WalletAccountManager accountManager,TransactionManager transactionManager) {

    this.walletFacade = walletFacade;
    this.accountManager = accountManager;
    this.transactionManager = transactionManager;
}
    //Create account function
    public Account createAccount(String fullName, String email, String phoneNumber){
        return accountManager.createAccount(fullName, email, phoneNumber);
    }
    //Login function for verify email only
    public Account login(String email){
        return accountManager.login(email);
    }
    
    // Deposit money and record the transaction
    // يتحقق ان المبلغ مب سالب ولاصفر وينفذ الايداع واذا نجح يضيفه بسجل التحويلات ويرجع عمليه التحويل
    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
    return false;
}

        boolean success = walletFacade.deposite(amount);

        if (success) {
            transactionManager.addTransaction(
                new Transaction( "Deposit",amount,walletFacade.getAccountID())
            );
        }

        return success;
    }
    // Withdraw money and record the transaction

    public boolean withdraw(double amount) {
       if (!Double.isFinite(amount) || amount <= 0) {
    return false;
}

        boolean success = walletFacade.withdraw(amount);
        if (success){
            transactionManager.addTransaction(
                new Transaction("withdraw", amount, walletFacade.getAccountID())
            );
        }
        return success;
    }

    // Transfer money and record the transaction
    // ينفذ التحويل ويسجلها في سجل المرسل والمستلم واذا فشل التحويل ما يضيف اي معامله
    public boolean transfer(Account receiver, double amount) {
        if (receiver == null || !Double.isFinite(amount) || amount <= 0) {
    return false;
}

        boolean success =
            walletFacade.trnasferMoneyToAnotherAccount(receiver, amount);

        if (success) {
            transactionManager.addTransaction(
                new Transaction(
                    "Transfer",
                    amount,
                    walletFacade.getAccountID()
                )
            );

            transactionManager.addTransaction(
                new Transaction(
                    "Transfer Received",
                    amount,
                    receiver.getAccountID()
                )
            );
        }

        return success;
    }


    // Get current balance function 
    public double getBalance() {
        return walletFacade.getBalance();
    }

    // Get transaction history
    public java.util.List<Transaction> getTransactionHistory() {
        return transactionManager.getTransactionHistory(
            walletFacade.getAccountID()
        );
    }

    // Search transactions by type
    public java.util.List<Transaction> searchTransactions(String type) {
        return transactionManager.searchTransactions(
            walletFacade.getAccountID(), type
        );
    }

}
