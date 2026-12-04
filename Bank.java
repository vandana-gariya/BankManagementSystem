import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public void addAccount(BankAccount account) {

        if(account==null){
            System.out.println("Not accepted!");
            return;
        }

        for (BankAccount s : accounts) {
            if (account.getAccountNumber().equals(s.getAccountNumber())) {
                System.out.println("Already exists");
                return;
            }
        }
        accounts.add(account);

    }

    public BankAccount findAccountNumber(String accountNumber) {
        for (BankAccount number : accounts) {
            if (accountNumber.equals(number.getAccountNumber())) {
                return number;
            }
        }
        return null;

    }
}
