package pack1;

import org.testng.annotations.Test;

public class ContactTest {
	
	@Test(groups= {"smoke", "regression"})
	public void createContactTest() {
		
		String BROWSER = System.getProperty("browser");
		String URL = System.getProperty("url");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");

		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		System.out.println("======contact created=======");
	}
	@Test(groups = "regression")
	public void modifyContactTest() {
		System.out.println("======contact modified=======");
	}

}
