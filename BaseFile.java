package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class BaseFile {

    public WebDriver driver = null;
    public PropertyFile pf = new PropertyFile();
    public WebDriverFile wf = new WebDriverFile();

    public WebDriver bLaunch() throws Exception{

       // String BROWSER = pf.toReadDatafrompropertyFile("browser");

       String BROWSER = "Edge";

        if(BROWSER.contains("chrome")){
            driver = new ChromeDriver();
        }else if (BROWSER.contains("Edge")) {
            driver = new EdgeDriver();   
        }else if(BROWSER.contains("firefox")){
            driver = new FirefoxDriver();
        }
        return driver;
    }

    public void bClose(){
        driver.close();
    }
    
}
