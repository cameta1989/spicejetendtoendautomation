package Locatorspractice.Session1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class newlearn {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\chanc_\\OneDrive\\Desktop\\chrome-win32\\chrome-win32\\chromedriver.exe");
		WebDriver driver=new FirefoxDriver();

        driver.get("https://www.facebook.com/");
        System.out.println( driver.getCurrentUrl());
        System.out.println(driver.getTitle());
      // driver.findElement(By.id("email")).sendKeys("chanchreekameta@ymail.com");
      //  driver.findElement(By.xpath("//input[@name='email']")).sendKeys("chanchreekameta@ymail.com");
        driver.findElement(By.cssSelector("input[name='email']")).sendKeys("chanchreekameta@ymail.com");
     //  driver.findElement(By.name("pass")).sendKeys("Chanchreek@89");
       //  driver.findElement(By.xpath("//input[@type='password']")).sendKeys("chanchreek");
        // driver.findElement(By.cssSelector("input#pass")).sendKeys("Chanchreek@89");
    //   driver.findElement(By.name("login")).click();
        // driver.findElement(By.cssSelector("button[type='submit']")).click();
      // driver.findElement(By.xpath("//button[@name='login']")).click();
     //  driver.findElement(By.linkText("Create a Page")).click();
       //driver.findElement(By.partialLinkText("Sign Up ")).click();
       driver.findElement(By.xpath("//a[contains(text(),'Sign Up')]")).click();
       
       driver.close();
        // it closes the current window.
      
       
        
        
        
       
        
	}

}
