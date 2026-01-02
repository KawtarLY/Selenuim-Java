package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExercice {

	public static void main(String[] args) {
		//Open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//Open URL App
		driver.get("https://www.rediff.com/");

		//Maximize Browser
		driver.manage().window().maximize();
		
		//Switching to the frame
		driver.switchTo().frame("moneyiframe");
		
		WebElement nse = driver.findElement(By.id("nseindex"));
		
		String valueNse = nse.getText();
		System.out.println("The Nse Value is : " +valueNse );

	}

}
