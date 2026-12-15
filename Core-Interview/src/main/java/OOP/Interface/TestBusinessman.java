package OOP.Interface;

public class TestBusinessman {

	public static void main(String[] args) {

		Businessman b = new Businessman();

		b.helpToOther();
		b.earnMoney();
		b.donation();
		b.party();
		System.out.println(".................................");

		Richman r = new Businessman();

		r.earnMoney();
		r.donation();
		r.party();

		System.out.println("....................................");

		SocialMedia s = new Businessman();

		s.helpToOther();

	}

}
