package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;


public class S4_ImplicitWait {
    public ChromeOptions options = new ChromeOptions();

    public ChromeDriver driver = new ChromeDriver(options);


    S4_ImplicitWait(){
        System.out.println("constructor");
        options.addArguments("start-maximized");
        driver.get("https://letcode.in/test");
    }

    public static void main(String[] args) {
        System.out.println("main-start");
        S4_ImplicitWait implicitWait = new S4_ImplicitWait();
        implicitWait.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        implicitWait.driver.findElement(By.xpath("//a[contains(text(),'Page')]")).click();
        System.out.println(implicitWait.driver.getCurrentUrl());
        //implicitWait.driver.navigate().back();
        String text = implicitWait.driver.findElement(By.xpath("//h1[contains(text(),'Fake Store')]")).getText();
        System.out.println(text);
        System.out.println("main-end");


        //driver.quit();
    }
}
