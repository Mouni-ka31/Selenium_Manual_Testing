package Demo;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginTest {

	public static void main(String[] args) 
	{
		System.setProperty("webdriver.chrome.driver","chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		
		 //Wait explicitly for up to 10 seconds until the products page loads
		WebDriverWait wait =new WebDriverWait(driver,10);
		WebElement pageTitle=wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
		
		//Assert (check) that login was successful by verifying the page title text
		if(pageTitle.getText().equals("Products"))
		{
			System.out.println("Login success as product page loaded,Test Pass");
			
		}else {
			System.out.println("Login didn't work as expected,Test Fail");
		}
		
		//driver.close();

	}

}
