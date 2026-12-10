
package JavaBasic;

public class Example3 implements Cloneable {

	public void display() {
		System.out.println("Object created using clone()");
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	public static void main(String[] args) {
		try {
			Example3 original = new Example3();

			Example3 clone = (Example3) original.clone();

			clone.display();

		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
	}
}
