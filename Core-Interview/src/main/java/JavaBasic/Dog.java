package JavaBasic;

public class Dog extends animal {

	public Dog(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void sound() {
		System.out.println(name + "woof");

	}

}
