package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class amazon {

	public static void main(String[] args) {
		//WebDriver driver=new ChromeDriver();

		WebDriver driver=new FirefoxDriver();
		 driver.get("https://www.amazon.in");
		 driver.manage().window().maximize();
         Actions a= new Actions(driver);
         WebElement searchbox=driver.findElement(By.id("twotabsearchtextbox"));
         //a.moveToElement(searchbox).click().keyDown(Keys.SHIFT).sendKeys("android mobile").doubleClick().build().perform();
         a.moveToElement(searchbox).click().keyDown(Keys.SHIFT).sendKeys("android mobile").doubleClick().clickAndHold().build().perform();
         //a.moveToElement(searchbox).click().keyDown(Keys.SHIFT).sendKeys("android mobile");
         
		// TODO Auto-generated method stub

	}


}
