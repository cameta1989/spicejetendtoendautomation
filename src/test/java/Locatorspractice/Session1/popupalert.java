package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class popupalert {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
	        System.out.println( driver.getCurrentUrl());
	        System.out.println(driver.getTitle());
	        driver.findElement(By.id("name")).sendKeys("chanchareek ameta");
	       driver.findElement(By.id("confirmbtn")).click();
	       // driver.findElement(By.id("alertbtn")).click();
	        System.out.println(driver.switchTo().alert().getText());
	      //  driver.switchTo().alert().accept();
	        driver.switchTo().alert().dismiss();
	      //  driver.close();
	        
	        
		// TODO Auto-generated method stub

	}

}
