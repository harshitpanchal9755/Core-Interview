package OOP.withoutconstructor;

public class TestShape {

	public static void main(String[] args) {

		Shape[] s = new Shape[2];

		s[0] = new Triangle();
		s[1] = new Rectangle();

		Triangle t = (Triangle) s[0];// typecasting mean on data type converted the other data type is called type casting
		

		t.setBase(3);
		t.setHeight(4);

		Rectangle r = (Rectangle) s[1];

		r.setLength(5);
		r.setWidth(6);

		for (int i = 0; i < s.length; i++) {
			s[i].area();

		}

		

	}

}
