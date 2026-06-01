package Restaurant_Search;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Basic_AssertionTest extends Launch_Quit {
	
	
	
	@Test
	public void verifyPageelement()
	{
		driver.get("www.google.com");
		
		Assert.assertEquals(driver.getTitle(), "Google");
		Assert.assertTrue(driver.findElement(By.id("APjFqb")).isDisplayed());
		Assert.assertTrue(driver.findElement(By.xpath("//a[text()='Gmail']")).isDisplayed());
		
	}

	public static void main(String[] args) {
		
		
		
		
	}

}
