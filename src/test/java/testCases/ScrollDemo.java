package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDemo {

	public static void main(String[] args) {
		//open chrome browser
				WebDriver driver = new ChromeDriver(); 

		//open url app
				driver.get("https://qatraining.fr/pages/features/scroll.html");

		//maximize browser
			driver.manage().window().maximize();

		
		// to perform scroll  on application to using JavaScriptExecutor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 900)","");
		
		//driver.quit();
	}

}
