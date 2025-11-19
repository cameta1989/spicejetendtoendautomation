package Locatorspractice.Session1;

import org.testng.annotations.Test;

public class testng3 {
	@Test
	public void method1()
	{
		System.out.println("Run the method1");
	}
	@Test(groups= {"smoke"})
	public void method9()
	{
		System.out.println("Run the method9");
	}
   
}
