package OOP.MethodOveriding;

public class TestShape {
	
	public static void main(String[] args) {
		
		Rectangle r = new Rectangle();
		
		r.setLength(20);
		r.setWidth(30);
		
		System.out.println(r.area()); // 600
		
		Triangle t = new Triangle();
		
		t.setBase(20);
		t.setHeight(30);
		
		System.out.println(t.area()); // 600
		
		Shape r1 = new Rectangle();
		System.out.println(r1.area());
		
		
		Rectangle r2 = (Rectangle) r1;
		
		r2.setLength(34);
		r2.setWidth(37);
		
		System.out.println(r2.area());
	}

}
