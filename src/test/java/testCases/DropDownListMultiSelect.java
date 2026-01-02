package testCases;

import java.util.Arrays;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownListMultiSelect {

	public static void main(String[] args) {
		//Open chrome browser
				WebDriver driver = new ChromeDriver(); 

				//Open URL App
				driver.get("https://qatraining.fr/pages/features/dropdown.html");

				//Maximize Browser
				driver.manage().window().maximize();
							
				//Create a list contains values
				List<String> optionsToSelect = Arrays.asList("Option 1", "Option 2", "Option 3", "Option 4", "Option 5");

				//loop into the options and select some multiple choices 
					for (String option : optionsToSelect) {
							
					    driver.findElement(By.xpath("//label[normalize-space(text())='" + option + "']")).click();
					
					}

	}

}
