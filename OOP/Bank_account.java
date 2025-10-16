package OOP;
public class Bank_account {
    private int id;
    private String name;
    private int balance = 0;
    public String Ngay = "9/10/2025";

    public Bank_account(){
        name = "Nam";
        balance = 10;

    }
    public Bank_account(int id, String name){
        this.id = id;
        this.name = name;
    }
    public Bank_account(int id, String name, int balance){
        this.id = id;
        this.name = name;
        this.balance = 0;
    }
    public int getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public int getBalance(){
        return balance;
    }
    public String getNgay(){
        return Ngay;
    }
    public void deposit(int amount){
        balance += amount;
        System.out.println("Deposit amount: " + amount );
    }
    public void withdraw(int amount){
        if (balance < amount){
            System.out.println("That amount exceeds your current balance");
        }
        else{
            balance -= amount;
            System.out.println("With amount: " + amount);
        }
    }
    public void display(){
        System.out.println("Id: " + id);
        System.out.println("Name: "+ name);
        System.out.println("Balance: " + balance);
    }
}











