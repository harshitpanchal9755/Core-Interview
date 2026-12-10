package JavaBasic;

public interface InterfaceAnimal {
	void sound();


	default void sleep() {
		System.out.println("Animal is sleeping");
	}

	// Static method (with body) - Java 8 and above
	static void staticMethod() {
		System.out.println("Static method in interface");

	}

}
