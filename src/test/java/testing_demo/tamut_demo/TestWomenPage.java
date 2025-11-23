package testing_demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestWomenPage {
	@Test
	public void testAboutCS() {
		System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
		
		WebElement searchBox = driver.findElement(By.id("searchBox"));
		searchBox.sendKeys("Women"+Keys.ENTER);
		
		WebElement womenLink = driver.findElement(By.xpath("//a[contains(@href,'wam')]"));
		assertTrue(womenLink.isDisplayed());
		womenLink.click();
		
		WebElement joinWamLink = driver.findElement(By.xpath("//a[contains(text(),'Join WAM')]"));
		assertTrue(joinWamLink.isDisplayed());
		
		WebElement makeDonation = driver.findElement(By.xpath("//a[contains(@href,'PRODUCTID')]"));
		assertTrue(makeDonation.isDisplayed());
		
		String pageTitle = driver.getTitle();
		assertTrue(pageTitle.contains("Women for A&M-Texarkana"));

		
		driver.close();
	}
}
