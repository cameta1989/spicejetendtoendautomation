package Locatorspractice.Session1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowtext {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("http://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.xpath("//a[contains(text(), 'Click Here')]")).click();

		String parent = driver.getWindowHandle();


		Set<String> s1 = driver.getWindowHandles();


		Iterator<String> I1 = s1.iterator();


		while (I1.hasNext())


		{


		String child_window = I1.next();


		if (!parent.equals(child_window))


		{


		driver.switchTo().window(child_window);


		System.out.println(driver.findElement(By.xpath("//h3[contains(text(), 'New Window')]")).getText());


		driver.close();


		}


		}


		driver.switchTo().window(parent);


		System.out.println(driver.findElement(By.xpath("//h3[contains(text(), 'Opening a new window')]")).getText());
	//WebElement Text= driver.findElement(By.xpath("//a[contains(text(), 'Click Here')]")).click();
		

	}

}
