package Locatorspractice.Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class draganddrop {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		 driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		 driver.manage().window().maximize();
		 driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame lazyloaded']")));
		 driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']")).click();
		Actions a=new Actions(driver);
		WebElement source= driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
		WebElement target= driver.findElement(By.xpath("//div[@id='trash']"));
		a.dragAndDrop(source, target).build().perform();
		driver.switchTo().defaultContent();
		Thread.sleep(500);
		
		//driver.findElement(By.id("menu-item-6898")).click();
		 WebElement cheatSheets = driver.findElement(By.linkText("CheatSheets"));

		 ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cheatSheets);
		
		
		

	}

}
