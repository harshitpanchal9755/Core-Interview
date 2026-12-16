package OOP.Inheritance;

public class TestShape {
	
	public static void main(String[] args) {
		
		Shape s = new Shape();
		
		s.area();
		
		Rectangle r = new Rectangle();
		
		r.setLength(4);
		r.setWidth(5);
		r.setName("Circle");
		r.setColor("blue");
		
		System.out.println(r.getColor());
		System.out.println(r.getLength());
		System.out.println(r.getName());
		System.out.println(r.getWidth());
		
		r.area();
	}

}
