public class Customer {
   private String customerName;
   private int customerID;
   private String email;

   Customer(String name, int iD,String email){
    if (name == null || name.isBlank()) {
        throw new IllegalArgumentException("Customer name cannot be empty!");
    }
    if (email== null || name.isBlank()) {
        throw new IllegalArgumentException("email cannot be empty!");
    }
    this.customerName= name;
    this.customerID=iD;
    this.email=email;
   }

   public String getName(){
    return customerName;
   }
   public int getID(){
    return customerID;
   }
   public String getEmail(){
    return email;
   }
    
}