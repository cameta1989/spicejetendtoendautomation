package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class framespractice {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
		 driver.switchTo().frame("courses-iframe");
		 driver.findElement(By.linkText("Courses")).click();
		 driver.switchTo().defaultContent();
		 driver.findElement(By.id("alertbtn")).click();
		
	}

}
