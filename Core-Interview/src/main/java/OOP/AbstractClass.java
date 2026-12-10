package OOP;

public abstract class AbstractClass {

	public String name;

	
	public AbstractClass(String name) {
		this.name = name;
	}

	public abstract void show();

	public static void simple() {
		System.out.println("hii");
	}

}
