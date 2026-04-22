package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderSuccessPage extends BasePage{
    public OrderSuccessPage(WebDriver driver){
        super(driver);
    }

    private final By titlePage = By.xpath("//h1[normalize-space()='Your order has been placed!']");

    public boolean checkoutSuccess(){
        return isElementDisplayed(titlePage, "Đặt hàng thành công");
    }
}
