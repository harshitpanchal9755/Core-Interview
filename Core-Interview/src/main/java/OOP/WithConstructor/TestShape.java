package OOP.WithConstructor;

public class TestShape {
	
	public static void main(String[] args) {
	
	Shape[] s = new Shape[2];
	
	s[0] = new Rectangle(4,4);
	s[1] = new Triangle(5, 9);
	
	for(int i = 0; i < s.length; i++) {
		s[i].area();
	}

	
	}
}
