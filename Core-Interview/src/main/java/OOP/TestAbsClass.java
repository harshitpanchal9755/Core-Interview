package OOP;

public class TestAbsClass extends AbstractClass {

	@Override
	public void show() {
		System.out.println("hello");

	}
	
	public TestAbsClass(String name) {
		super(name);
		System.out.println(name);
	}
	
	public static void main(String[] args) {
		
		TestAbsClass abs = new TestAbsClass("rishab");
		
		abs.show();
		AbstractClass.simple();// static method class name se call hota hai 
		
		
	}

}
