public abstract class BankAccount {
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

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawl amount!");
        } else if (amount > balance) {
            throw new InsufficientBalanceException("Balance is insufficient!");
        } else {
            System.out.println("Withdrawing:" + amount);
            balance -= amount;
            System.out.println("Remaining Balance:" + balance);
        }
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount is Invalid!");
        } else {
            System.out.println("Depositing:" + amount);
            balance += amount;
            System.out.println("New Balance:" + balance);
        }

    }

    public abstract double calculateCharges();

    
}
