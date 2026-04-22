package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishListPage extends BasePage{
    public WishListPage(WebDriver driver){
        super(driver);
    }

    private final By nameProduct = By.xpath("//div[@class='table-responsive']//tbody//td[2]/a");

    private final By btnShoppingCart = By.id("wishlist-total");

    private final By successMessage = By.xpath("//div[@class='alert alert-success alert-dismissible']");

    public WishListPage clickBtnAddToCart(String product) {
        String dynamicXpath = "//td[contains(., '" + product + "')]/following-sibling::td/button[@data-original-title='Add to Cart']";

        click(By.xpath(dynamicXpath), "Nút Add to Cart của sản phẩm: " + product);
        return this;
    }

    public ShoppingCartPage clickBtnShoppingCart(){
        click(btnShoppingCart, "Nút chuyển sang trang giỏ hàng");
        return new ShoppingCartPage(driver);
    }

    public String msgSuccessAddToCart(){
        return getText(successMessage, "Thông báo thêm giỏ hàng thành công");
    }
}
