package OOP.MethodOverLoading;

public class testPerson {
	
	public static void main(String[] args) {
		
		Person p = new Person();
		
		p.login("harshitpanchal@gmail.com");
		p.login("harshitpanchal@gmail.com", "Harshit@12");
		p.login("harshitpanchal@gmail.com", "Harshit@12", "harshit");
	}

}
