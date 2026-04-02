package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class S5_CaptureScreenshot {

    public static void main(String[] args) throws IOException {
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


        File src = driver.getScreenshotAs(OutputType.FILE);
        File des = new File("./screenshot/img.png");
        FileHandler.copy(src,des);


       WebElement wb = driver.findElement(By.xpath("/html/body/app-root/app-buttons/section/div/div/div[2]/app-learning-point/div"));
       File src1=wb.getScreenshotAs(OutputType.FILE);
       File des1=new File("./screenshot/img1.png");
       FileHandler.copy(src1,des1);

       driver.quit();
    }
}
