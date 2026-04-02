package seTESTNG;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class S15_TestNG1 {

    @Test(enabled = false)
    public void browser() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        // options.addArguments("headless=new");
        ChromeDriver driver = new ChromeDriver(options);
        //FirefoxDriver driver = new FirefoxDriver();
        //InternetExplorerDriver driver = new InternetExplorerDriver();
        //EdgeDriver driver = new EdgeDriver();

        //driver.manage().window().maximize();
        driver.get("https://letcode.in/button");

        Thread.sleep(5000);

        driver.quit();
    }
    @Test( priority = 1, invocationCount = 3, invocationTimeOut = 4000, threadPoolSize = 3)
    public void signUp() throws InterruptedException {
        System.out.println("sign Up");
        Thread.sleep(1000);
    }

    @Test(dependsOnMethods = "signUp")
    public void signIn() {
        System.out.println("Sign IN");
    }

    @Test(dependsOnMethods = "signIn", priority = -1)
    public void addToCart() {
        System.out.println("Add to Cart");
        //throw new RuntimeException("Exception thrown");
    }

    @Test(dependsOnMethods = "addToCart")
    public void payment() {
        System.out.println("Payment done");

    }

    @Test(dependsOnMethods = "payment",alwaysRun = true)
    public void signOut() {
        System.out.println("Sign Out");
    }

}
