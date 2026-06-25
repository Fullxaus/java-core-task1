package test_task.concurrent_bank;

public class BankAccount {

    private final long accountNumber;
    private int balance;

    BankAccount(long accountNumber, int initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public synchronized void deposit(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма пополнения не может быть отрицательной");
        }
        balance += amount;
    }

    public synchronized void withdraw(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сумма снятия не может быть отрицательной");
        }
        if (balance < amount) {
            throw new IllegalStateException("Недостаточно средств на счёте " + accountNumber);
        }
        balance -= amount;
    }

    public synchronized int getBalance() {
        return balance;
    }
}
