package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoryPage extends BasePage{
    public CategoryPage(WebDriver driver){
        super(driver);
    }

    private final By btnAddToCart = By.xpath("//div[@class='button-group']//button[1]");

    private final By msgSuccessAddToCart = By.xpath("//div[@class='alert alert-success alert-dismissible']");

    private final By linkShoppingCart = By.xpath("//a[normalize-space()='shopping cart']");

    private final By nameProduct = By.xpath("//div[@class='product-thumb']//div[@class='caption']//a");

    public CategoryPage clickCategory(String linkText){
        By element = By.xpath("//div[@class='list-group']//a[contains(text(),'" + linkText + "')]");
        click(element, "Danh mục "+ linkText);
        return this;
    }

    public CategoryPage clickBtnAddToCart(){
        click(btnAddToCart, "Nút thêm sản phẩm vào giỏ hàng");
        return this;
    }

    public String msgSuccessAddToCart(){
        return getText(msgSuccessAddToCart, "Thông báo thêm vào giỏ hàng thành công");
    }

    public ShoppingCartPage clickLnkShoppingCart(){
        click(linkShoppingCart, "Liên kết đến trang giỏ hàng");
        return new ShoppingCartPage(driver);
    }

    public String getNameProduct(){
        return getText(nameProduct, "Tên sản phẩm");
    }
}
