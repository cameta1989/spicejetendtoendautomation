package Locatorspractice.Session1;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class testng {
	@Test
	public void practice()
	{
		System.out.println("I am  main method");
	}
	@BeforeTest
	public void deletecookies()
	{
		System.out.println("Delete all cookies");// It will run first
	}
	@AfterTest
	public void lastrun()
	{
		System.out.println("It will run at last");
	}
	@BeforeMethod
	public void priorrun()
	{
		System.out.println("Run before all other methods");
	}
}

	