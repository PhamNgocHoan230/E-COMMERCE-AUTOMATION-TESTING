package pageObjects;

import models.RegisterData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;

public class AccountRegistrationPage extends BasePage{
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }

    private final By txtFirstname = By.xpath("//input[@id='input-firstname']");

    private final By txtLastname = By.xpath("//input[@id='input-lastname']");

    private final By txtEmail = By.xpath("//input[@id='input-email']");

    private final By txtTelephone = By.xpath("//input[@id='input-telephone']");

    private final By txtPassword = By.xpath("//input[@id='input-password']");

    private final By txtConfirmPassword = By.xpath("//input[@id='input-confirm']");

    private final By radioYes = By.xpath("//input[@name='newsletter' and @value='1']");

    private final By radioNo = By.xpath("//input[@name='newsletter' and @value='0']");

    private final By chkbPolicy = By.xpath("//input[@name='agree']");

    private final By btnContinue = By.xpath("//input[@value='Continue']");

    private final By warningFirstName = By.xpath("//input[@name='firstname']/following-sibling::div[@class='text-danger']");

    private final By warningLastName = By.xpath("//input[@name='lastname']/following-sibling::div[@class='text-danger']");

    private final By warningEmail = By.xpath("//input[@name='email']/following-sibling::div[@class='text-danger']");

    private final By warningTelephone = By.xpath("//input[@name='telephone']/following-sibling::div[@class='text-danger']");

    private final By warningPassword = By.xpath("//input[@name='password']/following-sibling::div[@class='text-danger']");

    private final By warningPasswordConfirm = By.xpath("//input[@name='confirm']/following-sibling::div[@class='text-danger']");

    private final By warningPrivacyPolicy = By.xpath("//div[@class='alert alert-danger alert-dismissible']");

    public AccountRegistrationPage setFirstName(String fname) {
        type(txtFirstname, fname, "Ô First Name");
        return this;
    }

    public AccountRegistrationPage setLastName(String lname) {
        type(txtLastname, lname, "Ô Last Name");
        return this;
    }

    public AccountRegistrationPage setEmail(String email) {
        type(txtEmail, email, "Ô Email");
        return this;
    }

    public AccountRegistrationPage setTelephone(String tel) {
        type(txtTelephone, tel, "Ô Telephone");
        return this;
    }

    public AccountRegistrationPage setPassword(String pwd) {
        type(txtPassword, pwd, "Ô Password");
        return this;
    }

    public AccountRegistrationPage setConfirmPassword(String pwd) {
        type(txtConfirmPassword, pwd, "Ô ConfirmPassword");
        return this;
    }

    public AccountRegistrationPage setRadio(boolean value) {
        if(value){
            click(radioYes, "Lựa chọn Yes trong NewsLetter");
            return this;
        }
        else{
            click(radioNo, "Lựa chọn No trong NewsLetter");
            return this;
        }
    }

    public AccountRegistrationPage setPrivacyPolicy() {
        click(chkbPolicy, "Ô check Privacy Policy");
        return this;
    }

    public String displayWarningFirstName(){
        return getText(warningFirstName, "Cảnh báo định dạng ô First Name");
    }

    public String displayWarningLastName(){
        return getText(warningLastName, "Cảnh báo định dạng ô Last Name");
    }

    public String displayWarningEmail(){
        return getText(warningEmail, "Cảnh báo định dạng ô E-mail");
    }

    public String displayWarningTelephone(){
        return getText(warningTelephone, "Cảnh báo định dạng ô Telephone");
    }

    public String displayWarningPassword(){
        return getText(warningPassword, "Cảnh báo định dạng ô Password");
    }

    public String displayWarningPasswordConfirm(){
        return getText(warningPasswordConfirm, "Cảnh báo định dạng ô Password Confirm");
    }

    public boolean isPhoneErrorDisplayed() {
        return driver.findElements(txtTelephone).size() > 0;
    }

    public String displayWarningPrivacyPolicy(){
        return getText(warningPrivacyPolicy, "Cảnh báo định dạng ô Privacy Policy");
    }

    public AccountSuccessPage fillRegistrationFormByKeyboard(RegisterData data){
        tabUntilElementFound("firstname", 30, "Trường First Name");
        sendKeysToActiveElement("Trường First Name", data.getFirstName());
        tabUntilElementFound("lastname", 3, "Trường Last Name");
        sendKeysToActiveElement("Trường Last Name", data.getLastName());
        tabUntilElementFound("email", 3, "Trường Email");
        sendKeysToActiveElement("Trường Email", data.getEmail());
        tabUntilElementFound("telephone", 3, "Trường Telephone");
        sendKeysToActiveElement("Trường Telephone", data.getPhone());
        tabUntilElementFound("password", 3, "Trường Password");
        sendKeysToActiveElement("Trường Password", data.getPassword());
        tabUntilElementFound("confirm", 3, "Trường Confirm Password");
        sendKeysToActiveElement("Trường Confirm Password", data.getConfirmPassword());
        tabUntilElementFound("newsletter", 3, "Trường Newsletter");
        pressSpace("Newsletter");
        tabUntilElementFound("agree", 3, "Trường Privacy Policy");
        pressSpace("Privacy Policy");
        tabUntilElementFound("Continue", 3, "Nút Continue");
        pressEnter("Nút Continue");
        return new AccountSuccessPage(driver);
    }

    public AccountRegistrationPage fillRegisterForm(RegisterData data){
        setFirstName(data.getFirstName());
        setLastName(data.getLastName());
        setEmail(data.getEmail());
        setTelephone(data.getPhone());
        setPassword(data.getPassword());
        setConfirmPassword(data.getConfirmPassword());
        setRadio(data.isNewsletter());
        if (data.isPrivacyPolicy()){
            setPrivacyPolicy();
        }
        return this;
    }

    public AccountSuccessPage clickContinueSuccess() {
        //sol1
        click(btnContinue, "Nút Continue");
        return new AccountSuccessPage(driver);
    }

    public AccountRegistrationPage clickContinueFail() {
        //sol1
        click(btnContinue, "Nút Continue");
        return new AccountRegistrationPage(driver);
    }
}
