package Restaurant_Search;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RestaurentTestSearch extends Launch_Quit{

	@Test
    public void verifyRestaurantSearchResults() throws InterruptedException {

        driver.get("https://www.tripadvisor.com");

        Thread.sleep(3000);

        driver.findElement(By.xpath("//input[@name='q']"))
                .sendKeys("Restaurants");

        driver.findElement(
                By.xpath("//span[text()='Search']"))
                .sendKeys(Keys.ENTER);

        Thread.sleep(5000);

        List results = driver.findElements(By.xpath("//a[contains(@href,'Restaurant')]"));

        Assert.assertTrue(
                results.size() > 0,
                "No restaurant results found."
        );
    }

}
