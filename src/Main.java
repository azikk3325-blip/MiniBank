/**
 * Mini bank boshqaruv tizimi
 *  - Customer, Account, Transaction, Bank klasslari
 *  - Mijoz ro'yxatini boshqarish
 *  - Hisob raqami yaratish
 *  - Pul o'tkazish va yechish
 *  - Tranzaksiyalar tarixini chiqarish
 */
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("MINI BANK");

        // 1. Mijozlarni qo'shish
        Customer aziz = bank.addCustomer("Aziz Karimov", "AB1234567", "+998 90 111 22 33");
        Customer malika = bank.addCustomer("Malika Yusupova", "AC7654321", "+998 93 444 55 66");
        Customer jasur = bank.addCustomer("Jasur Toshmatov", "AD1112223", "+998 97 777 88 99");

        // 2. Hisob raqamlarini yaratish
        Account a1 = bank.openAccount(aziz);
        Account a2 = bank.openAccount(aziz);     // Azizning ikkinchi hisobi
        Account m1 = bank.openAccount(malika);
        Account j1 = bank.openAccount(jasur);
        bank.printCustomers();

        // 3. Pul qo'yish
        a1.deposit(5_000_000, "Oylik maosh");
        m1.deposit(2_500_000, "Naqd pul");
        j1.deposit(300_000, "Naqd pul");

        // 4. Pul yechish
        System.out.println();
        a1.withdraw(750_000, "Bankomat");

        // 5. Pul o'tkazish
        bank.transfer(a1.getNumber(), m1.getNumber(), 1_200_000);
        bank.transfer(m1.getNumber(), j1.getNumber(), 400_000);
        bank.transfer(a1.getNumber(), a2.getNumber(), 1_000_000);

        // 6. Xatolarni tekshirish
        try {
            j1.withdraw(5_000_000, "Bankomat");
        } catch (IllegalStateException e) {
            System.out.println("Xato: " + e.getMessage());
        }
        try {
            bank.transfer(m1.getNumber(), "8600 0000 0000 9999", 100_000);
        } catch (IllegalArgumentException e) {
            System.out.println("Xato: " + e.getMessage());
        }
        try {
            bank.addCustomer("Boshqa odam", "AB1234567", "+998 99 000 00 00");
        } catch (IllegalArgumentException e) {
            System.out.println("Xato: " + e.getMessage());
        }

        // 7. Hisoblar va tranzaksiyalar tarixi
        bank.printAccounts();
        a1.printHistory();
        m1.printHistory();
        j1.printHistory();
    }
}
