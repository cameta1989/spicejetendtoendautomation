package Locatorspractice.Session1;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class rahulshetty {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
	//	WebDriver driver=new FirefoxDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		   WebElement loginDataElement = driver.findElement(By.cssSelector("p.text-center.text-white"));

	        // Extract the text from the WebElement
	        String loginData = loginDataElement.getText();
	        System.out.println("loginData: " + loginData);

	       String username= "rahulshettyacademy";
	        String password="learning";
	       System.out.println("username is:"+ username);
	      System.out.println("password is :"+password);
	        driver.findElement(By.id("username")).sendKeys(username);
	        driver.findElement(By.name("password")).sendKeys(password);
	       // driver.findElement(By.cssSelector("input[value='user']")).click();
	        driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();
	       Thread.sleep(1000);
	        driver.findElement(By.id("okayBtn")).click();
	     //   driver.findElement(By.className("form-control"));
	    	Select dropdown = new Select(driver.findElement(By.cssSelector("select.form-control")));

	    	dropdown.selectByIndex(2);
	    	
	    	driver.findElement(By.id("terms")).click();
	    	driver.findElement(By.id("signInBtn")).click();
	    	WebDriverWait w= new WebDriverWait(driver, Duration.ofSeconds(5));
	    	w.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));
	    	JavascriptExecutor js=	(JavascriptExecutor)driver;
	 	   js.executeScript("window.scrollBy(0,2000)");
	 		
	    	List <WebElement> mobiles = driver.findElements(By.cssSelector(".card-footer .btn-info"));

	    	for(int i =0;i<mobiles.size();i++)

	    	{

	    	mobiles.get(i).click();

	    	}

	    	driver.findElement(By.partialLinkText("Checkout")).click();
	   // 	driver.findElement(By.linkText("Continue Shopping")).click();
	  //  driver.findElement(By.;("Checkout")).click();
	    	}
	}




	    	

	    	//driver.findElement(By.partialLinkText("Checkout")).click();
	    	
		

        
		 

		


