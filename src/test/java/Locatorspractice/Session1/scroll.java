package Locatorspractice.Session1;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
	   JavascriptExecutor js=	(JavascriptExecutor)driver;
	   js.executeScript("window.scrollBy(0,2000)");
		
		
		// TODO Auto-generated method stub

	}

}
