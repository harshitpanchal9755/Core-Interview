package JavaBasic;

public abstract class animal {
	
	 // Instance variable
    String name;

    // Constructor
    public animal(String name) {
        this.name = name;
    }

    // Abstract method (no body)
    public abstract void sound();

    // Concrete method (with body) with merge
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
}
	
	


