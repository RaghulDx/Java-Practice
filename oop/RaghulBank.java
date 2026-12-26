package oop;

import java.util.ArrayList;
import java.util.List;

/** Mini project: accounts with history, interest and safe transfers (amounts in paise). */
public class RaghulBank {
    static class Account {
        private final String holder;
        private final List<String> history = new ArrayList<>();
        protected long balance;

        Account(String holder) { this.holder = holder; }

        void deposit(long amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            balance += amount;
            history.add("+" + rupees(amount));
        }

        void withdraw(long amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            if (amount > available()) throw new IllegalStateException(holder + " has insufficient funds");
            balance -= amount;
            history.add("-" + rupees(amount));
        }

        long available() { return balance; }

        void transferTo(Account other, long amount) {
            withdraw(amount);
            other.deposit(amount);
        }

        void statement() { System.out.println(holder + " " + history + " balance " + rupees(balance)); }
    }

    static class Savings extends Account {
        Savings(String holder) { super(holder); }
        void addInterest(double percent) { deposit(Math.round(balance * percent / 100)); }
    }

    static class Current extends Account {
        private final long overdraft;
        Current(String holder, long overdraft) {
            super(holder);
            this.overdraft = overdraft;
        }
        @Override long available() { return balance + overdraft; }
    }

    static String rupees(long paise) { return String.format("%.2f", paise / 100.0); }

    public static void main(String[] args) {
        Savings savings = new Savings("Raghul");
        Current shop = new Current("Book shop", 50_000);
        savings.deposit(500_000);
        savings.addInterest(4);
        savings.transferTo(shop, 120_000);
        shop.withdraw(150_000);
        try {
            savings.withdraw(900_000);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        savings.statement();
        shop.statement();
    }
}
