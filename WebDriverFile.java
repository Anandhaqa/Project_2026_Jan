package com.example;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverFile {
    
    public PropertyFile pf = new PropertyFile();
    public void maximize(WebDriver driver){
        driver.manage().window().maximize();
    }

    public void implicitWait(WebDriver driver){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    } 

    public void url(WebDriver driver) throws Exception{
        String URL = pf.toReadDatafrompropertyFile("url2");
        driver.get(URL);
    }

    public void waitforVisibility(WebDriver driver, WebElement ele){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(ele));
    }

    public void selectbyIndex(WebElement ele, int index){
        Select sel = new Select(ele);
        sel.selectByIndex(index);
    }
}
