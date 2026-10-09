// This class manages wallet transaction history.
// مسؤول عن حفظ المعاملات وايترجاعها والبحث فيها 

import java.util.ArrayList;
import java.util.List;

// This class manages wallet transaction history.
public class TransactionManager {

    // Store all transactions
    private final List<Transaction> transactions = new ArrayList<>();

    // Add a transaction to the history
    public void addTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException(
                "Transaction cannot be null"
            );
        }

        transactions.add(transaction);
    }

    // Get all transactions for an account
    public List<Transaction> getTransactionHistory(long accountID) {
        List<Transaction> history = new ArrayList<>();

        for (Transaction transaction : transactions) {
            if (transaction.getAccountID() == accountID) {
                history.add(transaction);
            }
        }

        return List.copyOf(history);
    }

    // Search transactions by type
    public List<Transaction> searchTransactions(
            long accountID, String type) {

        List<Transaction> results = new ArrayList<>();

        if (type == null || type.isBlank()) {
            return results;
        }

        for (Transaction transaction : transactions) {
            if (transaction.getAccountID() == accountID
                    && transaction.getType().equalsIgnoreCase(type)) {
                results.add(transaction);
            }
        }
//يرجع نسخه غير قابله للتعديل من القائمه الناتجه 
        return List.copyOf(results);
    }
}

