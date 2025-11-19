package Locatorspractice.Session1;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class testng2 {
	@Test
	public void method2()
	{
		System.out.println("Method from second class");
	}
	@BeforeSuite
    public void test()
    {
    	System.out.println("Set Global Environment Variable");
    }
	@AfterSuite
	public void test2()
	{
		System.out.println("Generate Report");
	}
}