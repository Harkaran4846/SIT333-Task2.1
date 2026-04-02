package sit707_week2;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class SeleniumOperations {

    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000L);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void officeworks_registration_page(String url) {
        WebDriverManager.chromedriver().setup();

        System.out.println("Opening Chrome for Officeworks...");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get(url);
            sleep(5);

            // First name
            driver.findElement(By.id("firstname")).sendKeys("Harkaran");

            // Last name
            driver.findElement(By.id("lastname")).sendKeys("Singh");

            // Email
            driver.findElement(By.id("email")).sendKeys("harkaran.test333@gmail.com");

            // Weak password on purpose
            WebElement password = driver.findElement(By.id("password"));
            password.sendKeys("12345");

            // Force validation to appear by moving out of password field
            password.sendKeys(Keys.TAB);

            sleep(2);

            // Click Create account
            WebElement createAccountButton =
                    driver.findElement(By.xpath("//button[contains(.,'Create account')]"));
            createAccountButton.click();

            // Wait longer so validation message appears
            sleep(5);

            // Take screenshot after error is visible
            takeScreenshot(driver, "officeworks_registration.png");

        } catch (Exception e) {
            System.out.println("Officeworks page locators may have changed.");
            e.printStackTrace();
            takeScreenshot(driver, "officeworks_registration_error.png");
        } finally {
            sleep(2);
            driver.quit();
        }
    }

    public static void beilby_registration_page(String url) {
        WebDriverManager.chromedriver().setup();

        System.out.println("Opening Chrome for Beilby...");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get(url);
            sleep(5);

            driver.findElement(By.xpath("//label[contains(.,'First Name')]/following::input[1]"))
                    .sendKeys("Harkaran");

            driver.findElement(By.xpath("//label[contains(.,'Last Name')]/following::input[1]"))
                    .sendKeys("Singh");

            driver.findElement(By.xpath("//label[contains(.,'Email')]/following::input[1]"))
                    .sendKeys("harkaran.test333@gmail.com");

            driver.findElement(By.xpath("//label[contains(.,'Password')]/following::input[@type='password'][1]"))
                    .sendKeys("12345");

            driver.findElement(By.xpath("//label[contains(.,'Confirm Password')]/following::input[@type='password'][1]"))
                    .sendKeys("12345");

            sleep(2);

            driver.findElement(By.xpath("//button[contains(.,'Register')] | //input[@type='submit' and contains(@value,'Register')]"))
                    .click();

            sleep(5);

            takeScreenshot(driver, "beilby_registration.png");

        } catch (Exception e) {
            System.out.println("Beilby page locators may need adjustment.");
            e.printStackTrace();
            takeScreenshot(driver, "beilby_registration_error.png");
        } finally {
            sleep(2);
            driver.quit();
        }
    }

    public static void takeScreenshot(WebDriver driver, String fileName) {
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(fileName);
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}