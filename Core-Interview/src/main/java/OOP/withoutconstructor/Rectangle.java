package OOP.withoutconstructor;

public class Rectangle extends Shape {
	
	public double length;
	public double width;
	
	public double getLength() {
		return length;
		
	}
	
	public void setLength(double length) {
		this.length = length;
		
	}
	
	public double getWidth() {
		return width;
		
	}
	
	public void setWidth(double width) {
		this.width = width;
		
	}
	
	public double area() {
		double rarea = length * width;
		
		System.out.println("Rectangle = " + rarea);
		return rarea;
	}

}
