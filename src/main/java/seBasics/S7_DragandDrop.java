package seBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class S7_DragandDrop {

    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        ChromeDriver driver = new ChromeDriver(options);

        driver.get("https://jqueryui.com/droppable/");

        driver.switchTo().frame(0);

        WebElement source =driver.findElement(By.id("draggable"));
        System.out.println(source.getText());

        WebElement target = driver.findElement(By.id("droppable"));

        System.out.println(target.getText());

        Actions action = new Actions(driver);
        action.dragAndDrop(source,target).perform();


        driver.navigate().to("https://jqueryui.com/draggable/");
        Thread.sleep(1000);
        driver.switchTo().frame(0);
        WebElement source1 =driver.findElement(By.id("draggable"));
        int x = source1.getLocation().getX();
        int y = source1.getLocation().getY();
        System.out.println(source1.getText());
        action.dragAndDropBy(source1,20,20).perform();


    }
}
