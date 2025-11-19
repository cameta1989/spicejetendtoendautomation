package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandling {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 driver.manage().window().maximize();
	        System.out.println( driver.getCurrentUrl());
	        System.out.println(driver.getTitle());
	      //  System.out.println(driver.getWindowHandle());
	        driver.findElement(By.linkText("Create a Page")).click();
	        System.out.println(driver.getWindowHandle());
	        Thread.sleep(5000);
	        driver.close();
	        
	        

	}

}
