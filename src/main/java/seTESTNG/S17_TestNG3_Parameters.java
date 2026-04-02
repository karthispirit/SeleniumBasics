package seTESTNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class S17_TestNG3_Parameters {

    WebDriver driver ;

    @Parameters({"email","password", "browser"})
    @Test()
    public void browser(String email, String pass, String browser) throws InterruptedException {



        if(browser.equals("chrome")){
            ChromeOptions options = new ChromeOptions();
            options.addArguments("start-maximized");
            // options.addArguments("headless=new");
             driver = new ChromeDriver(options);
        } else if (browser.equals("firefox")) {
             driver = new FirefoxDriver();
        }else {
            System.err.println("browser not or wrongly defined");

         }


        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");

        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("pass")).sendKeys(pass);
        Thread.sleep(3000);

        driver.quit();
    }


}
