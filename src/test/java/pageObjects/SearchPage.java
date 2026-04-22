package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage{
    public SearchPage(WebDriver driver){
        super(driver);
    }

    private final By linkProductByImage = By.xpath("//div[contains(@class,'product-thumb')]//div[@class='image']//a");

    private final By linkProductByName = By.xpath("//div[contains(@class,'product-thumb')]//div[@class='caption']//a");

    private final By btnAddToWishList = By.xpath("//button[contains(@data-original-title,'Add to Wish List')]");

    private final By btnToWishListPage = By.id("wishlist-total");

    private final By btnAddToCart = By.xpath("//div[@class='button-group']/button[1]");

    private final By msgSuccessAddToCart = By.xpath("//div[@class='alert alert-success alert-dismissible']");

    private final By btnCart = By.xpath("//button[@class='btn btn-inverse btn-block btn-lg dropdown-toggle']");

    private final By btnViewCart = By.xpath("//strong[normalize-space()='View Cart']");

    private final By lnkCheckout = By.xpath("//strong[normalize-space()='Checkout']");

    private final By lnkShoppingCart = By.xpath("//a[normalize-space()='shopping cart']");

    private final By btnCheckout = By.xpath("//nav[@id='top']//li//a[normalize-space()='Checkout']");

    public ProductPage clickProduct(String textToSearch){
        clickElementFromListByText(linkProductByName, textToSearch);
        return new ProductPage(driver);
    }

    public SearchPage clickBtnAddToWishList(){
        click(btnAddToWishList, "Nút thêm vào danh sách yêu thích");
        return this;
    }

    public WishListPage clickBtnToWishListPage(){
        click(btnToWishListPage, "Nút chuyển tới trang Wish List");
        return new WishListPage(driver);
    }

    public SearchPage clickBtnAddToCart(){
        click(btnAddToCart, "Nút thêm vào giỏ hàng");
        return this;
    }

    public String msgSuccessAddToCart(){
        return getText(msgSuccessAddToCart, "Thông báo đã thêm sản phẩm vào giỏ hàng");
    }

    public SearchPage clickBtnCart(){
        click(btnCart, "Nút giỏ hàng");
        return this;
    }

    public ShoppingCartPage clickBtnToViewCart(){
        click(btnViewCart, "Nút xem chi tiết giỏ hàng");
        return new ShoppingCartPage(driver);
    }

    public ShoppingCartPage clickLnkShoppingCart(){
        click(lnkShoppingCart, "Link trang Shopping Cart");
        return new ShoppingCartPage(driver);
    }

    public CheckoutPage clickBtnCheckout(){
        click(btnCheckout, "Nút Checkout");
        return new CheckoutPage(driver);
    }

    public CheckoutPage clickLnkCheckout(){
        click(lnkCheckout, "Đường dẫn trang checkout");
        return new CheckoutPage(driver);
    }
}
