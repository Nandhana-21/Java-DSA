package Oops;

class BankAccount{
	private double balance; //variable 
	//Setter Method (set) – Used to assign or update a value.
	//Getter Method (get) – Used to retrieve or access a value.
	public double getbalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount Deposited");
		}else {
			System.out.println("Invalid");
		}
	}
	
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("Withdraw Successful");
		}else {
			System.out.println("Insufficient Balance");
		}
	}
}
public class Encapsulation {
	// binding code and data to a single unit
    //It means hiding data using private variables and accessing or modifying data queue to public methods.		
	public static void main(String[] args) {
		BankAccount b =new BankAccount();
		b.deposit(5000);
		b.withdraw(2000);
		System.out.println(b.getbalance());
	}

}
