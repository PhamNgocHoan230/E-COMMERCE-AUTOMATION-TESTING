package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{
    private BreadcrumbComponent breadcrumb;

    public HomePage(WebDriver driver) {
        super(driver);
        this.breadcrumb = new BreadcrumbComponent(driver);
    }

    private final By lnkMyAccount = By.xpath("//a[@title='My Account']");

    private final By lnkRegister = By.xpath("//a[normalize-space()='Register']");

    private final By lnkLogin = By.xpath("//a[normalize-space()='Login']");

    private final By txtSearch = By.cssSelector("input[placeholder='Search']");

    private final By btnSearch = By.cssSelector("button[class='btn btn-default btn-lg']");

    private final By btnCheckout = By.xpath("//nav[@id='top']//li//a[normalize-space()='Checkout']");

    public HomePage clickMyAccount() {
        click(lnkMyAccount, "My Account");
        return this;
    }

    public AccountRegistrationPage clickRegister() {
        click(lnkRegister, "Register");
        return new AccountRegistrationPage(driver);
    }

    public LoginPage clickLogin() {
        click(lnkLogin, "Login");
        return new LoginPage(driver);
    }

    public HomePage setInputSearch(String value){
        type(txtSearch, value,"Ô tìm kiếm");
        return this;
    }

    public SearchPage clickBtnSearch(){
        click(btnSearch, "Nút tìm kiếm");
        return new SearchPage(driver);
    }

    public SearchPage searchProduct(String textToSearch){
        type(txtSearch, textToSearch,"Ô tìm kiếm");
        click(btnSearch, "Nút tìm kiếm");
        return new SearchPage(driver);
    }

    public BreadcrumbComponent breadcrumb() {
        return breadcrumb;
    }

    public CheckoutPage clickBtnCheckout(){
        click(btnCheckout, "Nút Checkout");
        return new CheckoutPage(driver);
    }

    public ShoppingCartPage clickBtnCheckoutFail(){
        click(btnCheckout, "Nút Checkout");
        return new ShoppingCartPage(driver);
    }
}
