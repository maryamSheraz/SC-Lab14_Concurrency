package lab14;

import java.util.concurrent.atomic.AtomicInteger;

class BankAccount {
    AtomicInteger balance = new AtomicInteger(1000);

    void deposit(int amount) {
        balance.addAndGet(amount);
        System.out.println("Deposited: " + amount);
    }

    void withdraw(int amount) {
        balance.addAndGet(-amount);
        System.out.println("Withdrawn: " + amount);
    }

    int getBalance() {
        return balance.get();
    }
}

class Client extends Thread {
    BankAccount account;

    Client(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            account.withdraw(50);
        }
    }
}

public class Task4_BankSystem {
    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount();

        Client c1 = new Client(account);
        Client c2 = new Client(account);
        Client c3 = new Client(account);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Balance: " + account.getBalance());
    }
}
