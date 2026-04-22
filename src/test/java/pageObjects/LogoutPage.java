package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage extends BasePage{
    public LogoutPage(WebDriver driver){
        super(driver);
    }

    private final By btnContinue = By.xpath("//a[normalize-space()='Continue']");

    public HomePage clickBtnContinue(){
        click(btnContinue, "Nút Continue (trang Logout)");
        return new HomePage(driver);
    }
}
