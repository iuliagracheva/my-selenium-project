import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class Locators1 {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello world!");
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("http://www.rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.id("inputUsername")).sendKeys("rahul");
        driver.findElement(By.name("inputPassword")).sendKeys("hello123");
        driver.findElement(By.className("signInBtn")).click();
        System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@placeholder ='Name']")).sendKeys("John");
        driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("john@rsa.com");
        driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
        driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("john@gmail.com");
        driver.findElement(By.xpath("//form/input[3]")).sendKeys("9864353253");
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
        System.out.println(driver.findElement(By.cssSelector("form p")).getText()); //CSS with tagname

        driver.findElement(By.xpath("//div[@class ='forgot-pwd-btn-conainer']/button[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
        driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy"); //dynamic attribute
        driver.findElement(By.id("chkboxOne")).click();
        driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click(); //Xpath dynamic attribute


//
//        CSS Selector
//        Class name -- > tagname.classname-- > Button.signInBtn
//        id-- > tagname#id-- > input#inputUsername
//        generic CSS selector:
//        Tagname[attribute = 'value']
//                <input type = "text" placeholder = "Username" value = " ">
//            CSS selector: Input[placeholder ='Username']
        //Check CSS selector in console - $('div.css-t8lj6l') or we can check with plugin for Chrome - SelectorsHub


        // *Link name
        //driver.findElement(By.linkText("Can't log in?")).click();

        //Xpath
        // //Tagname[@attribute = 'value']
        //input[@placeholder ='Name']
        //  driver.findElement(By.xpath("//input[@placeholder ='Name']")).sendKeys("John");
        //driver.findElement(By.xpath("//a[@href ='/forgotuserpassword.action']")).click();
        //Check CSS selector in console - $x('a[@href ="/forgotuserpassword.action"]') or we can check with plugin for Chrome - SelectorsHub
        //driver.findElement(By.xpath("//input[@type ='text'][2]")).click();
        //driver.findElement(By.xpath("//form/input[3]")).sendKeys("98562352563");
        //driver.findElement(By.cssSelector("submit-button"));
        //driver.findElement(By.xpath("//div[@id='contactForm']"));
        //div[@id='contactForm']/input[3]
    }
}