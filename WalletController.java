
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
    public boolean transferMoney(Account receiver,double amount) {

        if (walletFacade == null ||
            receiver == null ||
            amount <= 0) {

            return false;
        }

        return walletFacade.trnasferMoneyToAnotherAccount(
            receiver,
            amount
        );
    }

}
