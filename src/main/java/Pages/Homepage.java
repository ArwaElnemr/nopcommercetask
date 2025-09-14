//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Homepage {
    static WebDriver driver;
    private static By myAccountLink = By.className("ico-account");

    public Homepage() {
    }

    public static void setDriver(WebDriver driver) {Homepage.driver = driver;
    }

    public void openregesiter() {
        driver.findElement(By.xpath("//a[text()='Register']")).click();
    }

    public void openlogin() {
        driver.findElement(By.className("ico-login")).click();
    }

    public static boolean isMyAccountDisplayed() {
        return driver.findElement(myAccountLink).isDisplayed();
    }
}
