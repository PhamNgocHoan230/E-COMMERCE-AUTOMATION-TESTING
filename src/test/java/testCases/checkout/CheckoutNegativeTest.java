package testCases.checkout;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.ShoppingCartPage;
import testBase.BaseClass;
import utilities.TestDataFactory;

import java.util.ResourceBundle;

public class CheckoutNegativeTest extends BaseClass{
    private ResourceBundle rb = TestDataFactory.rb;

    @Test(groups = {"Master"})
    public void TC_CO_001_Checkout_EmptyCartRestriction() {
        logger.info(" ***** Bắt đầu TC_CO_001_Checkout_EmptyCartRestriction ***** ");

        HomePage hp = new HomePage(driver);
        ShoppingCartPage sp = hp.clickBtnCheckoutFail();
        Assert.assertTrue(sp.checkMsgEmptyShoppingCart(), "Lỗi giỏ hàng có sản phẩm");

        logger.info(" ***** Kết thúc TC_CO_001_Checkout_EmptyCartRestriction ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_CO_009_Checkout_BillingMandatoryValidation() {
        logger.info(" ***** Bắt đầu TC_CO_009_Checkout_BillingMandatoryValidation ***** ");
        SoftAssert softAssert = new SoftAssert();

        HomePage hp = new HomePage(driver);
        CheckoutPage sp = hp.searchProduct("iMac").clickBtnAddToCart().clickLnkShoppingCart().clickBtnCheckout();
        sp.login(rb.getString("email"), rb.getString("password")).clickRadioBillingNewAddress().clickBtnContinueBilling();

        softAssert.assertTrue(sp.getWarningFirstNameBilling().contains("First Name must be between 1 and 32 characters!"), "Lỗi cảnh báo trường first name không khớp");
        softAssert.assertTrue(sp.getWarningLastNameBilling().contains("Last Name must be between 1 and 32 characters!"), "Lỗi cảnh báo trường last name không khớp");
        softAssert.assertTrue(sp.getWarningAddress1Billing().contains("Address 1 must be between 3 and 128 characters!"), "Lỗi cảnh báo trường address 1 không khớp");
        softAssert.assertTrue(sp.getWarningCityBilling().contains("City must be between 2 and 128 characters!"), "Lỗi cảnh báo trường city không khớp");
        softAssert.assertTrue(sp.getWarningPostCodeBilling().contains("Postcode must be between 2 and 10 characters!"), "Lỗi cảnh báo trường Postcode không khớp");
        softAssert.assertTrue(sp.getWarningRegionStateBilling().contains("Please select a region / state!"), "Lỗi cảnh báo trường region / state không khớp");

        softAssert.assertAll();

        logger.info(" ***** Kết thúc TC_CO_009_Checkout_BillingMandatoryValidation ***** ");
    }
}
