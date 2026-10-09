//هذا الكلاس لسجل المعاملات 
//This class represents a wallet transaction
import java.time.LocalDateTime;

public class Transaction {
    
    //transaction data
    //(Immutable Object)حطيت فاينل عشان يمنع تغيير قيمته بعد تعيينها
    private final String type;
    private final double amount;
    private final LocalDateTime dateTime;
    private final long accountID;
    
    // Transaction constructor
    public Transaction(
            String type,
            double amount,
            long accountID) {

        this.type = type;
        this.amount = amount;
        this.accountID = accountID;
        this.dateTime = LocalDateTime.now();
    }

    // Get transaction type
    public String getType() {
        return type;
    }

    // Get transaction amount
    public double getAmount() {
        return amount;
    }

    // Get transaction date and time
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    // Get account ID
    public long getAccountID() {
        return accountID;
    }
}
