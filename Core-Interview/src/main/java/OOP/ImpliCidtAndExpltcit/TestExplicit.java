package OOP.ImpliCidtAndExpltcit;

public class TestExplicit extends Explicit {

	public TestExplicit(String firstName) {
		super(firstName);
		System.out.println(firstName);
	}
	
	public static void main(String args[]) {
		
		TestExplicit test = new TestExplicit("hello");
		
	}

}
