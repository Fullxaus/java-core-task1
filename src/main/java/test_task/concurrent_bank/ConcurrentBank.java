package test_task.concurrent_bank;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class ConcurrentBank {

    private final AtomicLong nextAccountNumber = new AtomicLong(1);
    private final ConcurrentHashMap<Long, BankAccount> accounts = new ConcurrentHashMap<>();

    public BankAccount createAccount(int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }

        long accountNumber = nextAccountNumber.getAndIncrement();
        BankAccount account = new BankAccount(accountNumber, initialBalance);
        accounts.put(accountNumber, account);
        return account;
    }

    public void transfer(BankAccount from, BankAccount to, int amount) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("Счета не могут быть null");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма перевода не может быть отрицательной");
        }
        if (from == to) {
            return;
        }

        BankAccount first = from.getAccountNumber() < to.getAccountNumber() ? from : to;
        BankAccount second = first == from ? to : from;

        synchronized (first) {
            synchronized (second) {
                from.withdraw(amount);
                to.deposit(amount);
            }
        }
    }

    public int getTotalBalance() {
        int total = 0;
        for (BankAccount account : accounts.values()) {
            total += account.getBalance();
        }
        return total;
    }
}
