package OOP;

import java.util.Date;

public class TestUserBean {
	
	public static void main(String[] args) {
		
		UserBean b = new UserBean();
		
		b.setFirstName("harsghit");
		b.setLastName("panchal");
		b.setDob(new Date());
		
		System.out.println(b.getFirstName());
		System.out.println(b.getLastName());
		System.out.println(b.getDob());
	}

}
