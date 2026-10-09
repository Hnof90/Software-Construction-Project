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
    
   
       // Representation Invariant (RI):
    // type must not be null or blank.
    // amount must be greater than zero.
    // accountID must be a positive number.

    // Abstraction Function (AF):
    // A Transaction represents a wallet operation
    // with its type, amount, date and time, and account ID. // Transaction constructor
    
    // Transaction constructor
    public Transaction(String type,double amount,long accountID) {

        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException(
                "Transaction type cannot be empty"
            );
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException(
                "Transaction amount must be positive and finite"
            );
        }

        if (accountID <= 0) {
            throw new IllegalArgumentException(
                "Account ID must be positive"
            );
        }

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
    
    // Check whether two transactions are equal
    @Override
    //تقارن معاملتين وتحدد هل بياناتهما متساوية
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Transaction other = (Transaction) obj;

        return Double.compare(amount, other.amount) == 0
                && accountID == other.accountID
                && type.equals(other.type)
                && dateTime.equals(other.dateTime);
    }

    // Generate a hash code for the transaction
    //تنتج رقمًا يُستخدم في هياكل البيانات مثل HashSet وHashMap
    @Override
    public int hashCode() {
        return java.util.Objects.hash(
                type, amount, dateTime, accountID
        );
    }

}
