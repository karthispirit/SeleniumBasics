package seTESTNG;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class S16_TestNG2_Groups {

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

    @Test(groups = {"sanity"})
    public void signUp() {

        System.out.println("s16 - sign Up");
    }

    @Test(groups ={"reg", "sanity"})
    public void signIn() {
        System.out.println("s16 - Sign IN");
    }

    @Test(groups = {"sanity","reg"})
    public void addToCart() {
        System.out.println("s16 - Add to Cart");
    }

    @Test(groups = "smoke")
    public void payment() {
        System.out.println("s16 - Payment done");

    }

    @Test(groups = "reg")
    public void signOut() {
        System.out.println("s16 - Sign Out");
    }

}
