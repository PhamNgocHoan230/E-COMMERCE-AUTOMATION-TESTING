package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import testBase.BaseClass;

public class ProductPage extends BasePage{
    public ProductPage(WebDriver driver){
        super(driver);
    }

    private final By btnCart = By.id("button-cart");

    private final By lnkShoppingCart = By.xpath("//a[normalize-space()='shopping cart']");

    private final By successMessage = By.xpath("//div[@class='alert alert-success alert-dismissible']");

    private final By btnAddToCartRelatedProduct = By.xpath("//div[@class='col-xs-6 col-sm-3']//button[1]");

    private final By msgSuccessAddRelatedProductToCart = By.xpath("//div[@class='alert alert-success alert-dismissible']");

    private final By nameRelateProduct = By.xpath("//div[@class='product-thumb transition']//div[@class='caption']//h4/a");

    public ProductPage clickBtnCart(){
        click(btnCart, "Nút thêm sản phẩm vào giỏ hàng");
        return this;
    }

    public ShoppingCartPage clickLnkShoppingCart(){
        click(lnkShoppingCart, "Link trang Shopping Cart");
        return new ShoppingCartPage(driver);
    }

    public String getSuccessMessage(){
        return getText(successMessage, "Thông báo thêm sản phẩm vào giỏ hàng thành công");
    }

    public ProductPage clickAddRelatedProductToCart(){
        click(btnAddToCartRelatedProduct, "Thêm sản phẩm có liên quan vào giỏ hàng");
        return this;
    }

    public String getNameRelatedProduct(){
        return getText(nameRelateProduct, "Tên sản phẩm liên quan");
    }

    public String checkMsgSuccessAddRelatedProductToCart(){
        return getText(msgSuccessAddRelatedProductToCart, "Thông báo thêm sản phẩm liên quan vào giỏ hàng thành công");
    }
}
