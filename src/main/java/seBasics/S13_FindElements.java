package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.List;

public class S13_FindElements {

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

        //driver.manage().window().maximize();
        driver.get("https://letcode.in/button");
        //driver.findElement(By.name("q")).sendKeys("Selenium");
        //System.out.println(driver.getCurrentUrl());
       // driver.findElement(By.className("recaptcha-checkbox-border")).click();
       // driver.findElement(By.xpath("(//input[@name='btnK'])[2]")).submit();
        //List<WebElement> list = driver.findElements(By.xpath("//*[*='Selenium' or contains(text(),'selenium')]"));

        List<WebElement> list1 = driver.findElements(By.xpath("//div[@class='content']//ol//li"));
        //list1.forEach(list -> System.out.println(list.getText()));

        for(WebElement list : list1){
            System.out.println(list);
            System.out.println(list.getText());
        }


    }
}
