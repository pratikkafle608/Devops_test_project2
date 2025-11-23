package testing_demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestDepartmentCS {
	@Test
	public void testDepartmentCS() {
		System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
		
		WebElement academicsClick = driver.findElement(By.xpath("//a[contains(text(),'Academics')]"));
		academicsClick.click();
		
		WebElement undergradDisplay = driver.findElement(By.xpath("//a[@href='undergraduate.html']"));
		assertTrue(undergradDisplay.isDisplayed());
		
		WebElement gradDisplay = driver.findElement(By.xpath("//a[@href='graduate.html']"));
		assertTrue(gradDisplay.isDisplayed());
		
		WebElement doctorateDisplay = driver.findElement(By.xpath("//a[@href='doctorate.html']"));
		assertTrue(doctorateDisplay.isDisplayed());
		
		WebElement onlinePrograms = driver.findElement(By.xpath("//a[contains(text(),'Online Programs')]"));
		assertTrue(onlinePrograms.isDisplayed());
		
		WebElement computerScience = driver.findElement(By.xpath("//*[contains(text(),'Computer Science')]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", computerScience);
		
		WebElement learnMore = driver.findElement(By.xpath("//a[@href='computer-science/index.html']"));
		learnMore.click();
		
		WebElement visitUsLink = driver.findElement(By.xpath("//a[@class='long-button-alt' and contains(text(),'Visit Us')]"));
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
