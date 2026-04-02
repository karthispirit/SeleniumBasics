package seTESTNG;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import utils.DataUtils;

public class S18_TestNG3_DataProvider {

    RemoteWebDriver driver ;


    @Test(dataProvider = "getData1", enabled = false, dataProviderClass = DataUtils.class, description = "data provider tests")
    public void browser(String email, String pass) throws InterruptedException  {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("start-maximized");
            // options.addArguments("headless=new");
             driver = new ChromeDriver(options);

        /*
        InternetExplorerDriver driver = new InternetExplorerDriver();
        EdgeDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        */

        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("pass")).sendKeys(pass);
        Thread.sleep(3000);

        driver.quit();
    }

    @Test(dataProvider = "login", enabled = false, dataProviderClass = DataUtils.class)
    public void browser1(String[] data) throws InterruptedException  {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        driver = new ChromeDriver(options);

        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(data[0]);
        driver.findElement(By.name("pass")).sendKeys(data[1]);
        Thread.sleep(3000);

        driver.quit();
    }
    @Test(dataProvider = "loginExcel", dataProviderClass = DataUtils.class)
    public void browserFromExcel(String[] data) throws InterruptedException  {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        driver = new ChromeDriver(options);

        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(data[0]);
        driver.findElement(By.name("pass")).sendKeys(data[1]);
        Thread.sleep(3000);

        driver.quit();
    }


}
