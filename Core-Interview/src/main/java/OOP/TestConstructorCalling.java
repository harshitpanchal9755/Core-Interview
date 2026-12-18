package OOP;

import Other.ConstructorCalling;

public class TestConstructorCalling extends ConstructorCalling{
	
	public TestConstructorCalling(String firstname, String lastname) {
		super(firstname, lastname);
	}
	
	public TestConstructorCalling(String firstname) {
		super(firstname);
	}
	
	public static void main(String[] args) {
		
		TestConstructorCalling test = new TestConstructorCalling("hello");
	}

}
