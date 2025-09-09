package Synchronization;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class E2E {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        String[] itemsNeeded = {"4"};
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.findElement(By.cssSelector("input[name='username'")).sendKeys("rahulshettyacademy");
        driver.findElement(By.id("password")).sendKeys("learning");
        driver.findElement(By.xpath("//input[@value='user']")).click();
        Assert.assertTrue(driver.findElement(By.xpath("//input[@value='user']")).isSelected());
        w.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
        driver.findElement(By.id("okayBtn")).click();
        WebElement dropdown1 = driver.findElement(By.cssSelector("select.form-control"));
        Select dropdown = new Select(dropdown1);
        dropdown.selectByIndex(2);
        driver.findElement(By.id("terms")).click();
        Assert.assertTrue(driver.findElement(By.id("terms")).isSelected());
        driver.findElement(By.id("signInBtn")).click();
        driver.navigate().to("Change");
        addItems(driver, itemsNeeded);

    }

    public static void addItems(WebDriver driver, String[] itemsNeeded) {
        int j = 0;
        List<WebElement> phones = driver.findElements(By.cssSelector("div.card-body"));
        for (int i = 0; i < phones.size(); i++) {
            String name = phones.get(i).getText();
            List itemsNeededList = Arrays.asList(itemsNeeded);

            //format name to get actual vegetable name
            //check whether name you extracted is present in array list or not
            //convert array into array list for easy search
            if (itemsNeededList.contains(name))
                /* if (name.contains("Cucumber"))*/ {
                j++;
                //click add to card
                driver.findElements(By.xpath("//div[@class='card-footer']/button")).get(i).click();
                if (j == itemsNeeded.length) {
                    break;
                }
                /* break;*/
            }
        }
    }
}