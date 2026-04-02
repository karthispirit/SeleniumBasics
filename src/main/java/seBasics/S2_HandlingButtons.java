package seBasics;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class S2_HandlingButtons {

    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        ChromeDriver driver = new ChromeDriver(options);
        //FirefoxDriver driver = new FirefoxDriver();
        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://letcode.in/button");

        WebElement ele  =  driver.findElement(By.xpath("//button[@id='position']"));
        Point p = ele.getLocation();
        int x = p.getX();
        int y = p.getY();

        System.out.println("X axis : " + x + ", Y axis : " + y);

        WebElement color = driver.findElement(By.xpath("//button[contains(text(), 'color')]"));
        String Bcolor = color.getCssValue("background-color");
        System.out.println(Bcolor);


        WebElement ele1= driver.findElement(By.xpath("//button[@id='property']"));
        System.out.println("webelement : " + ele1);
        Rectangle r1= ele1.getRect();

        System.out.println("Rectangle :" + r1);
        Dimension d = r1.getDimension();
        System.out.println("Dimension :" + d);
        System.out.println(d.height);
        System.out.println(d.width);

        Boolean b = driver.findElement(By.id("isDisabled")).isEnabled();
        System.out.println(b);
    }
}
