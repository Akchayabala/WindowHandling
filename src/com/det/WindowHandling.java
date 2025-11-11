package com.det;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class WindowHandling {
	
	public static void main(String[] args) {
		System.setProperty("Webdriver.edge.driver", "C:\\Users\\cjnar\\eclipse-workspace\\WindowHandling\\target\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		
		WebElement search=driver.findElement(By.xpath("//input[@type=\"text\"]"));
		search.sendkeys("mobiles");
		search.sendkeys(keys.ENTER);
		driver.findElement(By.xpath()
				
	}

}
