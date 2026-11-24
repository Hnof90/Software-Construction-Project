public class App {
    
    public static void main(String[] args) {
        // Create a new WalletController instance
        WalletController walletController = new WalletController();
        
        // Create a new WalletView instance and pass the WalletController to it
        WalletView walletView = new WalletView(walletController);

        // Start the wallet application
        walletView.start();
    }
}

