package testCases.login;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class LoginNegativeTest extends BaseClass {
    private LoginPage loginPage;

    @BeforeMethod
    public void startLogin(){
        HomePage hp = new HomePage(driver);
        loginPage = hp.clickMyAccount().clickLogin();
    }

    @Test(groups = {"Master"}, dataProvider = "loginValidationData", dataProviderClass = DataProviders.class)
    public void InvalidLoginDataDriven(String caseName, String email, String password, String expected){
        logger.info("***** Bắt đầu TC_LF_InvalidLoginData *****");

        SoftAssert softAssert =  new SoftAssert();

        loginPage = loginPage.setEmail(email).setPassword(password).clickLoginFail();

        softAssert.assertEquals(loginPage.isWarningPasswordWrongDisplay(), expected, "Lỗi: " + caseName + " Thông báo sai email hoặc mật khẩu không khớp");
        softAssert.assertAll();

        logger.info("***** Kết thúc TC_LF_InvalidLoginData *****");
    }

    @Test(groups = {"Master"})
    public void TC_LF_012_UnsuccessfulLoginAttempts(){
        logger.info("***** Bắt đầu TC_LF_012_UnsuccessfulLoginAttempts *****");

        loginPage.setEmail("xyzabc123@gmail.com").setPassword("xyzabc1234").clickLoginSeveralTime();
        String currentWarning = loginPage.getWarningExceeded();
        Assert.assertEquals(currentWarning, "Warning: Your account has exceeded allowed number of login attempts. Please try again in 1 hour.", "Lỗi không hiển thị cảnh báo đăng nhập sai vượt quá số lần cho phép");

        logger.info("***** Kết thúc TC_LF_012_UnsuccessfulLoginAttempts *****");
    }
}
