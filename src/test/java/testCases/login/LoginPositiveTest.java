package testCases.login;

import models.RegisterData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
import utilities.TestDataFactory;

import java.util.ResourceBundle;

public class LoginPositiveTest extends BaseClass {
    private final ResourceBundle rb = TestDataFactory.rb;
    private LoginPage loginPage;
    private boolean isPasswordChange = false;

    @BeforeMethod
    public void startLogin(){
        HomePage hp = new HomePage(driver);
        loginPage = hp.clickMyAccount().clickLogin();
    }

    @Test(groups = {"Master"})
    public void TC_LF_001_LoginWithValidCredentials(){
        logger.info("***** Bắt đầu TC_LF_001_LoginWithValidCredentials *****");

        Assert.assertTrue(loginPage.isLoginURLCorrect(), "URL không phải của trang login");
        Assert.assertTrue(loginPage.isLoginPage(), "Phần tử trang login không hiển thị");

        MyAccountPage myAccountPage = loginPage.setEmail(rb.getString("email"))
                                               .setPassword(rb.getString("password"))
                                               .clickLoginSuccess();

        Assert.assertTrue(myAccountPage.isMyAccountURLCorrect(), "URL không phải của trang My Account");
        Assert.assertTrue(myAccountPage.isMyAccountPageExists(), "Trang MyAccountPage không hiển thị sau khi đăng nhập");

        logger.info("***** Kết thúc TC_LF_001_LoginWithValidCredentials *****");
    }

    @Test(groups = {"Master"})
    public void TC_LF_007_LoginUsingKeyboardKeys(){
        logger.info("***** Bắt đầu TC_LF_007_LoginUsingKeyboardKeys *****");

        MyAccountPage myAccountPage = loginPage.setEmailByTabKey(rb.getString("email"))
                                               .setPasswordByTabKey(rb.getString("password"))
                                               .clickLoginByKeyboardSuccess();

        Assert.assertTrue(myAccountPage.isMyAccountURLCorrect(), "URL không phải của trang My Account");
        Assert.assertTrue(myAccountPage.isMyAccountPageExists(), "Trang MyAccountPage không hiển thị sau khi đăng nhập");

        logger.info("***** Kết thúc TC_LF_007_LoginUsingKeyboardKeys *****");
    }

   @Test(groups = {"Master"})
   public void TC_LF_016_LoginAfterChangingPassword(){
       logger.info("***** Bắt đầu TC_LF_016_LoginAfterChangingPassword *****");

       String email = rb.getString("email");
       String oldPassword = rb.getString("password");
       String newPassword = "12345";

       ChangePasswordPage changePassword  = loginPage.setEmail(email)
                                              .setPassword(oldPassword)
                                              .clickLoginSuccess()
                                              .clickChangePassword();

       loginPage = changePassword.setTxtPassword(newPassword)
                     .setTxtPaswordConfirm(newPassword)
                     .clickChangePasswordSuccess()
                     .logout()
                     .clickMyAccount()
                     .clickLogin()
                     .setEmail(email)
                     .setPassword(oldPassword)
                     .clickLoginFail();

       isPasswordChange = true;

       Assert.assertEquals(loginPage.isWarningPasswordWrongDisplay(), "Warning: No match for E-Mail Address and/or Password.");

       MyAccountPage myAccountPage = loginPage.setPassword(newPassword).clickLoginSuccess();
       Assert.assertTrue(myAccountPage.isMyAccountURLCorrect(), "URL không phải của trang My Account");
       Assert.assertTrue(myAccountPage.isMyAccountPageExists(), "Trang MyAccountPage không hiển thị sau khi đăng nhập");

       if(isPasswordChange){
           myAccountPage.clickChangePassword()
                        .setTxtPassword(oldPassword)
                        .setTxtPaswordConfirm(oldPassword)
                        .clickChangePasswordSuccess();

           isPasswordChange = false;

           logger.info("Đã khôi phục mật khẩu cũ thành công!");
       }

       logger.info("***** Kết thúc TC_LF_016_LoginAfterChangingPassword *****");
   }
}
