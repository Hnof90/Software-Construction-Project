public interface WalletFacade{
    
//Addd money function returns boolean 
boolean deposite(double amount);

//withroaw money function returns boolean
boolean withdraw(double amount);

//trancfer money return boolean
boolean trnasferMoneyToAnotherAccount(Account receiver,double amount);


// Get current balance function
 double getBalance();  

 // Get account ID
long getAccountID();

}