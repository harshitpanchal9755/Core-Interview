package OOP.MethodReturn;

public class Circle extends Shape{
	
	private double radius;
	
	public static final double PI = 3.14;	
	
	
	public Circle(double radius) {
		this.radius = radius;
	}
	
	public double area() {
		double carea = PI * radius * radius;
		System.out.println("Area circlr" + carea);
		return carea;
	}

}
