package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PlaceHoldesDemo {

	public static void main(String[] args) {
		//Open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//Open URL App
		driver.get("https://qatraining.fr/pages/features/placeholder.html");

		//Maximize Browser
		driver.manage().window().maximize();

	  WebElement placeHolder = driver.findElement(By.id("modern-input"));

		String textPlaceHolder = placeHolder.getDomAttribute("placeholder");
		System.out.println("The Place Holder is : "+textPlaceHolder);

			driver.quit(); 
	}

}
