package OOP.Shallow;

public class Shallow implements Cloneable{
	
	public int balance;
	public Address address;
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
	

}
