package transaction;

public class Account {
    public String accountNumber;
    public float balance;

    public Account(String no, float bal){
        accountNumber = no;
        balance = bal;
    }

    public void deposit(float amount){
        balance += amount;
        System.out.println("Deposited. New Balance: " + balance);
    }

    public void withdrawl(float amount){
        if(amount > balance){
            System.out.println("Amount exceeds balance.");
        }
        else{
            balance -= amount;
            System.out.println("Withdrawn. New Balance: " + balance);
        }
    }
}
