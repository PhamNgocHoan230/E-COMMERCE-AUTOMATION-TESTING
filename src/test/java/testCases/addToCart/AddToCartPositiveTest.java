package testCases.addToCart;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
import utilities.TestDataFactory;

import java.util.ResourceBundle;

public class AddToCartPositiveTest extends BaseClass {
    private final ResourceBundle rb = TestDataFactory.rb;

    @Test(groups = {"Master"})
    public void TC_ATC_001_AddToCart_ProductDisplayPage(){
        logger.info(" ***** Bắt đầu TC_ATC_001_AddToCart_ProductDisplayPage ***** ");

        HomePage hp = new HomePage(driver);
        ProductPage productPage = hp.searchProduct("iMac").clickProduct("iMac").clickBtnCart();
        String msg = productPage.getSuccessMessage();

        Assert.assertTrue(msg.contains("Success: You have added "), "Lỗi không thể thêm sản phẩm vào giỏ hàng");

        boolean resultProductIsDisplay = productPage.clickLnkShoppingCart().checkProductIsDisplay("iMac");
        Assert.assertTrue(resultProductIsDisplay, "Lỗi sản phẩm không hiển thị trong trang giỏ hàng");

        logger.info(" ***** kết thúc TC_ATC_001_AddToCart_ProductDisplayPage ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_ATC_002_AddToCart_WishListPage(){
        logger.info(" ***** Bắt đầu TC_ATC_002_AddToCart_WishListPage ***** ");
        String productName = "iMac";
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount().clickLogin().setEmail(rb.getString("email")).setPassword(rb.getString("password")).clickLoginSuccess();
        WishListPage wp = hp.setInputSearch(productName).clickBtnSearch().clickBtnAddToWishList().clickBtnToWishListPage().clickBtnAddToCart(productName);
        String msg = wp.msgSuccessAddToCart();

        Assert.assertTrue(msg.contains("Success: You have added "), "Lỗi không thể thêm sản phẩm vào giỏ hàng");

        boolean checkProductInShoppingCart = wp.clickBtnShoppingCart().checkProductIsDisplay(productName);
        Assert.assertTrue(checkProductInShoppingCart, "Lỗi sản phẩm " + productName + " không hiển thị trong giỏ hàng");

        logger.info(" ***** Kết thúc TC_ATC_002_AddToCart_WishListPage ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_ATC_003_AddToCart_SearchResultsPage(){
        logger.info(" ***** Bắt đầu TC_ATC_003_AddToCart_SearchResultsPage ***** ");
        String productName = "iMac";
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount().clickLogin().setEmail(rb.getString("email")).setPassword(rb.getString("password")).clickLoginSuccess();
        SearchPage sp = hp.setInputSearch(productName).clickBtnSearch().clickBtnAddToCart();
        Assert.assertTrue(sp.msgSuccessAddToCart().contains("Success: You have added "), "Lỗi không thể thêm sản phẩm vào giỏ hàng");

        ShoppingCartPage cp = sp.clickBtnCart().clickBtnToViewCart();
        boolean checkProductIsDisplay = cp.checkProductIsDisplay(productName);
        Assert.assertTrue(checkProductIsDisplay, "Lỗi sản phẩm " + productName + " không hiển thị trong giỏ hàng");

        logger.info(" ***** Kết thúc TC_ATC_003_AddToCart_SearchResultsPage ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_ATC_004_AddToCart_RelatedProducts(){
        logger.info(" ***** Bắt đầu TC_ATC_004_AddToCart_RelatedProducts ***** ");
        String productName = "Apple cinema 30";
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount().clickLogin().setEmail(rb.getString("email")).setPassword(rb.getString("password")).clickLoginSuccess();
        ProductPage pp = hp.setInputSearch(productName).clickBtnSearch().clickProduct(productName).clickAddRelatedProductToCart();
        String msgSuccessAddRelatedProductToCart = pp.checkMsgSuccessAddRelatedProductToCart();
        Assert.assertTrue(msgSuccessAddRelatedProductToCart.contains("Success: You have added "), "Lỗi không thể thêm sản phẩm vào giỏ hàng");

        String nameProductRelated = pp.getNameRelatedProduct().trim();
        ShoppingCartPage sp = pp.clickLnkShoppingCart();
        boolean checkProductIsDisplay = sp.checkProductIsDisplay(nameProductRelated);
        Assert.assertTrue(checkProductIsDisplay, "Lỗi sản phẩm " + nameProductRelated + " không hiển thị trong giỏ hàng");

        logger.info(" ***** Kết thúc TC_ATC_004_AddToCart_RelatedProducts ***** ");
    }

    @Test(groups = {"Master"})
    public void TC_ATC_005_AddToCart_CategoryPage(){
        logger.info(" ***** Bắt đầu TC_ATC_005_AddToCart_CategoryPage ***** ");
        HomePage hp = new HomePage(driver);
        String hoverElement = "Desktops";
        hp.hover(hoverElement);
        CategoryPage cp = hp.breadcrumb().clickBreadcrumb("Show All " + hoverElement);
        String categoryElement = "Mac";
        cp.clickCategory(categoryElement).clickBtnAddToCart();
        String msg = cp.msgSuccessAddToCart();
        Assert.assertTrue(msg.contains("Success: You have added "),  "Lỗi không thể thêm sản phẩm vào giỏ hàng");

        String nameProductAddToCart = cp.getNameProduct();
        ShoppingCartPage sp = cp.clickLnkShoppingCart();
        boolean checkProductIsDisplay = sp.checkProductIsDisplay(nameProductAddToCart);
        Assert.assertTrue(checkProductIsDisplay, "Lỗi sản phẩm " + nameProductAddToCart + " không hiển thị trong giỏ hàng");

        logger.info(" ***** Kết thúc TC_ATC_005_AddToCart_CategoryPage ***** ");
    }
}
