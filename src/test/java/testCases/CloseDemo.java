package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseDemo {

	public static void main(String[] args) {
		//Open chrome browser
				WebDriver driver = new ChromeDriver(); 

				//Open URL App
			    driver.get("https://qatraining.fr/index.html");

				//Maximize Browser
				driver.manage().window().maximize();

				WebElement iconRessource = driver.findElement(By.xpath("//a[@aria-label='Redirection vers GitHub']//div[@class='icon-container']"));
				iconRessource.click();
				
				//close browser
				driver.close();

	}

}
