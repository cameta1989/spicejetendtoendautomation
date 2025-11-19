package Locatorspractice.Session1;

import org.testng.annotations.Test;

public class testng4 {
	

	@Test(timeOut=4000)
	// it will wait 40 seconds before throwing an error
	public void amethod()
	{
		System.out.println("Run the a method");
	}
	@Test(enabled=false)
	
	public void bethod2()
	{
		System.out.println("Run the bmethod");
	}
   
}
