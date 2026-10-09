public class WalletFacadeIml implements WalletFacade {
    
private Account account;

public WalletFacadeIml( Account account ){

this.account=account;

}

@Override 
public boolean deposite(double amount){
return account.Deposite(amount);
}

@Override 
public boolean withdraw(double amount){
return account.Withdraw(amount);
}

@Override 
public boolean trnasferMoneyToAnotherAccount(Account receiver,double amount){
    return account.Trancfer(receiver, amount);
}


// Get current balance function
@Override
public double getBalance() {
    return account.getBalance();
}

    // Get account ID
@Override
public long getAccountID() {
    return account.getAccountID();
}
}
