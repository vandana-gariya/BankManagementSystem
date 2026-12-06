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
        System.out.println("Account is added");

    }

    public BankAccount findAccountNumber(String accountNumber) {
        for (BankAccount number : accounts) {
            if (accountNumber.equals(number.getAccountNumber())) {
                return number;
            }
        }
        return null;

    }

    public void displayAllAccounts(){
        if(accounts.isEmpty()){
            System.out.println("No Accounts Available!");
        }else{
            for(BankAccount account:accounts){
                account.displayAccountDetails();
            }
        }
    }

    public void transfer(String senderAccountNumber, String recieverAccountNumber, double amount){
       BankAccount sender= findAccountNumber(senderAccountNumber);
       BankAccount reciever= findAccountNumber(recieverAccountNumber);

       if(amount<=0){
        throw new IllegalArgumentException("Amount is invalid!");
       }

       if(sender==null || reciever==null){
        System.out.println("Transfer can not possible");
        return;
       }

       if(sender.getAccountNumber().equals(reciever.getAccountNumber())){
        System.out.println("Invalid account number!");
        return;
       }

       try{
        sender.withdraw(amount);
        reciever.deposit(amount);

        System.out.println("Transfer is Successful!");
       }catch (InsufficientBalanceException e){
        System.out.println(e.getMessage());
       }catch(InvalidAmountException e){
        System.out.println(e.getMessage());
       }
       
    }
}
