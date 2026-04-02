package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;


public class S9_DropDown {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        ChromeDriver driver = new ChromeDriver(options);
        //FirefoxDriver driver = new FirefoxDriver();
        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://letcode.in/dropdowns");

        WebElement element = driver.findElement(By.xpath("//select[@id='fruits']"));

        Select s = new Select(element);
        //s.selectByVisibleText("Mango");
        //s.selectByIndex(2);
        s.selectByValue("3");


        String str = driver.findElement(By.xpath("//p[@class='subtitle']")).getText();

        System.out.println(str);

        WebElement ele1= driver.findElement(By.xpath("//select[@id='country']"));
        Select s1= new Select(ele1);
        s1.selectByValue("India");
        WebElement ele2 = s1.getFirstSelectedOption();
        System.out.println(ele2.getText());
        System.out.println(s1.getAllSelectedOptions().get(0).getText());

        WebElement ele3 = driver.findElement(By.id("superheros"));
        Select s2 = new Select(ele3);
        System.out.println(s2.isMultiple());

        s2.selectByValue("bw");
        s2.selectByIndex(2);

        String str1 = driver.findElement(By.xpath("(//p[@class='subtitle'])[2]")).getText();
        System.out.println(str1);

        List<WebElement> l = s2.getAllSelectedOptions();
        System.out.println(l.get(0).getText()+ " " + l.get(1).getText());

        List<WebElement> allCountry = s1.getOptions();
        allCountry.forEach(i -> System.out.println(i.getText()));

        s2.deSelectByContainsVisibleText("The Avengers");
    }
}
