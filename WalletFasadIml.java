public class WalletFasadIml implements WalletFasad {
    
private Account account;

public WalletFasadIml(String AccountOwnerFullName , String AccountOwnerEmaile,String AccountOwnerPhoneNumber){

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
