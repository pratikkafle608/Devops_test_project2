package testing_demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestAbout {
	@Test
	public void testAboutCS() {
		System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
		
		WebElement aboutHyperLink = driver.findElement(By.xpath("//a[contains(text(),'About')]"));
		Actions actions = new Actions(driver);
		actions.moveToElement(aboutHyperLink).perform();
		
		WebElement visitUsLink = driver.findElement(By.xpath("//a[contains(text(),'Visit Us')]"));
		visitUsLink.click();
		
		WebElement upcomingEventsLink = driver.findElement(By.xpath("//div[contains(@class,'image-teaser-button')]//a[contains(@href,'visit.tamut.edu')]//span[contains(text(),'Upcoming Events')]"));
		assertTrue(upcomingEventsLink.isDisplayed());
		
		WebElement scheduleTourLink = driver.findElement(By.xpath("//div[contains(@class,'image-teaser-button')]//a[contains(@href,'event')]//span[contains(text(),'Schedule a Campus Tour')]"));
		assertTrue(scheduleTourLink.isDisplayed());
		
		WebElement virtualTourLink = driver.findElement(By.xpath("//div[contains(@class,'image-teaser-button')]//a[contains(@href,'virtual-tour')]"));
		assertTrue(virtualTourLink.isDisplayed());
		
		String pageTitle = driver.getTitle();
		assertTrue(pageTitle.contains("Visit Us"));
		
		driver.quit();
	}
}
