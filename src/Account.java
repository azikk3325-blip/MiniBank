import java.util.ArrayList;
import java.util.List;

/**
 * Account - mijozning bank hisob raqami.
 * Pul qo'yish, yechish va tranzaksiyalar tarixini saqlaydi.
 */
public class Account {
    private final String number;
    private final Customer owner;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    public Account(String number, Customer owner) {
        this.number = number;
        this.owner = owner;
        this.balance = 0;
    }

    public String getNumber() { return number; }
    public Customer getOwner() { return owner; }
    public double getBalance() { return balance; }
    public List<Transaction> getHistory() { return history; }

    /** Hisobga pul qo'yish. */
    public void deposit(double amount, String note) {
        checkAmount(amount);
        balance += amount;
        history.add(new Transaction(Transaction.Type.KIRIM, amount, balance, note));
    }

    /** Hisobdan pul yechish. */
    public void withdraw(double amount, String note) {
        checkAmount(amount);
        if (amount > balance) {
            throw new IllegalStateException("Mablag' yetarli emas! Hisob: " + number
                    + ", qoldiq: " + Bank.money(balance) + " so'm");
        }
        balance -= amount;
        history.add(new Transaction(Transaction.Type.YECHISH, amount, balance, note));
    }

    // O'tkazma uchun ichki metodlar (Bank klassi chaqiradi)
    void transferOut(double amount, String toNumber) {
        checkAmount(amount);
        if (amount > balance) {
            throw new IllegalStateException("O'tkazma uchun mablag' yetarli emas! Qoldiq: "
                    + Bank.money(balance) + " so'm");
        }
        balance -= amount;
        history.add(new Transaction(Transaction.Type.OTKAZMA_CHIQIM, amount, balance, "-> " + toNumber));
    }

    void transferIn(double amount, String fromNumber) {
        balance += amount;
        history.add(new Transaction(Transaction.Type.OTKAZMA_KIRIM, amount, balance, "<- " + fromNumber));
    }

    private void checkAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Summa musbat bo'lishi kerak");
        }
    }

    /** Tranzaksiyalar tarixini chiqarish. */
    public void printHistory() {
        System.out.println();
        System.out.println("Hisob " + number + " (" + owner.getFullName() + ") - tranzaksiyalar tarixi:");
        System.out.println("-".repeat(100));
        if (history.isEmpty()) {
            System.out.println("Tranzaksiyalar yo'q");
        }
        for (Transaction t : history) {
            System.out.println(t);
        }
        System.out.println("-".repeat(100));
        System.out.println("Joriy qoldiq: " + Bank.money(balance) + " so'm");
    }

    @Override
    public String toString() {
        return String.format("%s | %-18s | %15s so'm", number, owner.getFullName(), Bank.money(balance));
    }
}
