public class BankAccount {
    private String accountNumber;
    private Customer accountHolder;
    private double balance;

    BankAccount(String accountNumber, double balance, Customer customer) {
        this.accountNumber = accountNumber;
        if (customer == null) {
            throw new IllegalArgumentException("Customer can not be null!");
        }
        this.accountHolder = customer;
        if (balance < 0) {
            throw new IllegalArgumentException("Initial balance can not be Negative!");
        }
        this.balance = balance;

    }

    public void displayAccountDetails() {
        System.out.println("Account Number:" + accountNumber);
        System.out.println(accountHolder.getName());
        System.out.println("Balance:" + balance);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawl amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Withdrawing:" + amount);
            balance -= amount;
            System.out.println("Remaining Balance:" + balance);
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount is Invaild!");
        } else {
            System.out.println("Depositing:" + amount);
            balance += amount;
            System.out.println("New Balance:" + balance);
        }

    }

    public static void main(String[] args) {
        System.out.println("----------Bank Account----------");

        // Customer customer = new Customer("Vandana", 1001, " gariya@gmail.com");
        // try {
        //     BankAccount obj = new BankAccount("1001", 2000, customer);
        //     obj.displayAccountDetails();
        //     obj.withdraw(1000);
        // } catch (IllegalArgumentException e) {
        //     System.out.println("Account creation failed:" + e.getMessage());
        // }

        Customer c1 = new Customer("Vandana", 1001, "gariya@gmail.com");
        Customer c2 = new Customer("Rahul", 1002, "rahul@gmail.com");

        BankAccount a1 = new BankAccount("101", 2000, c1);
        BankAccount a2 = new BankAccount("102", 3000, c2);

        Bank bank = new Bank();

        bank.addAccount(a1);
        bank.addAccount(a2);
        bank.addAccount(null);

        BankAccount result = bank.findAccountNumber("102");

        if (result != null) {
            result.displayAccountDetails();
        } else {
            System.out.println("Account not found!");
        }

    }
}
