import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction - hisobdagi bitta amal (kirim, chiqim, o'tkazma).
 */
public class Transaction {
    public enum Type { KIRIM, YECHISH, OTKAZMA_CHIQIM, OTKAZMA_KIRIM }

    private static int counter = 1;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private final int id;
    private final Type type;
    private final double amount;
    private final double balanceAfter;
    private final String note;
    private final LocalDateTime time;

    public Transaction(Type type, double amount, double balanceAfter, String note) {
        this.id = counter++;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.note = note;
        this.time = LocalDateTime.now();
    }

    public Type getType() { return type; }
    public double getAmount() { return amount; }
    public double getBalanceAfter() { return balanceAfter; }

    @Override
    public String toString() {
        String sign = (type == Type.KIRIM || type == Type.OTKAZMA_KIRIM) ? "+" : "-";
        return String.format("%3d | %s | %-14s | %s%12s | qoldiq: %12s | %s",
                id, time.format(FMT), type, sign, Bank.money(amount), Bank.money(balanceAfter), note);
    }
}
