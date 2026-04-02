package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class S8_FramesHandle {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");

        ChromeDriver driver = new ChromeDriver(options);

        driver.get("https://letcode.in/frame");

        WebElement frame = driver.findElement(By.xpath("//iframe[@id='firstFr']"));
        driver.switchTo().frame(frame);
        driver.findElement(By.xpath("//input[@name='fname']")).sendKeys("karthi");
        driver.findElement(By.xpath("//input[@name='lname']")).sendKeys("s");
        driver.switchTo().frame(0);

        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("karthi@gmail.com");
        driver.switchTo().parentFrame();
        driver.findElement(By.xpath("//input[@name='lname']")).clear();
        driver.findElement(By.xpath("//input[@name='lname']")).sendKeys("subramanian");

        driver.switchTo().frame(0);

        driver.switchTo().defaultContent();
        String text = driver.findElement(By.xpath("//button[contains(text(),'Watch tutorial')]")).getText();
        System.out.println(text);


    }
}
