package Demo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class invalidLogin {

	public static void main(String[] args) 
	{
		
		System.setProperty("webdriver.chrome.driver","chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		
		/*try {
		    Thread.sleep(3000); // wait 3 sec so the page settles
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
		System.out.println("Current URL: " + driver.getCurrentUrl());
		System.out.println("Contains 'locked out' text: " + driver.getPageSource().contains("locked out"));
		*/
		//Wait for the error message element to appear
		
		WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h3[data-test='error']")));
        
        
        //Print the actual error text (for debugging/confirmation)
        
        System.out.println("Actual error message: [" + errorMsg.getText() + "]");
        
        //Assert the error message is correct
        
        if (errorMsg.getText().contains("Sorry, this user has been locked out")) {
            System.out.println("Locked-out user correctly blocked, Test Pass");
        } else {
            System.out.println("Expected error message not shown,Test Fail");
        }
		
	}

}
