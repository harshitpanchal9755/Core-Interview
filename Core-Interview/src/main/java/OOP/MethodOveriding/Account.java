package OOP.MethodOveriding;

public class Account extends Person{

	@Override
	void loginId() {
		System.out.println("heoo");
	}
	
	public static void main(String[] args) {
		Account acc = new Account();
		acc.loginId();
	}

}
