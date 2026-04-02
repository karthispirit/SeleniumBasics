package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class S10_GettextGetAttribute {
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
        driver.get("https://letcode.in/edit");

        WebElement ele = driver.findElement(By.xpath("//div[@class='card-content']"));
        System.out.println(ele.getText());
        System.out.println("---------");

        WebElement ele1 = driver.findElement(By.xpath("(//input[@class='input'])[2]"));
        System.out.println(ele1.getAttribute("placeholder"));

    }
}
