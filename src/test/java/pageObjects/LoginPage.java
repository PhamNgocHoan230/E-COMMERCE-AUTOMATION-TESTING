package pageObjects;

import models.RegisterData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver){
        super(driver);
    }

    private final By txtEmail = By.id("input-email");

    private final By txtPassword = By.id("input-password");

    private final By forgotPassword = By.xpath("//a[contains(@href,'forgotten') and normalize-space()='Forgotten Password']");

    private final By buttonLogin = By.cssSelector("input.btn.btn-primary");

    private final By buttonNewCustomer = By.cssSelector("a.btn.btn-primary");

    private final By elementLoginPage = By.xpath("//ul[@class='breadcrumb']//a[normalize-space()='Login']");

    private final By warningPasswordWrong = By.xpath("//div[@class='alert alert-danger alert-dismissible']");

    private final By warningExceeded = By.xpath("//div[@class='alert alert-danger alert-dismissible']");

    public LoginPage setEmail(String email){
        type(txtEmail, email, "Ô Email");
        return this;
    }

    public LoginPage setPassword(String password){
        type(txtPassword, password, "Ô Password");
        return this;
    }

    public ForgotPasswordPage  clickForgotPassword(){
        click(forgotPassword, "Ô Forgot Password");
        return new ForgotPasswordPage(driver);
    }

    public MyAccountPage clickLoginSuccess(){
        click(buttonLogin, "Nút đăng nhập");
        return new MyAccountPage(driver);
    }

    public LoginPage clickLoginFail(){
        click(buttonLogin, "Nút đăng nhập");
        return this;
    }

    public LoginPage clickLoginSeveralTime(){
        for(int i = 0; i <= 10; i++) {
            click(buttonLogin, "Nút đăng nhập");
        }
        return this;
    }

    public String getWarningExceeded(){
        return getText(warningExceeded, "Cảnh báo đăng nhập sai thông tin vượt quá số lần cho phép");
    }

    public AccountRegistrationPage clickNewCustomer(){
        click(buttonNewCustomer, "Nút đăng ký người dùng mới");
        return new AccountRegistrationPage(driver);
    }

    public boolean isLoginPage(){
        return isElementDisplayed(elementLoginPage, "Phần tử mặc định của trang login");
    }

    public boolean isLoginURLCorrect(){
        try{
            return wait.until(ExpectedConditions.urlContains("/login"));
        } catch (Exception e) {
            throw new RuntimeException("Lỗi do URL hiện tại không chứa '/login'", e);
        }
    }

    public boolean verifyPasswordNotPresentInSource(String type, String password){
        String typePassword = getAttribute(txtPassword, "Trường Password", type);
        String rawHtml = getAttribute(txtPassword, "Trường password", "outerHTML");

        return typePassword.equals("password") && rawHtml.contains(password);
    }

    public String getAttributePassword(String type){
        return getAttribute(txtPassword, "Trường Password", type);
    }

    public String isWarningPasswordWrongDisplay(){
        return getText(warningPasswordWrong, "Thông báo mật khẩu hoặc Email không chính xác");
    }
    public LoginPage setEmailByTabKey(String email){
        tabUntilElementFound("email", 30, "Trường Email");
        sendKeysToActiveElement("Trường Email", email);
        return this;
    }

    public LoginPage setPasswordByTabKey(String password){
        tabUntilElementFound("password", 10, "Trường Password");
        sendKeysToActiveElement("Trường Password", password);
        return this;
    }

    public LoginPage clickLoginByKeyboardFail(){
        tabUntilElementFound("Login", 10, "Nút Login");
        pressEnter("Nút Login");
        return this;
    }

    public MyAccountPage clickLoginByKeyboardSuccess(){
        tabUntilElementFound("Login", 10, "Nút Login");
        pressEnter("Nút Login");
        return new MyAccountPage(driver);
    }
}
