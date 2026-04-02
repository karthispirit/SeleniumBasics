package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class S14_WebTable {
    public static void main(String[] args) {


        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        ChromeDriver driver = new ChromeDriver(options);

        driver.get("https://letcode.in/table");

        WebElement table = driver.findElement(By.xpath("//table[@id='simpletable']"));
        List<WebElement> headers = table.findElements(By.tagName("th"));
        for (WebElement header : headers){
            String s = header.getText();
            System.out.println(s);
        }

        List<WebElement> allrows = table.findElements(By.xpath("//table[@id='simpletable']/tbody[1]/tr"));
        System.out.println(allrows.size());
        for(WebElement row : allrows){
            List<WebElement> allcolumns = row.findElements(By.tagName("td"));
            String s1 = allcolumns.get(0).getText();
            System.out.println(s1);
        }
        for(WebElement row : allrows){
            List<WebElement> allcolumns = row.findElements(By.tagName("td"));
            String s2 = allcolumns.get(1).getText();
            System.out.println(s2);
            if (s2.equals("Raj")){
                allcolumns.get(3).findElement(By.tagName("input")).click();

            }

        }
       // driver.quit();
    }
}