package testCases.register;

import models.RegisterData;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.JavaScriptHelper;
import utilities.TestDataFactory;

public class RegisterValidationTest extends BaseClass {
    private AccountRegistrationPage regPage;
    @BeforeMethod
    public void startRegister(){
        HomePage hp = new HomePage(driver);
        regPage = hp.clickMyAccount().clickRegister();
    }

    @Test(groups = {"Master"})
    public void TC_RF_004_verifyWarningForEmptyMandatoryFields(){
        logger.info("***** Bắt đầu TC_RF_005_registerWithNewsletterSubscriptionYes_And_TC_RF_006_registerWithNewsletterSubscriptionNo *****");

        regPage.clickContinueFail();
        logger.info("Đang xác thực ER-1: Expected message..");

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(regPage.displayWarningFirstName(), "First Name must be between 1 and 32 characters!", "Thông báo lỗi First Name không hiển thị");
        softAssert.assertEquals(regPage.displayWarningLastName(), "Last Name must be between 1 and 32 characters!", "Thông báo lỗi Last Name không hiển thị");
        softAssert.assertEquals(regPage.displayWarningEmail(), "E-Mail Address does not appear to be valid!", "Thông báo lỗi E-mail không hiển thị");
        softAssert.assertEquals(regPage.displayWarningTelephone(), "Telephone must be between 3 and 32 characters!", "Thông báo lỗi Telephone không hiển thị");
        softAssert.assertEquals(regPage.displayWarningPassword(), "Password must be between 4 and 20 characters!", "Thông báo lỗi Password không hiển thị");
        softAssert.assertEquals(regPage.displayWarningPrivacyPolicy(), "Warning: You must agree to the Privacy Policy!", "Thông báo lỗi Privacy Policy không hiển thị");

        softAssert.assertAll();

        logger.info("***** Kết thúc TC_RF_004_verifyWarningForEmptyMandatoryFields *****");
    }

    @Test(groups = "Master")
    public void TC_RF_008_verifyWarningForPasswordMismatch(){
        logger.info("***** Bắt đầu TC_RF_008_verifyWarningForPasswordMismatch *****");

        RegisterData data = TestDataFactory.validData();
        data.setPassword("12345");
        data.setConfirmPassword("abcde");

        regPage.fillRegisterForm(data).clickContinueFail();

        Assert.assertEquals(regPage.displayWarningPasswordConfirm(), "Password confirmation does not match password!", "Thông báo lỗi Password Confirm không hiển thị");

        logger.info("***** Kết thúc TC_RF_008_verifyWarningForPasswordMismatch *****");
    }

    @Test(description = "Đăng ký với Email đã tồn tại trong hệ thống")
    public void TC_RF_009_RegisterWithExistingEmail() {
        logger.info("***** Bắt đầu TC_RF_009_RegisterWithExistingEmail *****");

        RegisterData data = TestDataFactory.validData();
        data.setEmail(TestDataFactory.getExistingEmail());

        regPage.fillRegisterForm(data).clickContinueFail();

        Assert.assertEquals(regPage.displayWarningPrivacyPolicy(), "Warning: E-Mail Address is already registered!", "Thông báo email đã tồn tại không hiển thị");

        logger.info("***** Kết thúc TC_RF_009_RegisterWithExistingEmail *****");
    }

    @Test(groups = {"Master"}, dataProvider = "emailValidationData", dataProviderClass = DataProviders.class, description = "Kiểm tra validate trường Email")
    public void TC_RF_010_EmailValidation(String caseName, String email, String expectedMessage) {
        logger.info("***** Bắt đầu TC_RF_010_EmailValidation *****");

        RegisterData data = TestDataFactory.validData();
        data.setEmail(email);

        regPage.fillRegisterForm(data);
        JavaScriptHelper.disableHTML5Validation(driver);
        regPage.clickContinueFail();

        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(regPage.displayWarningEmail(), expectedMessage,
                "[" + caseName + "] Thông báo lỗi trường Email không khớp!");
        softAssert.assertAll();
        logger.info("***** Kết thúc TC_RF_010_EmailValidation *****");
    }

    @Test(groups = {"Master"}, dataProvider = "phoneValidationData", dataProviderClass = DataProviders.class, description = "Kiểm tra validate trường Telephone")
    public void TC_RF_011_verifyWarningForInvalidPhoneNumber(String caseName, String phone, String expectedMessage) {
        logger.info("***** Bắt đầu TC_RF_011_verifyWarningForInvalidPhoneNumber *****");

        RegisterData data = TestDataFactory.validData();
        data.setPhone(phone);

        regPage.fillRegisterForm(data).clickContinueFail();

        SoftAssert softAssert = new SoftAssert();
        boolean isDisplayed = regPage.isPhoneErrorDisplayed();
        softAssert.assertTrue(isDisplayed,
                "[BUG][Phone][" + caseName + "] Website không validate định dạng số điện thoại (Dữ liệu nhập: " + phone + ")");

        if(isDisplayed) {
            softAssert.assertEquals(regPage.displayWarningTelephone(), expectedMessage,
                    "[" + caseName + "] Thông báo lỗi trường Telephone không khớp!");
        }
        softAssert.assertAll();

        logger.info("***** Kết thúc TC_RF_011_verifyWarningForInvalidPhoneNumber *****");
    }

    @Test(groups = {"Master"}, description = "Kiểm tra validate trường Privacy Policy")
    public void TC_RF_021_verifyWarningWhenPrivacyPolicyNotAccepted() {
        logger.info("***** Bắt đầu TC_RF_021_verifyWarningWhenPrivacyPolicyNotAccepted *****");

        RegisterData data = TestDataFactory.validData();
        data.setPrivacyPolicy(false);

        regPage.fillRegisterForm(data).clickContinueFail();

        Assert.assertEquals(regPage.displayWarningPrivacyPolicy(), "Warning: You must agree to the Privacy Policy!", "Thông báo lỗi Privacy Policy không hiển thị");

        logger.info("***** Kết thúc TC_RF_021_verifyWarningWhenPrivacyPolicyNotAccepted *****");
    }

    @Test(groups = {"Master"})
    public void TC_RF_024_verifyWarningForEmptyPasswordConfirm() {
        logger.info("***** Bắt đầu TC_RF_024_verifyWarningForEmptyPasswordConfirm *****");

        RegisterData data = TestDataFactory.validData();
        data.setConfirmPassword("");

        regPage.fillRegisterForm(data).clickContinueFail();

        Assert.assertEquals(regPage.displayWarningPasswordConfirm(), "Password confirmation does not match password!", "Thông báo lỗi Password Confirm không hiển thị");

        logger.info("***** Kết thúc TC_RF_024_verifyWarningForEmptyPasswordConfirm *****");
    }
}
