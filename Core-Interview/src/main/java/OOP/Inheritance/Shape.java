package OOP.Inheritance;

public class Shape {

	public String color;
	public String name;

	public String getColor() {
		return color;
	}

	public void setColor(String Color) {
		this.color = color;

	}

	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	public void area() {
		System.out.println("Shape Area");
	}

}
