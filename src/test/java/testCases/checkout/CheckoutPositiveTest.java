package testCases.checkout;

import models.CheckoutData;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pageObjects.CheckoutPage;
import pageObjects.HomePage;
import pageObjects.OrderSuccessPage;
import pageObjects.ShoppingCartPage;
import testBase.BaseClass;
import utilities.TestDataFactory;

import java.util.List;
import java.util.ResourceBundle;

public class CheckoutPositiveTest extends BaseClass {
    private CheckoutPage cp;
    private ShoppingCartPage sp;
    private ResourceBundle rb = TestDataFactory.rb;
    private boolean verifyTotalColumShoppingCart;
    private List<List<Object>> listShoppingCart;

    public void startCheckout(HomePage hp, String nameProduct, boolean getInfoShoppingCart){
        sp = hp.searchProduct(nameProduct).clickBtnAddToCart().clickLnkShoppingCart();
        if(getInfoShoppingCart){
            verifyTotalColumShoppingCart = sp.checkTotalPriceInLastColum();
            listShoppingCart = sp.getInformationProduct();
        }
        cp = sp.clickBtnCheckout();
    }

    public void startCheckout(String nameProduct, boolean getInfoShoppingCart){
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount()
                .clickLogin()
                .setEmail(rb.getString("email"))
                .setPassword(rb.getString("password"))
                .clickLoginSuccess()
                .clickLnkLogoToHomePage();
        startCheckout(hp, nameProduct, getInfoShoppingCart);
    }

