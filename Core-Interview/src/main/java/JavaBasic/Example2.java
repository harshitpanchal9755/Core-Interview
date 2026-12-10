package JavaBasic;

import java.lang.reflect.Constructor;

public class Example2 {
	  public void display() {
	        System.out.println("Object created using Constructor.newInstance()");
	    }

	    public static void main(String[] args) {
	        try {
	            Constructor<Example2> constructor = Example2.class.getDeclaredConstructor();
	            Example2 example = constructor.newInstance();
	            example.display();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

}
}
