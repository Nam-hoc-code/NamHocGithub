package OOP;

public class Entry_Bank_account {
    public static void main(String[] args) {
        Bank_account customer1 = new Bank_account(1000,"Nam",2000);
        customer1.display();
        customer1.withdraw(2100); // rút tiền.
        customer1.deposit(600);
        System.out.println("Balance: " + customer1.getBalance());
        customer1.deposit(2000);
        System.out.println("Balance: " + customer1.getBalance());
        customer1.withdraw(1500);
        System.out.println("Balance: " + customer1.getBalance());

    }
}
