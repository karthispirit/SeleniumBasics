

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;


public class S6_AlertCode {
    public static void main(String[] args) throws InterruptedException {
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
        driver.get("https://letcode.in/alert");


        driver.findElement(By.xpath("//button[@id='accept']")).click();

        Alert a = driver.switchTo().alert();

        String msg = a.getText();
        System.out.println(msg);
        a.accept();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id='confirm']")).click();
        a = driver.switchTo().alert();
        msg=a.getText();
        System.out.println(msg);
        a.dismiss();

        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@id='prompt']")).click();
        a = driver.switchTo().alert();
        a.sendKeys("karthi");
        a.getText();
        a.accept();

        Thread.sleep(1000);
        String text =  driver.findElement(By.xpath("//p[@id='myName']")).getText();
        System.out.println(text);


        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[@id='modern']")).click();
        a = driver.switchTo().alert();
        a.getText();





    }
}