    @Test(groups = {"Master"})
    public void TC_CO_002_Checkout_NavigateFromShoppingCartPage(){
        logger.info(" ***** Bắt đầu TC_CO_002_Checkout_NavigateFromShoppingCartPage ***** ");

        String nameProduct = "iMac";
        HomePage hp = new HomePage(driver);
        startCheckout(hp, nameProduct, false);

        Assert.assertTrue(cp.checkCheckoutPageDisplay(), "Lỗi trang checkout không hiển thị");
        Assert.assertTrue(cp.isCheckoutURLCorrect(), "Lỗi URL trang checkout không chính xác");

        logger.info(" ***** Kết thúc TC_CO_002_Checkout_NavigateFromShoppingCartPage ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_CO_003_Checkout_NavigateFromHeaderOption(){
        logger.info(" ***** Bắt đầu TC_CO_003_Checkout_NavigateFromHeaderOption ***** ");

        String nameProduct = "iMac";
        HomePage hp = new HomePage(driver);
        cp = hp.searchProduct(nameProduct).clickBtnAddToCart().clickBtnCheckout();

        Assert.assertTrue(cp.checkCheckoutPageDisplay(), "Lỗi trang checkout không hiển thị");
        Assert.assertTrue(cp.isCheckoutURLCorrect(), "Lỗi URL trang checkout không chính xác");

        logger.info(" ***** Kết thúc TC_CO_003_Checkout_NavigateFromHeaderOption ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_CO_004_Checkout_NavigateFromCartBlock(){
        logger.info(" ***** Bắt đầu TC_CO_004_Checkout_NavigateFromCartBlock ***** ");

        String nameProduct = "iMac";
        HomePage hp = new HomePage(driver);

        cp = hp.searchProduct(nameProduct).clickBtnAddToCart().clickBtnCart().clickLnkCheckout();

        Assert.assertTrue(cp.checkCheckoutPageDisplay(), "Lỗi trang checkout không hiển thị");
        Assert.assertTrue(cp.isCheckoutURLCorrect(), "Lỗi URL trang checkout không chính xác");

        logger.info(" ***** Kết thúc TC_CO_004_Checkout_NavigateFromCartBlock ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_CO_005_Checkout_RegUser_ExistingAddress(){
        logger.info(" ***** Bắt đầu TC_CO_005_Checkout_RegUser_ExistingAddress ***** ");

        SoftAssert softAssert = new SoftAssert();

        String nameProduct = "iMac";
        startCheckout(nameProduct, true);

        softAssert.assertTrue(cp.isSelectedRadioBilling(), "Lỗi radio 'I want to use an existing address' không được lựa chọn mặc định");
        String existsBillingAddress = cp.getBilling();
        softAssert.assertTrue(existsBillingAddress.contains("Minh Khai - Bắc Từ Liêm - Hà Nội - Việt Nam"), "Lỗi thông tin billing không chính xác");

        cp.clickBtnContinueBilling();
        softAssert.assertTrue(cp.isSelectedRadioDeliveryDetail(), "Lỗi radio 'I want to use an existing address' không được lựa chọn mặc định");
        String existsDeliveryAddress = cp.getDeliveryDetail();
        softAssert.assertTrue(existsDeliveryAddress.contains("Minh Khai - Bắc Từ Liêm - Hà Nội - Việt Nam"), "Lỗi thông tin delivery không chính xác");
        cp.clickBtnContinueDeliveryDetail();
        softAssert.assertTrue(cp.isSelectedRadioDeliveryMethod(), "Lỗi radio 'Flat Shipping Rate - $5.00' không được lựa chọn mặc định");

        cp.clickBtnContinueDeliveryMethod();
        softAssert.assertTrue(cp.isSelectedRadioPaymentMethod(), "Lỗi radio 'Cash On Delivery' không được lựa chọn mặc định");

        cp.selectTermsAndConditions().clickBtnContinuePaymentMethod();
        softAssert.assertTrue(verifyTotalColumShoppingCart, "Tổng tiền của sản phẩm trong giỏ hàng không đúng");

        List<List<Object>> listCheckOut = cp.getInformationProduct();
        softAssert.assertTrue(cp.compareConfirmOrder(listShoppingCart, listCheckOut), "Thông tin các sản phẩm trang giỏ hàng không khớp các sản phẩm trang thanh toán");
        softAssert.assertTrue(cp.verifyTotalPrice(listCheckOut), "Tổng tiền thanh toán không chính xác");

        OrderSuccessPage op = cp.clickBtnConfirmOrderBeforeCloseAlert().closeAlert().clickBtnConfirmOrderAfterCloseAlert();
        softAssert.assertTrue(op.checkoutSuccess(), "Lỗi thanh toán không thành công");

        softAssert.assertAll();

        logger.info(" ***** Kết thúc TC_CO_005_Checkout_RegUser_ExistingAddress ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_CO_006_Checkout_RegUser_NewBillingMandatory() {
        logger.info(" ***** Bắt đầu TC_CO_006_Checkout_RegUser_NewBillingMandatory ***** ");

        SoftAssert softAssert = new SoftAssert();

        String nameProduct = "iMac";
        startCheckout(nameProduct, true);

        softAssert.assertTrue(cp.isSelectedRadioBilling(), "Lỗi radio 'I want to use an existing address' không được lựa chọn mặc định");
        String existsBillingAddress = cp.getBilling();
        softAssert.assertTrue(existsBillingAddress.contains("Minh Khai - Bắc Từ Liêm - Hà Nội - Việt Nam"), "Lỗi thông tin billing không chính xác");

        CheckoutData data = TestDataFactory.checkoutData();
        data.setAddress2("");
        data.setCompany("");
        data.setPostCode("");

        cp.fillBillingForm(data).clickBtnContinueBilling();
        softAssert.assertTrue(cp.isSelectedRadioDeliveryDetail(), "Lỗi radio 'I want to use an existing address' không được lựa chọn mặc định");
        String existsDeliveryAddress = cp.getDeliveryDetail();
        softAssert.assertTrue(existsDeliveryAddress.contains("Minh Khai - Bắc Từ Liêm - Hà Nội - Việt Nam"), "Lỗi thông tin delivery không chính xác");
        cp.clickBtnContinueDeliveryDetail();
        softAssert.assertTrue(cp.isSelectedRadioDeliveryMethod(), "Lỗi radio 'Flat Shipping Rate - $5.00' không được lựa chọn mặc định");

        cp.clickBtnContinueDeliveryMethod();
        softAssert.assertTrue(cp.isSelectedRadioPaymentMethod(), "Lỗi radio 'Cash On Delivery' không được lựa chọn mặc định");

        cp.selectTermsAndConditions().clickBtnContinuePaymentMethod();
        softAssert.assertTrue(verifyTotalColumShoppingCart, "Tổng tiền của sản phẩm trong giỏ hàng không đúng");

        List<List<Object>> listCheckOut = cp.getInformationProduct();
        softAssert.assertTrue(cp.compareConfirmOrder(listShoppingCart, listCheckOut), "Thông tin các sản phẩm trang giỏ hàng không khớp các sản phẩm trang thanh toán");
        softAssert.assertTrue(cp.verifyTotalPrice(listCheckOut), "Tổng tiền thanh toán không chính xác");

        OrderSuccessPage op = cp.clickBtnConfirmOrderBeforeCloseAlert().closeAlert().clickBtnConfirmOrderAfterCloseAlert();
        softAssert.assertTrue(op.checkoutSuccess(), "Lỗi thanh toán không thành công");

        softAssert.assertAll();

        logger.info(" ***** Kết thúc TC_CO_006_Checkout_RegUser_NewBillingMandatory ***** ");
    }
}
