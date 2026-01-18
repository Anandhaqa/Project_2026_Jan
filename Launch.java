package com.example;

import org.openqa.selenium.WebDriver;


public class Launch extends BaseFile{

    public static void main(String[] args) throws Exception{

        
       /*  WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.instagram.com/");
        driver.findElement(By.name("username")).sendKeys("Username");
        driver.findElement(By.name("password")).sendKeys("password");
        Thread.sleep(1000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Show']")));
        element.click();
        driver.close();*/
        WebDriverFile wf = new WebDriverFile();
        BaseFile bf = new BaseFile();
        WebDriver driver = bf.bLaunch();
        wf.maximize(driver);
        wf.implicitWait(driver);
        wf.url(driver);        
        bf.bClose();

    }
    
}
