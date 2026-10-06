//This is the model
public class Account{
private int AccountID;
private String AccountOwnerFullName;
private double Balance;
private String AccountOwnerEmaile;
private String AccountOwnerPhoneNumber;
private static HashSet<Long> usedIDs = new HashSet<>();

private Account (String AccountOwnerFullName , String AccountOwnerEmaile,String AccountOwnerPhoneNumber){
this.AccountOwnerFullName=AccountOwnerFullName;
this.AccountOwnerEmaile=AccountOwnerEmaile;
this.AccountOwnerPhoneNumber=AccountOwnerPhoneNumber;
this.Balance =0;
this.AccountID=
}


private long generateUniqueID(){
Random random =new Random();
long id;

do{
id =1_000_000_000L+(long)(random.nextDouble()*9_000_000_000L);
}while(usedIDs.contains(id));
usedIDs.add(id);

return id;
}



    
}