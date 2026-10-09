// الكلاس ذا مسؤول عن اداره حسابات المحفظه
// It allows creating new accounts and searching for existing accounts
import java.util.HashMap;
import java.util.Map;
public class WalletAccountManager {

    // Store accounts using their email
    private Map<String, Account> accounts = new HashMap<>();

    // Create a new account
    public Account createAccount(
            String fullName,
            String email,
            String phoneNumber) {

        if (fullName == null || fullName.isBlank()
                || email == null || email.isBlank()
                || phoneNumber == null || phoneNumber.isBlank()) {
            return null;
        }
        if (accounts.containsKey(email)) {
            return null;
        }
        Account account = new Account(fullName, email, phoneNumber);
        accounts.put(email, account);
        return account;
    }
    //Find an account using its email
    public Account findAccountByEmail(String email){
        if (email == null){
            return null;
        
        }
        return accounts.get(email);
    } 
    // Login function
    //ملاحظه : الداله هذي تتحقق فقط من الايميل ماله علاقه بتسجيل الدخول بكلمه المرور
    public Account login(String email){
        if (email == null || email.isBlank()) {
            return null;
            
        }
        return findAccountByEmail(email);
    }
}
