import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentTask {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/angularpractice/");
        driver.findElement(By.cssSelector("input[name='name']")).sendKeys("Iuliia Gracheva");
        driver.findElement(By.xpath("//input[@name ='email']")).sendKeys("ugraceva17112017@gmail.com");
        driver.findElement(By.id("exampleInputPassword1")).sendKeys("Start1234!");
        driver.findElement(By.id("exampleCheck1")).click();
        WebElement male = driver.findElement(By.id("exampleFormControlSelect1"));
        Select dropdown = new Select(male);
        dropdown.selectByIndex(1);
        driver.findElement(By.xpath("//input[@value='option1']")).click();
        driver.findElement(By.name("bday")).sendKeys("29/04/1989");
        driver.findElement(By.cssSelector(".btn.btn-success")).click();
        System.out.println(driver.findElement(By.cssSelector("div[class ='alert alert-success alert-dismissible']")).getText());

    }

}
