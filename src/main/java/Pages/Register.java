//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Register {
    static WebDriver driver;

    public static void setDriver(WebDriver driver) {
        Register.driver = driver;
    }

    public void enterregdata() {
        driver.findElement(By.xpath("//input[@id='gender-male']")).click();
        driver.findElement(By.cssSelector("#FirstName")).sendKeys(new CharSequence[]{"Adel"});
        driver.findElement(By.cssSelector("#LastName")).sendKeys(new CharSequence[]{"Mohamed"});
        driver.findElement(By.cssSelector("#Email")).sendKeys(new CharSequence[]{"adel123@gmail.com"});
        driver.findElement(By.cssSelector("#Company")).sendKeys(new CharSequence[]{"Tech"});
        driver.findElement(By.cssSelector("#Password")).sendKeys(new CharSequence[]{"123654"});
        driver.findElement(By.cssSelector("#ConfirmPassword")).sendKeys(new CharSequence[]{"123654"});
        driver.findElement(By.xpath("//div/button[@type='submit']")).click();
    }

    public String confirmreg() {
        return driver.findElement(By.cssSelector("div.result")).getText();
    }

    public void logout() {
        driver.findElement(By.className("ico-logout")).click();
    }
}
