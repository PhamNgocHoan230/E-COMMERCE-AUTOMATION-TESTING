package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCartPage extends BasePage{
    public ShoppingCartPage(WebDriver driver){
        super(driver);
    }

    private final By productName = By.xpath("//div[@class='table-responsive']//tbody//td[@class='text-left']//a");

    private final By btnCheckout = By.xpath("//a[@class='btn btn-primary']");

    private final By columsTable = By.xpath("//div[@class='table-responsive']//thead//td");

    private final By rowBodyTable = By.xpath("//div[@class='table-responsive']//tbody//tr");

    private final By msgEmptyShoppingCart = By.xpath("//div[@id='content']//p[contains(text(),'Your shopping cart is empty!')]");

    public boolean checkProductIsDisplay(String product){
        return isElementInListByText(productName, product);
    }

    public CheckoutPage clickBtnCheckout(){
        click(btnCheckout, "Nút Checkout");
        return new CheckoutPage(driver);
    }

    public boolean checkTotalPriceInLastColum(){
        int numberOfRows = getElements(rowBodyTable).size();

        for(int i = 1; i <= numberOfRows; i++){
            By xpathQuantity = By.xpath("//div[@class='table-responsive']//tbody//tr[" + i + "]//td[4]//input");
            By xpathUnitPrice = By.xpath("//div[@class='table-responsive']//tbody//tr[" + i + "]//td[5]");
            By xpathTotalColum = By.xpath("//div[@class='table-responsive']//tbody//tr[" + i + "]//td[6]");

            double quantity = Double.parseDouble(getAttribute(xpathQuantity, "Số lượng", "value"));
            double price = Double.parseDouble(getText(xpathUnitPrice, "Giá 1 sản phẩm").substring(1).replace(",", ""));
            double curentTotal = Double.parseDouble(getText(xpathTotalColum, "Tổng tiền sản phẩm").substring(1).replace(",", ""));
            double expectTotal = quantity * price;
            if(Math.abs(curentTotal - expectTotal) > 0.01){
                return false;
            }
        }
        return true;
    }

    public List<List<Object>> getInformationProduct(){
        int numberOfColums = getElements(columsTable).size();
        int numberOfRows = getElements(rowBodyTable).size();

        List<List<Object>> listValues = new ArrayList<>();
        for(int i = 1; i <= numberOfRows; i++){
            List<Object> subList = new ArrayList<>();
            for(int j = 2; j <= numberOfColums; j++){
                if(j == 4){
                    By xpathEle = By.xpath("//div[@class='table-responsive']//tbody//tr[" + i + "]//td[4]//input");
                    subList.add(getAttribute(xpathEle, "Hàng " + i + " Cột " + j, "value"));
                }
                else{
                    By xpathEle = By.xpath("//div[@class='table-responsive']//tbody//tr[" + i + "]//td[" + j + "]");
                    subList.add(getText(xpathEle, "Hàng " + i + " Cột " + j).replace(",", ""));
                }
            }
            listValues.add(subList);
        }
        return listValues;
    }

    public boolean checkMsgEmptyShoppingCart(){
        return isElementDisplayed(msgEmptyShoppingCart, "Thông báo giỏ hàng trống");
    }
}
