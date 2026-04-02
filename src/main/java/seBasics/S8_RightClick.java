package seBasics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class S8_RightClick {

    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        ChromeDriver driver = new ChromeDriver(options);

        driver.get("https://practice.expandtesting.com/context-menu");

        Thread.sleep(2000);
        WebElement source = driver.findElement(By.xpath("//div[@oncontextmenu='displayMessage()']"));
        Actions builder = new Actions(driver);
        builder.contextClick(source).perform();

        Alert a = driver.switchTo().alert();
        System.out.println(a.getText());
        a.accept();

    }
}
