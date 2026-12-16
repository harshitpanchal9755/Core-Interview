package OOP.WithConstructor;

public class Rectangle extends Shape {
	
	private double length;
	private double width;

	public Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}
	
	public double area() {
		
		double rarea = length * width;
		
		System.out.println("Retangle = " + rarea);
		
		return rarea;
	}

}
