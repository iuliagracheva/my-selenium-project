package Synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.temporal.TemporalUnit;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ExplicitWait {
    public static void main(String[] args) {
        //implicit wait:"wait for some number of seconds before you throw exception (globally defined), don't fail immediately, wait x seconds till element is displayed
        //explicit wait: you can target specific scenario and say wait in this case e.g. 15 sec, this is applicable for specific scenario
        WebDriver driver = new ChromeDriver();
        WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));
        String[] itemsNeeded = {"Cucumber", "Brocolli", "Beetroot", "Carrot"};
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        //xpath: //button[text()='ADD TO CART"]
        //css:h4.product-name
        addItems(driver, itemsNeeded);
        driver.findElement(By.cssSelector("img[alt='Cart']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));
        driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
        driver.findElement(By.cssSelector("button.promoBtn")).click();
        //explicit wait

        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));

        System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
    }

    public static void addItems(WebDriver driver, String[] itemsNeeded) {
        int j = 0;
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
        for (int i = 0; i < products.size(); i++) {
            String[] name = products.get(i).getText().split("-");
            String formattedName = name[0].trim();

            //format name to get actual vegetable name
            //check whether name you extracted is present in array list or not
            //convert array into array list for easy search
            List itemsNeededList = Arrays.asList(itemsNeeded);
            if (itemsNeededList.contains(formattedName))
                /* if (name.contains("Cucumber"))*/ {
                j++;
                //click add to card
                driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
                if (j == itemsNeeded.length) {
                    break;
                }
                /* break;*/
            }
        }

    }
}


