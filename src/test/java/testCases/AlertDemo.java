package testCases;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) throws InterruptedException {
		
		//Open chrome browser
			WebDriver driver = new ChromeDriver(); 

	 //Open URL App
			driver.get("https://qatraining.fr/pages/features/alert-button.html");

	 //Maximize Browser
			driver.manage().window().maximize();
			WebElement btnAlert = driver.findElement(By.id("alert-btn"));
			btnAlert.click();
				
	//Accept Alert
				Alert alert = driver.switchTo().alert();
				
				String alertText = alert.getText();
				System.out.println(alertText);
				
				alert.accept();
				
				Thread.sleep(9000);
				
				driver.quit();
				
				
				
				
				driver.close();

	}

}
