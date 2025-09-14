//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import Baiscdata.Baiscs;
import Pages.Homepage;
import Pages.Login;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Logintest extends Baiscs {
    Homepage homePage = new Homepage();
    Login login = new Login();
    SoftAssert softAssert = new SoftAssert();

    public Logintest() {
    }

    @Test
    public void login() {
        homePage.openlogin();
        login.logindata();
        boolean result = Homepage.isMyAccountDisplayed();
        Assert.assertTrue(result, "Not logged in");
    }
}
