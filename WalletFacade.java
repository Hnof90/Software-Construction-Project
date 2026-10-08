public interface WalletFacade{
    
//Addd money function returns double 
double deposite(double amount);

//withroaw money function returns double
double withdraw(double amount);

//trancfer money return boolean
boolean trnasferMoneyToAnotherAccount(Account receiver,double amount);

    
}