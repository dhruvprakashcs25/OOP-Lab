package reports;
import transaction.*;
public class GenerateReport {
    public void generate(Account acc){
        System.out.println("Report:");
        System.out.println("Account Number : " + acc.accountNumber);
        System.out.println("Balance : " + acc.balance);
    }
}
