package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parenttochild {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
		 driver.findElement(By.xpath("//header/div/button[1]")).click();
		System.out.println( driver.findElement(By.xpath("//header/div/button[1]")).getText());
		driver.close();
		// TODO Auto-generated method stub

	}

}
