package TestNgPracticeTest;

import org. testng. annotations.Test;
public class TestNg {
	
	
	@Test(priority = -1)
	public void testng() {
	System.out.println("priority 1");
	}
	@Test(priority =3)
	public void testng2() {
	System.out.println("priority 3");
	
	}
	
	@Test(priority = 3)
	public void testng1() {
	System.out.println("priority 2");
		
		
	}	

}





























