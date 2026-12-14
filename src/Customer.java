import java.util.ArrayList;
import java.util.List;

/**
 * Customer - bank mijozi.
 * Bir mijozda bir nechta hisob raqami bo'lishi mumkin.
 */
public class Customer {
    private final int id;
    private final String fullName;
    private final String passport;
    private final String phone;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(int id, String fullName, String passport, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.passport = passport;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPassport() { return passport; }
    public String getPhone() { return phone; }
    public List<Account> getAccounts() { return accounts; }

    void addAccount(Account account) {
        accounts.add(account);
    }

    @Override
    public String toString() {
        return String.format("#%d %-18s pasport: %s, tel: %s, hisoblar: %d",
                id, fullName, passport, phone, accounts.size());
    }
}
