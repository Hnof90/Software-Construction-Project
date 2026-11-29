package com.example.model;
//This is the model
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Account{
private final String accountID;
private final String accountOwnerFullName;
private final String accountOwnerPhoneNumber;
private String accountOwnerEmaile;
private  double balance;
private boolean active;
// HashSet is used because it prevent dublication
private static final Set<String> usedIDs = new HashSet<>();

//Rep invariant :
// accountID (immutable) is 10 unique digits and nonempty and not null identefaere of the account
// accountOwnerFullName (immutable) is the acoount owner full name that is nonempty and not null String of letters and spaces ONLY  
// accountOwnerFullName.length<=100
// accountOwnerPhoneNumber (immutable) is nonempty String of Digits ONLY and follow this format '05x xxx xxxx' of saudi phone numbers
// accountOwnerEmaile (mutable) is nonempty String of letters , digits , special caracters and must follow the staander format for emails 'name@example.com'
// balance (mutable) is the wallet account amount of money that is ono-nigative number
// active (immutable) is the wallet account statuse that is TRUE ones the object is crated


//Abstraction Function:
// Represents a wallet account that is uniqely idntified by "accountID" 
// And the wallet account is belongs to a person whose full name is stored in "accountOwnerFullName"
// The wallet owner phone number is stored in "accountOwnerPhoneNumber"
// The wallet owner email is stored in "accountOwnerEmaile"
// The current amount of money available in the wallet is stored in "balance"
// The wallet considered active  and could use the operations only if "active" is true 
// The wallet considered inactive and could not use the operations if "active" is false.



//class cunstroctor (Creator Operation)
public Account (String Name ,String PhoneNumber,String Emaile){

if(!isValidName(Name)){
    throw new IllegalArgumentException("Invalid name");
}

if(!isValidPhoneNumber(PhoneNumber)){
    throw new IllegalArgumentException("Invalid phone number");
}

if(!isValidEmail(Emaile)){
    throw new IllegalArgumentException("Invalid phone email");
}

this.accountOwnerFullName=Name;
this.accountOwnerPhoneNumber=PhoneNumber;
this.accountOwnerEmaile=Emaile;
this.balance =0;
this.active=true;
this.accountID=generateUniqueID();
}

/**
 * Generate unique ID when new account created
 * 
 * @return String unique ID for the account 
 */
private String generateUniqueID(){
Random random =new Random();
String id;

do{
long number =1_000_000_000L+(long)(random.nextDouble()*9_000_000_000L);
//
id =String.format("%010d",number);

}while(usedIDs.contains(id));
usedIDs.add(id);

return id;
}

/**
 * Validate the account owner's name
 * @param name (String) , the account owner's name
 * @return true if the name is valid 
 * @return false if the name is not valid 
 */
private boolean isValidName(String name){

if(name==null ||
    name.isBlank() ||
    !name.matches("[a-zA-Z ]+")||
     name.length()>100 ){
        return false;
     }

else 
    return true;
} 


/**
 * Validate the account owner's phone number
 * @param phonenumber (String) , the ccount owner's phone number
 * @return true if the  phone number is valid 
 * @return false if the  phone number is not valid 
 */
private boolean isValidPhoneNumber(String phonenumber){

if(phonenumber== null ||
    !phonenumber.matches("05[0-9]{8}")){
       return false;
       }

else
    return true;
}


/**
 * Validate the account owner's email
 * @param email (String) , the account owner's email
 * @return true if the email is valid 
 * @return false if the email is not valid 
 */
private boolean isValidEmail(String email){

if(email==null ||
   !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")){
       return false;
   }

else 
    return true;
}



/**
 * Deposite money to the account , (Mutator Operation)
 * @param amount (double) , the amount of money that the user wants to deposite to the account
 * @return true if the deposite process done successfully
 * @return false if the deposite process dosen't done successfully
 */
public boolean Deposite(double amount){
boolean Done=false;

if(this.isActiveAccount()&&
    amount>0 &&
    balance>=0)
    {
       balance+=amount;
       Done= true;}

return Done;
}

/**
 * Withdraw money from the account , (Mutator Operation)
 * @param amount (double) , the amount of money that the user wants to Withdraw from the account
 * @return true if the Withdraw process done successfully
 * @return false if the Withdraw process dosen't done successfully
 */
public boolean Withdraw(double amount){
boolean Done=false;

if (this.isActiveAccount()&&
    balance>=0 &&
    amount>0 && 
    amount<=balance){
    
       balance-=amount;
       Done= true;
}
return Done;
}

/**
 * Trancfer money to other account , (Mutator Operation)
 * @param amount (double) , the amount of money that the user wants to Trancfer to other account
 * @return true if the Trancfer process done successfully
 * @return false if the Trancfer process dosen't done successfully
 */
public boolean Trancfer(Account receiver,double amount){
boolean Done=false;

if(receiver==this ||
   receiver==null ||
   !this.isActiveAccount() ||
   !receiver.isActiveAccount() ||
   amount<=0 ||
   this.balance<amount)
{
    return Done;
}

this.balance-=amount;
receiver.balance+=amount;
return Done=true;

}

//ovirride the method equals to compare Account objects ID value NOT the referance
@Override 
public boolean equals(Object thatObject){
//ckeck object type
if(!(thatObject instanceof Account)) return false;
//convert object to Account
Account thatAccount=(Account)thatObject;
//compare values
return this.getAccountID().equals(thatAccount.getAccountID());
}



@Override 
public int hashCode(){
    //this return is used inestaed og the lecture methode because 
    //String class already has hashCode() method
    return accountID.hashCode();
   
}

//(Observer operation)
public boolean isActiveAccount(){
return active;
}

//(Observer operation)
public double getBalance(){
    return balance;
 }

//(Observer operation)
public String getAccountOwnerFullName(){
    return accountOwnerFullName;
}
//(Observer operation)
public String getAccountOwnerEmaile(){
    return accountOwnerEmaile;
}

//(Observer operation)
public String getAccountOwnerPhoneNumber(){
    return accountOwnerPhoneNumber;
}
//(Observer operation)
public String getAccountID(){
    return accountID;
}
    
}
