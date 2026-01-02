package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TooltipDemo {

	public static void main(String[] args) {


		//Open chrome browser
		WebDriver driver = new ChromeDriver(); 

		//Open URL App
		driver.get("https://qatraining.fr/pages/features/tooltip.html");

		//Maximize Browser
		driver.manage().window().maximize();

		WebElement toolTip = driver.findElement(By.xpath("//div[@class='tooltip-classic']"));

		//DomAttribute pour JS (React js )
		String textToolTip = toolTip.getDomAttribute("data-tooltip");

		//DomAttribute pour Angular
		//String textToolTip = toolTip.getDomProperty("data-tooltip");

		System.out.println("the Tool Tip is :" +textToolTip);

		driver.quit();


	}

}
