class Account {
    int accNo;
    double balance;

    public Account(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }
}

public class BankingSystem {
    static Account a1 = new Account(101, 5000);
    static Account a2 = new Account(102, 3000);

    public static void transfer(double amount) {
        System.out.println("Initiating transfer of Rs." + amount);
        if (a1.balance >= amount) {
            a1.balance -= amount;
            a2.balance += amount;
            System.out.println("Transaction successful!");
        } else {
            System.out.println("Transaction failed! Insufficient balance.");
        }
    }

    public static void showBalances() {
        System.out.println("Account 1 Balance: " + a1.balance);
        System.out.println("Account 2 Balance: " + a2.balance);
    }

    public static void main(String[] args) {
        showBalances();
        transfer(1500);
        showBalances();
        transfer(6000);
    }
}
