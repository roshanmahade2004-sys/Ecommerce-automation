package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {

    WebDriver driver;

    public MainPage(WebDriver driver){
        this.driver = driver;
    }

    By sampleElement = By.tagName("body");

    public boolean isPageLoaded(){
        return driver.findElement(sampleElement).isDisplayed();
    }
}
