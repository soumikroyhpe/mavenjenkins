package mavenforjenkins;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UITest {
	
	
	@Parameters("Browser")
	@Test
	public void startBrowser(String browserName) {
		
		System.out.println("Parameter value is : "+browserName);
		
		WebDriver driver = null;
		
		if(browserName.contains("Chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
			
		} else if(browserName.contains("Edge")) {
			//WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		}
			
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Assert.assertTrue(driver.getTitle().contains("Orange"),"Title does not match");
		driver.quit();
		
	}

}
