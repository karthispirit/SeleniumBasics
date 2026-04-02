package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.sql.SQLOutput;

public class S11_Validation {
    public static void main(String[] args) {
        //System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
        //System.setProperty("webdriver.gecko.driver","./drivers/geckodriver.exe");



        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        ChromeDriver driver = new ChromeDriver(options);
        //FirefoxDriver driver = new FirefoxDriver();
        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        driver.get("https://letcode.in/radio");
        WebElement ele = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));
        ele.click();
        System.out.println(ele.isSelected());

        WebElement ele1 = driver.findElement(By.xpath("(//label[@class='checkbox'])[1]"));
        ele1.click();
        System.out.println(ele1.isSelected());
        System.out.println(ele.isSelected());

        driver.navigate().to("https://letcode.in/button");
        WebElement ele2 = driver.findElement(By.xpath("(//button[@id='isDisabled'])[1]"));
        System.out.println(ele2.isEnabled());
        System.out.println(ele2.getText());

        WebElement ele3 = driver.findElement(By.xpath("(//button[@id='isDisabled'])[2]"));
        System.out.println(ele3.isEnabled());

        System.out.println(ele3.isDisplayed());
        driver.quit();

    }
}
