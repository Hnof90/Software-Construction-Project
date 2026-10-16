//This is the model
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Account{
private final String accountID;
private final String accountOwnerFullName;
private  double balance;
private String accountOwnerEmaile;
private final String accountOwnerPhoneNumber;
private boolean active;
private static final Set<String> usedIDs = new HashSet<>();

//Rep invariant :
// accountID is 10 posetive numbers and nonempty and unique identefaere of the account
// accountOwnerFullName is the acoount owner name that is nonempty String of letters ONLY and not null 
// accountOwnerFullName.length<=50
//




//class cunstroctor
public Account (String accountOwnerFullName , String accountOwnerEmaile,String accountOwnerPhoneNumber){
this.accountOwnerFullName=accountOwnerFullName;
this.accountOwnerEmaile=accountOwnerEmaile;
this.accountOwnerPhoneNumber=accountOwnerPhoneNumber;
this.balance =0;
this.active=true;
this.accountID=generateUniqueID();
}

//generateUniqueID Function
private String generateUniqueID(){
Random random =new Random();
String id;

do{

long number =1_000_000_000L+(long)(random.nextDouble()*9_000_000_000L);
id =String.format("%010d",number);

}while(usedIDs.contains(id));
usedIDs.add(id);

return id;
}

//Deposite Function
public boolean Deposite(double amount){
if(this.isActiveAccount()){
 if(amount>0){
 balance+=amount;
 return true;}}
return false;
}

//Withdraw Function
public boolean Withdraw(double amount){
if (this.isActiveAccount()){
 if(amount>0 && amount<=balance){
 balance-=amount;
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
if(this.balance<amount){
    return false;
}

this.balance-=amount;
receiver.balance+=amount;
return true;

}

public boolean isActiveAccount(){
return active;
}


public double getBalance(){
    return balance;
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

public String getAccountID(){
    return accountID;
}
    
}