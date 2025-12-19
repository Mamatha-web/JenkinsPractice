package pack2;

import org.testng.annotations.Test;

public class OrganizationTest {
	
	@Test(groups="smoke")

	public void createOrgTest() {
		System.out.println("======organization created=======");
	}
	@Test(groups="regression")
	public void modifyOrgTest() {
		System.out.println("======organization modified=======");
	}

}
