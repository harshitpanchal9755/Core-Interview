package OOP.encapsulation;

public class Account {

	public double balance = 0;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("balance " + balance);
	}
	
	public void withdraw(double amount) {
		if(balance < amount) {
			
			System.out.println("infussient fumd" + balance);
			
		}else {
			balance = balance - amount;
			System.out.println("balance is withdraw" + balance);
		}
	}

}
