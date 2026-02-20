package gettingstarted;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    public static void main(String[] args) {
       /* WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://google.com");
        driver.manage().window().minimize();
        driver.close();
        System.out.println(driver.getCurrentUrl());
        */
        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://google.com");
        driver.manage().window().fullscreen();
        String pagesource=driver.getPageSource();


    }
}
