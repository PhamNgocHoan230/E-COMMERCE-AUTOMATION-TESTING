package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MyAccountPage extends BasePage{
    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    private final By msgHeading = By.xpath("//h2[normalize-space()='My Account']");

    private final By myAccountDropmenu = By.xpath("//a[@title='My Account']");

    private final By newsletter = By.xpath("//a[normalize-space()='Subscribe / unsubscribe to newsletter']");

    private final By lnkLogout = By.xpath("//div[@class='list-group']//a[text()='Logout']");

    private final By lnkChangePassword = By.xpath("//a[normalize-space()='Change your password']");

    private final By lnkLogoToHomePage = By.xpath("//div[@id='logo']//a");

    public boolean isMyAccountPageExists()
    {
        return isElementDisplayed(msgHeading, "My Account");
    }

    public boolean isMyAccountURLCorrect(){
        try {
            return wait.until(ExpectedConditions.urlContains("/account"));
        } catch (Exception e) {
            throw new RuntimeException("Lỗi do URL hiện tại không chứa '/account'", e);
        }
    }

    public NewsletterSubscriptionPage clickNewsletter() {
        click(newsletter, "Subscribe / unsubscribe to newsletter");
        return new NewsletterSubscriptionPage(driver);
    }

    public MyAccountPage clickMyAccountDropmenu(){
        click(myAccountDropmenu, "My Account Dropmenu");
        return this;
    }

    public HomePage logout(){
        click(lnkLogout, "Logout link");
        LogoutPage logoutPage = new LogoutPage(driver);
        return logoutPage.clickBtnContinue();
    }

    public ChangePasswordPage clickChangePassword(){
        click(lnkChangePassword, "Change Password");
        return new ChangePasswordPage(driver);
    }

    public HomePage clickLnkLogoToHomePage(){
        click(lnkLogoToHomePage, "Logo");
        return new HomePage(driver);
    }
}
