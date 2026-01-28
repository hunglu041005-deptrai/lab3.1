public class bai5 {
    String accountNumber;
    String ownerName;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (amount <= balance)
            balance -= amount;
        else
            System.out.println("Khong du tien!");
    }

    double checkBalance() {
        return balance;
    }

    void display() {
        System.out.println("STK: " + accountNumber +
                " – Chu tai khoan: " + ownerName +
                " – So du: " + balance);
    }

 public static void main(String[] args) {
    bai5 b = new bai5();
    b.accountNumber = "123456";
    b.ownerName = "Hung";
    b.balance = 5000000;

    b.deposit(2000000);
    b.withdraw(1000000);
    b.display();
}
}
