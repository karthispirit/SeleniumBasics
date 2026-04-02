package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;



public class S1_OpenBrowser {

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
        driver.get("https://letcode.in");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));


        String s1 = driver.findElement(By.xpath("//h1[contains(text(), 'LetCode with Koushik')]")).getText();
        //String s1 = driver.findElement(By.xpath("//a[contains(text(), 'NEW! Playwright Quiz')]")).getText();

        System.out.println(s1);
        Thread.sleep(2000);
        //driver.findElement(By.xpath("//a[contains(text(), 'Explore Workspace')]")).click();
       // driver.findElement(By.xpath("//a[contains(text(), 'Edit')]")).click();
        //a[contains(text(), 'Edit']
        //driver.quit();

        driver.get("https://letcode.in/test");
        driver.findElement(By.xpath("//a[contains(text(), 'Edit')]")).click();

        Thread.sleep(3000);

        driver.get("https://letcode.in/edit");


        driver.findElement(By.id("fullName")).sendKeys("Karthikeyan");
        driver.findElement(By.id("join")).sendKeys(" and fine");
        Thread.sleep(2000);
        String text = driver.findElement(By.id("getMe")).getAttribute("value");
        System.out.println(text);
        driver.findElement(By.id("clearMe")).clear();
        Boolean b = driver.findElement(By.xpath("//input[@id='noEdit']")).isEnabled();
        System.out.println(b);

        String ro = driver.findElement(By.xpath("//input[@id='dontwrite']")).getAttribute("readonly");
        System.out.println(ro);

        driver.quit();

    }
}
