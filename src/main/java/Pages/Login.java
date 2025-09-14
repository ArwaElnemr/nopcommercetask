//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
    static WebDriver driver;

    public Login() {
    }

    public static void setDriver(WebDriver driver) {
        Login.driver = driver;
    }

    public void logindata() {
        driver.findElement(By.cssSelector(".email")).sendKeys(new CharSequence[]{"adel123@gmail.com"});
        driver.findElement(By.cssSelector("input.password")).sendKeys(new CharSequence[]{"1235555654"});
        driver.findElement(By.className("login-button")).click();
    }
}
