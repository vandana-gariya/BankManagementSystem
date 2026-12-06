public class CurrentAccount extends BankAccount {
    private double overdraftLimit;
    
    public CurrentAccount(String accountNumber, double balance, Customer customer,double overdraftLimit){
        super(accountNumber, balance, customer);
        if(overdraftLimit<0){
            throw new IllegalArgumentException("Can not be negative");
        }
        this.overdraftLimit=overdraftLimit;

    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }

    @Override 
    public void displayAccountDetails(){
        super.displayAccountDetails();
        System.out.println("Overdraft Limit:"+ overdraftLimit);
    }

    @Override 
    public double calculateCharges(){
        return 20;
    }
}
