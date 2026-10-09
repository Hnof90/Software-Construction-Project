//This is the model
import java.util.LinkedList;
import java.util.Random;

public class Account{
private long AccountID;
private String accountOwnerFullName;
private double Balance;
private String accountOwnerEmaile;
private String accountOwnerPhoneNumber;
private boolean Active;
private static LinkedList<Long> usedIDs = new LinkedList<>();


//class cunstroctor
public Account (String accountOwnerFullName , String accountOwnerEmaile,String accountOwnerPhoneNumber){
this.accountOwnerFullName=accountOwnerFullName;
this.accountOwnerEmaile=accountOwnerEmaile;
this.accountOwnerPhoneNumber=accountOwnerPhoneNumber;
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
public boolean Deposite(double amount){
if(this.isActiveAccount()){
 if(amount>0){
 Balance+=amount;
 return true;}}
return false;
}

//Withdraw Function
public boolean Withdraw(double amount){
if (this.isActiveAccount()){
 if(amount>0 && amount<=Balance){
 Balance-=amount;
 return true;
}}
return false;
}

//Trancfer Function
public boolean Trancfer(Account receiver,double amount){
if(receiver==this){
    return false;
}
if(receiver==null){
    return false;
}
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


public double getBalance(){
    return Balance;
 }


public String getAccountOwnerFullName(){
    return accountOwnerFullName;
}

public String getAccountOwnerEmaile(){
    return accountOwnerEmaile;
}


public String getAccountOwnerPhoneNumber(){
    return accountOwnerPhoneNumber;
}

public long getAccountID(){
    return AccountID;
}
    
}