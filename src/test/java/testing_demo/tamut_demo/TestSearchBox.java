package testing_demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestSearchBox {
	@Test
	public void testAboutCS() {
		System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
		
		
		WebElement searchBox = driver.findElement(By.id("searchBox"));
		searchBox.sendKeys("Computer Science"+Keys.ENTER);
		
		WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href,'computer-science')]"));
		assertTrue(csHyperLink.isDisplayed());
		
		WebElement clickFirstLink = driver.findElement(By.xpath("//a[contains(@class,'gs-title')]"));
		clickFirstLink.click();
		
		
		//verifying the display web elements like accredation, faculty, apply here and visit us links 
		WebElement accredationLink = driver.findElement(By.xpath("//a[@href='accreditation.html']"));
		assertTrue(accredationLink.isDisplayed());
		
		WebElement facultyLink = driver.findElement(By.xpath("//a[@href='faculty.html']"));
		assertTrue(facultyLink.isDisplayed());
		
		WebElement applyHereLink = driver.findElement(By.xpath("//a[contains(text(),'Apply Here')]"));
		assertTrue(applyHereLink.isDisplayed());
		
		WebElement visitUsLink = driver.findElement(By.xpath("//a[@class='long-button-alt' and contains(text(),'Visit Us')]"));
		assertTrue(visitUsLink.isDisplayed());		
		
		
		//WebElement visitUsLink = driver.findElement(By.xpath("//a[contains(text(),'Visit Us')]"));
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
