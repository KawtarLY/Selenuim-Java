package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo1 {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//open url app
		driver.get("https://qatraining.fr/pages/features/file-upload.html");

		//maximize browser
		driver.manage().window().maximize();
		
     WebElement uploadFile = driver.findElement(By.id("file-upload")); 
     
     uploadFile.sendKeys("C:\\Users\\KawtarLYAFI\\OneDrive - SOFTFLUENT O365\\Bureau\\formation\\Data\\photo.jpeg");
     
     // driver.quit();
      
     
	}

}
