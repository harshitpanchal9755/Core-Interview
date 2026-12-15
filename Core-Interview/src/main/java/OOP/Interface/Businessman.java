package OOP.Interface;

public class Businessman implements Richman, SocialMedia{

	@Override
	public void helpToOther() {
		System.out.println("it help to other");
	}

	@Override
	public void earnMoney() {
		System.out.println("eranmoney");
	}

	@Override
	public void donation() {
		System.out.println("Donation");
		
	}

	@Override
	public void party() {
		System.out.println("party");
	}
	
	

}
