package OOP;

public class ConstructrorCalling {
	
	private String firstname;
	private String lastname;
	
	public ConstructrorCalling() {
		System.out.println("default constuctro");
	}
	
	public ConstructrorCalling(String firstname) {
		this();
		this.firstname = firstname;
		System.out.println(firstname);
	}
	
	public ConstructrorCalling(String firstname, String lastname) {
		this(firstname);
		this.lastname = lastname;
		System.out.println(lastname);
	}

}
