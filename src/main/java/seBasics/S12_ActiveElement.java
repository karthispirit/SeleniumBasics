package seBasics;


import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class S12_ActiveElement {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        ChromeDriver driver = new ChromeDriver(options);
        //FirefoxDriver driver = new FirefoxDriver();
        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        WebElement activeEle = driver.switchTo().activeElement();
        activeEle.sendKeys("email", Keys.TAB,"password",Keys.ENTER);
    }
}
