//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import Baiscdata.Baiscs;
import Pages.Homepage;
import Pages.Register;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Registertest extends Baiscs {
    Register register = new Register();
    Homepage homepage=new Homepage();
    SoftAssert softAssert = new SoftAssert();

    public Registertest() {
    }

    @Test
    public void reglink() {
        homepage.openregesiter();
        register.enterregdata();
        String message =register.confirmreg();
        softAssert.assertEquals(message, "Your registration completed122", "Not correct");
        softAssert.assertAll();
    }
}
