package testCases.login;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.TestDataFactory;

import java.util.ResourceBundle;

public class LoginSecurityTest extends BaseClass {
    private LoginPage loginPage;
    private final ResourceBundle rb = TestDataFactory.rb;

    @BeforeMethod
    public void startLogin() {
        HomePage hp = new HomePage(driver);
        loginPage = hp.clickMyAccount().clickLogin();
    }

    @Test(groups = {"Master"})
    public void TC_LF_013_PasswordVisibilityToggled(){
        logger.info("***** Bắt đầu TC_LF_013_PasswordVisibilityToggled *****");

        loginPage.setPassword(rb.getString("password"));
        Assert.assertEquals(loginPage.getAttributePassword("type"), "password", "Lỗi mật khẩu không được ẩn dưới dạng * or .");

        logger.info("***** Kết thúc TC_LF_013_PasswordVisibilityToggled *****");
    }

    @Test(groups = {"Master"})
    public void TC_LF_015_PasswordNotVisibleInPageSource(){
        logger.info("***** Bắt đầu TC_LF_015_PasswordNotVisibleInPageSource *****");

        SoftAssert softAssert = new SoftAssert();
        String pass = rb.getString("password");
        loginPage.setPassword(pass);
        softAssert.assertEquals(loginPage.getAttributePassword("type"), "password", "Lỗi mật khẩu không được ẩn dưới dạng * or .");

        boolean pwdSource = loginPage.clickLoginFail().verifyPasswordNotPresentInSource("type", pass);
        softAssert.assertFalse(pwdSource, "Lỗi mật khẩu hiển thị dưới dang văn bản trên mã nguồn trang");
        softAssert.assertAll();
        logger.info("***** Kết thúc TC_LF_015_PasswordNotVisibleInPageSource *****");
    }

    @Test(groups = {"Master"})
    public void TC_LF_018_LoginSessionTimeout(){
        logger.info("***** Bắt đầu TC_LF_018_LoginSessionTimeout *****");

        MyAccountPage myacc = loginPage.setEmail(rb.getString("email")).setPassword(rb.getString("password")).clickLoginSuccess();
        Assert.assertTrue(myacc.isMyAccountPageExists(), "Login thất bại, không thể test session timeout");

        driver.manage().deleteAllCookies();
        driver.navigate().refresh();
        Assert.assertTrue(loginPage.isLoginPage(), "Lỗi không tự động đăng xuất sau khi token hết hạn");

        logger.info("***** Kết thúc TC_LF_018_LoginSessionTimeout *****");
    }
}
