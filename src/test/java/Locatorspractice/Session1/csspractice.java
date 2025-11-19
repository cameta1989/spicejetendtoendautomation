package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class csspractice {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\chanc_\\OneDrive\\Desktop\\chrome-win32\\chrome-win32\\chromedriver.exe");
		WebDriver driver=new FirefoxDriver();
		 driver.get("https://www.facebook.com/");
	        System.out.println( driver.getCurrentUrl());
	        System.out.println(driver.getTitle());
	       // driver.findElement(By.cssSelector("button[name*='log']")).click();
	        //driver.findElement(By.cssSelector("button[name$=in]")).click();
	        //driver.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div/form/div[2]/button")).click();
	        driver.findElement(By.xpath("//div[@id='globalContainer']/div/div/div/div/div[2]/div/div/form/div[1]/div[1]/input")).sendKeys("abc@gmail.com");

	        driver.findElement((By.xpath("//div[@id='globalContainer']/div/div/div/div/div[2]/div/div/form/div/div[2]/div/input"))).sendKeys("12345");
	        
	        
	        driver.close();
	        

	}

}
