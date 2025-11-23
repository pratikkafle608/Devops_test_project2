package testing_demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TestAluminiPage {
	@Test
	public void testAboutCS() {
		System.setProperty("webdriver.chrome.driver","drivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
		
		WebElement aluminiLink = driver.findElement(By.xpath("//a[contains(text(),'Alumni & Friends')]"));
		aluminiLink.click();
		
		WebElement alumniBrickLink = driver.findElement(By.xpath("//a[contains(text(),'Order Alumni Brick')]"));
		assertTrue(alumniBrickLink.isDisplayed());
		
		WebElement joinAlumniLink = driver.findElement(By.xpath("//a[contains(text(),'Join the Alumni Association')]"));
		assertTrue(joinAlumniLink.isDisplayed());
		
		WebElement updateAlumniLink = driver.findElement(By.xpath("//a[contains(text(),'Update Alumni Information')]"));
		assertTrue(updateAlumniLink.isDisplayed());
		
		WebElement wamLink = driver.findElement(By.xpath("//a[contains(text(),'Women for A&M-Texarkana')]"));
		assertTrue(wamLink.isDisplayed());
		
		wamLink.click();
		
		WebElement joinWamLink = driver.findElement(By.xpath("//a[contains(text(),'Join WAM')]"));
		assertTrue(joinWamLink.isDisplayed());
		
		WebElement makeDonation = driver.findElement(By.xpath("//a[contains(@href,'PRODUCTID')]"));
		assertTrue(makeDonation.isDisplayed());
		
		String pageTitle = driver.getTitle();
		assertTrue(pageTitle.contains("Women for A&M-Texarkana"));
		
		driver.close();
	}
}