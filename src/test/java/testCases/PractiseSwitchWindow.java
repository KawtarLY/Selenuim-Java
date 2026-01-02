package testCases;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	public class PractiseSwitchWindow {

			public static void main(String[] args) {
				
				//open chrome browser 
				WebDriver driver = new ChromeDriver();
			
		//open url app
	driver.get("https://qatraining.fr/pages/features/window-focus.html");

				//maximize browser
				driver.manage().window().maximize();
				
				//store and print the name of the first window
				String handle = driver.getWindowHandle();
				System.out.println("The first window name is: " +handle);
				
				WebElement btnNewWindow = driver.findElement(
		By.id
		("open-window-btn"));
				
		btnNewWindow.click
		();
				
				//store and print the name of all the windows 
				Set<String> handles = driver.getWindowHandles();
				System.out.println("The name of all windows are: " +handles);
				
				//pass window handle to other window
				for(String handle1 : handles) {
					driver.switchTo().window(handle1);
				}

				WebElement textField = driver.findElement(By.xpath("//input[@placeholder='Entrez votre texte ici']"));
				textField.sendKeys("TestWindow");
				
				driver.quit();

			}
 

	}


