import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Bank - mijozlar va hisob raqamlarini boshqaradi.
 */
public class Bank {
    private final String name;
    private final List<Customer> customers = new ArrayList<>();
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int nextCustomerId = 1;
    private long nextAccountNo = 1;

    public Bank(String name) {
        this.name = name;
    }

    /** 1250000 -> "1 250 000" */
    public static String money(double amount) {
        return String.format(Locale.US, "%,.0f", amount).replace(',', ' ');
    }

    // ---------- Mijozlar ro'yxatini boshqarish ----------

    public Customer addCustomer(String fullName, String passport, String phone) {
        for (Customer c : customers) {
            if (c.getPassport().equals(passport)) {
                throw new IllegalArgumentException("Bu pasport bilan mijoz allaqachon bor: " + passport);
            }
        }
        Customer c = new Customer(nextCustomerId++, fullName, passport, phone);
        customers.add(c);
        return c;
    }

    public Customer findCustomer(int id) {
        for (Customer c : customers) {
            if (c.getId() == id) {
                return c;
            }
        }
        throw new IllegalArgumentException("Mijoz topilmadi: #" + id);
    }

    public boolean removeCustomer(int id) {
        Customer c = findCustomer(id);
        for (Account a : c.getAccounts()) {
            if (a.getBalance() > 0) {
                throw new IllegalStateException(c.getFullName()
                        + " hisobida pul bor, avval yechib olish kerak");
            }
        }
        for (Account a : c.getAccounts()) {
            accounts.remove(a.getNumber());
        }
        return customers.remove(c);
    }

    public void printCustomers() {
        System.out.println();
        System.out.println("========== " + name + " - MIJOZLAR RO'YXATI ==========");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    // ---------- Hisob raqami yaratish ----------

    public Account openAccount(Customer customer) {
        String number = String.format("8600 1234 %04d %04d", nextAccountNo / 10000, nextAccountNo % 10000);
        nextAccountNo++;
        Account a = new Account(number, customer);
        customer.addAccount(a);
        accounts.put(number, a);
        return a;
    }

    public Account findAccount(String number) {
        Account a = accounts.get(number);
        if (a == null) {
            throw new IllegalArgumentException("Hisob raqami topilmadi: " + number);
        }
        return a;
    }

    public void printAccounts() {
        System.out.println();
        System.out.println("========== HISOB RAQAMLARI ==========");
        for (Account a : accounts.values()) {
            System.out.println(a);
        }
    }

    // ---------- Pul o'tkazish ----------

    public void transfer(String fromNumber, String toNumber, double amount) {
        if (fromNumber.equals(toNumber)) {
            throw new IllegalArgumentException("O'z hisobiga o'tkazib bo'lmaydi");
        }
        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);
        from.transferOut(amount, toNumber);
        to.transferIn(amount, fromNumber);
        System.out.println("O'tkazma bajarildi: " + money(amount) + " so'm  "
                + from.getOwner().getFullName() + " -> " + to.getOwner().getFullName());
    }
}
