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

public class CheckoutUITest extends BaseClass {
    private ResourceBundle rb = TestDataFactory.rb;

    @Test(groups = {"Master"})
    public void TC_CO_008_Checkout_BillingPlaceholderCheck() {
        logger.info(" ***** Bắt đầu TC_CO_008_Checkout_BillingPlaceholderCheck ***** ");
        SoftAssert softAssert = new SoftAssert();

        HomePage hp = new HomePage(driver);
        CheckoutPage sp = hp.searchProduct("iMac").clickBtnAddToCart().clickLnkShoppingCart().clickBtnCheckout();
        sp.login(rb.getString("email"), rb.getString("password")).clickRadioBillingNewAddress();

        softAssert.assertTrue(sp.getPlacehoderFirstNameBilling().contains("First Name"), "Lỗi placeholder trường First Name không đúng");
        softAssert.assertTrue(sp.getPlacehoderLastNameBilling().contains("Last Name"), "Lỗi placeholder trường Last Name không đúng");
        softAssert.assertTrue(sp.getPlacehoderCompanyBilling().contains("Company"), "Lỗi placeholder trường Company không đúng");
        softAssert.assertTrue(sp.getPlacehoderAddress1Billing().contains("Address 1"), "Lỗi placeholder trường Address 1 không đúng");
        softAssert.assertTrue(sp.getPlacehoderAddress2Billing().contains("Address 2"), "Lỗi placeholder trường Address 2 không đúng");
        softAssert.assertTrue(sp.getPlacehoderCityBilling().contains("City"), "Lỗi placeholder trường City không đúng");
        softAssert.assertTrue(sp.getPlacehoderPostcodeBilling().contains("Post Code"), "Lỗi placeholder trường Post Code không đúng");

        softAssert.assertAll();

        logger.info(" ***** Kết thúc TC_CO_008_Checkout_BillingPlaceholderCheck ***** ");
    }
}
