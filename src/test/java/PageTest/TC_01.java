package PageTest;

import Base.TestBase;
import Pages.LoginPage;
import Utils.Config;
import org.testng.annotations.Test;

public class TC_01 extends TestBase {

    LoginPage loginPage = new LoginPage();


    @Test
    public void Test01() {
        loginPage.Login(Config.VALID_USERNAME, Config.VALID_PASSWORD);
        System.out.println("Login Successfully");
    }


}
