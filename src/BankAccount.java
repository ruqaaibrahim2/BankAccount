

class BankAccount {
    int accNumber;
    String name;
    double balance;

    BankAccount(int accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Not enough balance");
        }
        balance -= amount;
    }

    double getBalance() {
        return balance;
    }
}
