package com.example.facade;

import com.example.DTO.AccountInfo;
import com.example.model.Account;

public class WalletFacadeImpl implements WalletFacade {
    
private Account account;

public WalletFacadeImpl( Account account ){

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

public double getBalance(){
    return account.getBalance();
}

public AccountInfo getAccountInfo(){

return new AccountInfo(
   account.getAccountID(),
   account.getAccountOwnerFullName(),
   account.getAccountOwnerEmaile(),
   account.getAccountOwnerPhoneNumber(),
   account.getBalance(),
   account.isActiveAccount()
);
}

}
