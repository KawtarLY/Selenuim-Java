package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {

	public static void main(String[] args) {
		
	//Open chrome browser
				WebDriver driver = new ChromeDriver(); 

			//Open URL App
						driver.get("https://qatraining.fr/pages/features/login.html");

				//Maximize Browser
						driver.manage().window().maximize();
						
						//Retrieve element
						WebElement username = driver.findElement(By.id("username"));
						WebElement password = driver.findElement(By.id("password"));
						WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
						
						//Actions
						username.clear();
						username.sendKeys("Rahma@test.com");
						
						password.clear();
						password.sendKeys("Rahma123");
						
						
						
				        btnLogin.click();
						
						//Accept alert
						driver.switchTo().alert().accept();
						
						driver.quit();
	}

}
