//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package Baiscdata;

import Pages.Homepage;
import Pages.Login;
import Pages.Register;
import Util.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class Baiscs {
    protected static WebDriver driver;

    public Baiscs() {
    }

    @BeforeMethod
    public void open() throws IOException {
        ConfigReader.loadConfig();
        String env = ConfigReader.get("env");
        String url = ConfigReader.get("url_" + env);
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        Register.setDriver(driver);
        Homepage.setDriver(driver);
        Login.setDriver(driver);}
}
