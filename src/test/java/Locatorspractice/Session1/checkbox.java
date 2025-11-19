package Locatorspractice.Session1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class checkbox {

	public static void main(String[] args) throws InterruptedException {
			WebDriver driver=new ChromeDriver();
			 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			 driver.manage().window().maximize();
			 driver.findElement(By.id("checkBoxOption1")).click();
		//	 System.out.println( driver.findElement(By.id("checkBoxOption1")).getText());
			
			 String cbname = driver.findElement(By.cssSelector("label[for='bmw']")).getText();
			 System.out.println("Checkbox  Text is: " + cbname); 
			 WebElement staticdb = driver.findElement(By.id("dropdown-class-example"));
			 SoftAssert a= new SoftAssert();
		      //  Select dropdown = new Select(staticdb);
			 Select ss=new Select(staticdb);
			 ss.selectByVisibleText(cbname);
		       // dropdown.selectByVisibleText(cbname);
		        driver.findElement(By.id("name")).sendKeys(cbname);
		        driver.findElement(By.id("alertbtn")).click();
		        Thread.sleep(1000);
		    	Alert popup = driver.switchTo().alert();

		    	String popupText = popup.getText();

		    	System.out.println("the text on the alert is: "+cbname);
              

   // if (popupText.contains(cbname))	
   // {		
        System.out.println("Alert message successfully verified with text option 1");	
    //}	
    //else	
  //  {		
        System.out.println("Alert message verification is failed");	
   // }		
    driver.switchTo().alert().accept();	
    driver.close();
 
    }
}


		    	


		
	


