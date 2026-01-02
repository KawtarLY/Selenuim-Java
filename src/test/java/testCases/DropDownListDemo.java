package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownListDemo {

	public static void main(String[] args) {
		//Open chrome browser
				WebDriver driver = new ChromeDriver(); 

				//Open URL App
				driver.get("https://qatraining.fr/pages/features/dropdown.html");

				//Maximize Browser
				driver.manage().window().maximize();
				
				WebElement list = driver.findElement(By.id("dropdown-menu"));
				Select dropDownList = new Select(list);
				
				//Select By Value
				//dropDownList.selectByValue("2");
				
				
				//Select By Index
				//dropDownList.selectByIndex(3);
				
				//Select By Visible Text
				dropDownList.selectByVisibleText("Option 1");
				
				driver.close();
	}

}
