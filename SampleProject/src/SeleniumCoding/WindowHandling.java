package SeleniumCoding;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) {
		//System.setProperty("webdriver.chrome.driver", "");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		
		WebElement element=driver.findElement(By.xpath("//button[text()='New Window']"));
		element.click();
		
		String ParentWindow = driver.getWindowHandle();
		Set<String> allWindows = driver.getWindowHandles();
		
		for(String ref:allWindows)
		{
			if(!ref.equals(ParentWindow))
			{
				driver.switchTo().window(ref);
			}
			System.out.println(driver.getTitle());
		}

	}

}
