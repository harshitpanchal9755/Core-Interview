package Other;

public class testConstructorCalling extends ConstructorCalling {

	public testConstructorCalling(String fName, String lName) {
		super(fName, lName);

	}

	public static void main(String[] args) {
		testConstructorCalling t = new testConstructorCalling("harshit", "password");
	}

}
