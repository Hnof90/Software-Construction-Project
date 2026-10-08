//This is the model

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Random;

public class Account{
private long AccountID;
private String AccountOwnerFullName;
private double Balance;
private String AccountOwnerEmaile;
private String AccountOwnerPhoneNumber;
private boolean Active;
private static LinkedList<Long> usedIDs = new LinkedList<>();


//class cunstroctor
public Account (String AccountOwnerFullName , String AccountOwnerEmaile,String AccountOwnerPhoneNumber){
this.AccountOwnerFullName=AccountOwnerFullName;
this.AccountOwnerEmaile=AccountOwnerEmaile;
this.AccountOwnerPhoneNumber=AccountOwnerPhoneNumber;
this.Balance =0;
this.Active=true;
this.AccountID=generateUniqueID();
}

//generateUniqueID Function
private long generateUniqueID(){
Random random =new Random();
long id;

do{
id =1_000_000_000L+(long)(random.nextDouble()*9_000_000_000L);
}while(usedIDs.contains(id));
usedIDs.add(id);

return id;
}

//Deposite Function
public double Deposite(double amount){
if(amount>0){
Balance+=amount;
return Balance;}
return 0.0;
}

//Withdraw Function
public double Withdraw(double amount){
if(amount>0 && amount<Balance){
Balance-=amount;
return Balance;
}
return 0.0;
}

//Trancfer Function
public boolean Trancfer(Account receiver,double amount){
if(!this.isActiveAccount()){
    return false;
}
if(!receiver.isActiveAccount()){
    return false;
}
if(amount<=0){
    return false;
}
if(this.Balance<amount){
    return false;
}

this.Balance-=amount;
receiver.Balance+=amount;
return true;

}

public boolean isActiveAccount(){
return Active;
}

public void setBalance(double balance){
      Balance=balance;
 }


public double getBalance(){
    return Balance;
 }


public String getAccountOwnerFullName(){
    return AccountOwnerFullName;
}

public String getAccountOwnerEmaile(){
    return AccountOwnerEmaile;
}


public String getAccountOwnerPhoneNumber(){
    return AccountOwnerPhoneNumber;
}

public long getAccountID(){
    return AccountID;
}
    
}