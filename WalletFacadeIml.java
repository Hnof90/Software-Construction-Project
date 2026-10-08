public class WalletFacadeIml implements WalletFacade {
    
private Account account;

public WalletFacadeIml(String AccountOwnerFullName , String AccountOwnerEmaile,String AccountOwnerPhoneNumber){

account=new Account( AccountOwnerFullName ,AccountOwnerEmaile ,AccountOwnerPhoneNumber);
}

@Override 
public double deposite(double amount){
return account.Deposite(amount);
}

@Override 
public double withdraw(double amount){
return account.Withdraw(amount);
}

@Override 
public boolean trnasferMoneyToAnotherAccount(Account receiver,double amount){
    return account.Trancfer(receiver, amount);
}

}
