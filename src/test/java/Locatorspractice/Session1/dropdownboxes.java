package Locatorspractice.Session1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownboxes {


		public static void main(String[] args) {
			WebDriver driver=new ChromeDriver();
			 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			 driver.manage().window().maximize();
			 WebElement staticdb=driver.findElement(By.id("dropdown-class-example"));
			 Select ss=new Select(staticdb);
			// ss.selectByVisibleText("Option2");
			 //ss.selectByIndex(2);
		// ss.selectByValue("option3");
			 //List<WebElement> total= ss.getOptions();
			// System.out.println(total.size());
			 ss.deselectAll();// this method clears all the selected values, this is only valid when a dropdown supports multiple selections.
			 
			 
			 
		// TODO Auto-generated method stub

	}

}
