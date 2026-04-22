package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ChangePasswordPage extends BasePage{
    public ChangePasswordPage(WebDriver driver){
        super(driver);
    }

    private final By txtPassword = By.xpath("//input[@id='input-password']");

    private final By txtPaswordConfirm = By.xpath("//input[@id='input-confirm']");

    private final By btnContinue = By.xpath("//input[@value='Continue']");

    public ChangePasswordPage setTxtPassword(String password){
        type(txtPassword, password, "Trường Password");
        return this;
    }

    public ChangePasswordPage setTxtPaswordConfirm(String paswordConfirm){
        type(txtPaswordConfirm, paswordConfirm, "Trường Password Confirm");
        return this;
    }

    public MyAccountPage clickChangePasswordSuccess(){
        click(btnContinue, "Nút continue (Trang Change Password)");
        return new MyAccountPage(driver);
    }

    public ChangePasswordPage clickChangePasswordFail(){
        click(btnContinue, "Nút continue (Trang Change Password)");
        return this ;
    }
}
