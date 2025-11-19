package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
	        System.out.println( driver.getCurrentUrl());
	        System.out.println(driver.getTitle());
	        driver.findElement(By.id("opentab")).click();
	        System.out.println(driver.getWindowHandles());
	        driver.close();
	        
	}

}
