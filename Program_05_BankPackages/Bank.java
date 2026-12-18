import reports.*;
import transaction.*;
public class Bank {
    public static void main(String[] args) {
        Account acc = new Account("101", 1000.00f);
        acc.deposit(200);
        acc.withdrawl(1500);
        GenerateReport r = new GenerateReport();
        r.generate(acc);
    }
}
