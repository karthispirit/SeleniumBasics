package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class S3_DriverNavigation {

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
        driver.get("https://letcode.in/button");

        String url = driver.getCurrentUrl();

        System.out.println("Button page url " + url);

        driver.findElement(By.xpath("//button[@id='home']")).click();

        String url1 = driver.getCurrentUrl();

        System.out.println("Button Home page url " + url1);

        Thread.sleep(3000);
        driver.navigate().back();
        String url2 = driver.getCurrentUrl();

        System.out.println("Button page url " + url2);

        Thread.sleep(3000);

        driver.navigate().forward();
        String url3 = driver.getCurrentUrl();

        System.out.println("Button Home page url " + url3);

        driver.navigate().to("https://letcode.in/");

        Thread.sleep(3000);
        driver.navigate().refresh();

        driver.quit();

}
}


