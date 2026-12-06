import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        int choice;
        do {
            System.out.println(
                    "1. Create Saving Account\n 2. Create Current Account \n 3. Withdraw Money\n 4. Deposit Money\n 5. Transfer Money\n 6. Search Account\n 7. Display All Accounts\n 8.Exit\n  Enter your choice:");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    // creating saving account
                    System.out.println("Enter your name:");
                    sc.nextLine();
                    String Sac_name = sc.nextLine();

                    System.out.println("Enter your customerID:");
                    int Sac_id = sc.nextInt();

                    System.out.println("Enter your email:");
                    String Sac_email = sc.next();

                    System.out.println("Enter account number:");
                    String SavingAccountNumber = sc.next();

                    System.out.println("Enter initial balance:");
                    double Sac_balance = sc.nextDouble();

                    System.out.println("Enter interest rate:");
                    double interestRate = sc.nextDouble();

                    Customer c1 = new Customer(Sac_name, Sac_id, Sac_email);
                    BankAccount ac1 = new SavingAccount(SavingAccountNumber, Sac_balance, c1, interestRate);
                    bank.addAccount(ac1);
                    System.out.println("Saving Account created successfully!");

                    break;

                case 2:
                    // Create Current Account
                    System.out.println("Enter your name:");
                    sc.nextLine();
                    String Cac_name = sc.nextLine();

                    System.out.println("Enter your customerID:");
                    int Cac_id = sc.nextInt();

                    System.out.println("Enter your email:");
                    String Cac_email = sc.next();

                    System.out.println("Enter account number:");
                    String CurrentAccountNumber = sc.next();

                    System.out.println("Enter initial balance:");
                    double Cac_balance = sc.nextDouble();

                    System.out.println("Enter Overdraft limit:");
                    double overdraft = sc.nextDouble();

                    Customer c2 = new Customer(Cac_name, Cac_id, Cac_email);
                    BankAccount ac2 = new CurrentAccount(CurrentAccountNumber, Cac_balance, c2, overdraft);
                    bank.addAccount(ac2);
                    System.out.println("Current Account created successfully!");
                    break;

                case 3:
                    // withdraw
                    System.out.println("Enter Account Number:");
                    String accountNumber1 = sc.next();
                    System.out.println("Enter amount to withdraw:");
                    double withdrawAmount = sc.nextDouble();
                    BankAccount AC1 = bank.findAccountNumber(accountNumber1);
                    if (AC1 == null) {
                        System.out.println("Account does not exist!");
                        break;
                    }
                    try {
                        AC1.withdraw(withdrawAmount);
                    } catch (InsufficientBalanceException e) {
                        System.out.println(e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    //deposit
                    System.out.println("Enter Account Number:");
                    String accountNumber2 = sc.next();

                    System.out.println("Enter amount to deposit:");
                    double depositAmount = sc.nextDouble();

                    BankAccount AC2 = bank.findAccountNumber(accountNumber2);
                    if (AC2 == null) {
                        System.out.println("Account does not exist!");
                        break;
                    }
                    try {
                        AC2.deposit(depositAmount);
                    } catch (InvalidAmountException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 5:
                    //transfering amount
                    System.out.println("Enter Sender Account number:");
                    String SenderAcNum = sc.next();

                    System.out.println("Enter Reciever Account number:");
                    String RecieverAcNum = sc.next();

                    System.out.println("Enter the amount to transfer:");
                    double transferAmount = sc.nextDouble();

                    bank.transfer(SenderAcNum, RecieverAcNum, transferAmount);
                    break;

                case 6:
                    System.out.println("Enter the Account Number:");    
                    String account = sc.next();
                    
                    BankAccount result=bank.findAccountNumber(account);
                    if(result==null){
                        System.out.println("Account not found!");
                    }else{
                        result.displayAccountDetails();  
                    }
                    break;

                case 7:
                    System.out.println("Displaying all account details");
                    bank.displayAllAccounts();
                    break;  

                case 8:
                    System.out.println("Thank you for using our bank!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();

    }
}
