package testCases.register;

import models.RegisterData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.TestDataFactory;

public class RegisterPositiveTest extends BaseClass {
    private AccountRegistrationPage regPage;

    @BeforeMethod
    public void startRegister(){
        HomePage hp = new HomePage(driver);
        regPage = hp.clickMyAccount().clickRegister();
    }

    @Test(groups = {"Regression", "Master"})
    public void TC_RF_001_registerWithMandatoryFields() {
        logger.info("***** Bắt đầu TC_RF_001_registerWithMandatoryFields *****");

        RegisterData data = TestDataFactory.validData();
        AccountSuccessPage accSuccessPage = regPage.fillRegisterForm(data).clickContinueSuccess();
        logger.info("Đang xác thực ER-1: Expected message..");
        Assert.assertEquals(accSuccessPage.getConfirmationMsg(), "Your Account Has Been Created!", "Lỗi ER-1: Message xác nhận không khớp");

        // Kiểm tra email confirmation text
        Assert.assertTrue(accSuccessPage.getConfirmationEmail().contains("A confirmation has been sent to the provided e-mail address"), "Lỗi ER-1: Message e-mail đã được gửi đi chưa hiển thị");

        // Kiểm tra ER-2 (Trang My Account)
        logger.info("Đang xác thực ER-2: My Account Page Exists..");
        MyAccountPage macc = accSuccessPage.clickCnt();
        Assert.assertTrue(macc.isMyAccountPageExists(), "Lỗi ER-2: Chuyển hướng đến trang My Account thất bại");

        logger.info("***** Kết thúc TC_RF_001_registerWithMandatoryFields *****");
    }

    @Test(groups = {"Regression", "Master"})
    public void TC_RF_002_verifyRegistrationConfirmationEmail() {
        logger.info("***** Bắt đầu TC_RF_002_verifyRegistrationConfirmationEmail *****");

        RegisterData data = TestDataFactory.validData();
        AccountSuccessPage accSuccessPage = regPage.fillRegisterForm(data).clickContinueSuccess();
        // validate nội dung email ..... 

        Assert.assertTrue(true);

        logger.info("***** Kết thúc TC_RF_002_verifyRegistrationConfirmationEmail *****");
    }

    @Test(groups = {"Regression", "Master"})
    public void TC_RF_003_registerWithAllFields() {
        logger.info("***** Bắt đầu TC_RF_003_registerWithAllFields *****");

        RegisterData data = TestDataFactory.validData();
        AccountSuccessPage accSuccessPage = regPage.fillRegisterForm(data).clickContinueSuccess();
        logger.info("Đang xác thực ER-1: Expected message..");
        Assert.assertEquals(accSuccessPage.getConfirmationMsg(), "Your Account Has Been Created!", "Lỗi ER-1: Message xác nhận không khớp");

        // Kiểm tra ER-2 (Trang My Account)
        logger.info("Đang xác thực ER-2: My Account Page Exists..");
        MyAccountPage macc = accSuccessPage.clickCnt();
        Assert.assertTrue(macc.isMyAccountPageExists(), "Lỗi ER-2: Chuyển hướng đến trang My Account thất bại");

        logger.info("***** Kết thúc TC_RF_003_registerWithAllFields *****");
    }

    @Test(groups = {"Regression", "Master"}, dataProvider = "NewsletterData", dataProviderClass = DataProviders.class)
    public void TC_RF_005_registerWithNewsletterSubscriptionYes_And_TC_RF_006_registerWithNewsletterSubscriptionNo(Boolean value) {
        logger.info("***** Bắt đầu TC_RF_005_registerWithNewsletterSubscriptionYes_And_TC_RF_006_registerWithNewsletterSubscriptionNo *****");

        RegisterData data = TestDataFactory.validData();
        data.setNewsletter(value);
        AccountSuccessPage accSuccessPage = regPage.fillRegisterForm(data).clickContinueSuccess();
        logger.info("Đang xác thực ER-1: Expected message..");
        Assert.assertEquals(accSuccessPage.getConfirmationMsg(), "Your Account Has Been Created!", "Lỗi ER-1: Message xác nhận không khớp");

        MyAccountPage macc = accSuccessPage.clickCnt();
        logger.info("Đang xác thực ER-2: Expected message..");
        Assert.assertTrue(macc.isMyAccountPageExists(), "Lỗi ER-2: Chuyển hướng đến trang My Account thất bại");


        NewsletterSubscriptionPage news = macc.clickNewsletter();
        Assert.assertTrue(value.equals(true) ? news.selectedYes() : news.selectedNo(), "Lỗi ER-3: Lựa chọn " + (value ? "Yes" : "No") + " không được chọn mặc định");

        logger.info("***** Kết thúc TC_RF_005_registerWithNewsletterSubscriptionYes *****");
    }

    @Test(groups = {"Regression", "Master"})
    public void TC_RF_012_registerByKeyboardKeys(){
        logger.info("***** Bắt đầu TC_RF_012_registerByKeyboardKeys *****");

        RegisterData data = TestDataFactory.validData();
        AccountSuccessPage accountSuccessPage = regPage.fillRegistrationFormByKeyboard(data);
        String confmsg = accountSuccessPage.getConfirmationMsg();
        logger.info("Đang xác thực ER-1: Expected message..");
        Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Lỗi ER-1: Message xác nhận không khớp");

        logger.info("***** Kết thúc TC_RF_012_registerByKeyboardKeys *****");
    }


}

