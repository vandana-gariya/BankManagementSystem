public class SavingAccount extends BankAccount {
    private double interestRate;

    public SavingAccount(String accountNumber, double balance, Customer customer,double interestRate){
        super( accountNumber,balance,customer);
        this.interestRate=interestRate;
        
    }

    public double getInterestRate(){
        return interestRate;
    }

    public double calculateIntrest(){
        double interest;
        interest=(getBalance()*interestRate)/100;

        return interest;
    }

    @Override
    public void  displayAccountDetails(){
      super.displayAccountDetails();
       System.out.println("Interest rate:" + interestRate);
    }

    @Override 
    public double calculateCharges(){
        return 10;
    }

    
    
}
