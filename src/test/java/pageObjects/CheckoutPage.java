package pageObjects;

import models.CheckoutData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class CheckoutPage extends BasePage{
    public CheckoutPage(WebDriver driver){
        super(driver);
    }

    private final By titleCheckout = By.xpath("//h1[normalize-space()='Checkout']");

    private final By radioBilling = By.xpath("//input[@name='payment_address' and @value='existing']");

    private final By selectBilling = By.xpath("//div[@id='payment-existing']//select[@name='address_id']");

    private final By btnContinueBilling = By.xpath("//input[@id='button-payment-address']");

    private final By radioDeliveryDetail = By.xpath("//input[@name='shipping_address' and @value='existing']");

    private final By selectDeliveryDetail = By.xpath("//div[@id='shipping-existing']//select[@name='address_id']");

    private final By btnContinueDeliveryDetail = By.xpath("//input[@id='button-shipping-address']");

    private final By radioDeliveryMethod = By.xpath("//input[@name='shipping_method']");

    private final By btnContinueDeliveryMethod = By.xpath("//input[@id='button-shipping-method']");

    private final By radioPaymentMethod = By.xpath("//input[@name='payment_method']");

    private final By btnContinuePaymentMethod = By.xpath("//input[@id='button-payment-method']");

    private final By selectTermsAndConditions = By.xpath("//input[@name='agree']");

    private final By btnConfirmOrder = By.xpath("//input[@id='button-confirm']");

    private final By columsTable = By.xpath("//div[@class='table-responsive']//thead//td");

    private final By rowBodyTable = By.xpath("//div[@class='table-responsive']//tbody//tr");

    private final By xpathSubTotal = By.xpath("//div[@class='table-responsive']//table//tfoot//tr[1]//td[2]");

    private final By flatShippingRate = By.xpath("//div[@class='table-responsive']//table//tfoot//tr[2]//td[2]");

    private final By xpathTotal = By.xpath("//div[@class='table-responsive']//table//tfoot//tr[3]//td[2]");

    private final By newAddressBilling = By.cssSelector("input[value='new'][name='payment_address']");

    private final By firstNameBilling = By.xpath("//input[@id='input-payment-firstname']");

    private final By lastNameBilling = By.xpath("//input[@id='input-payment-lastname']");

    private final By companyBilling = By.xpath("//input[@id='input-payment-company']");

    private final By address1Billing = By.xpath("//input[@id='input-payment-address-1']");

    private final By address2Billing = By.xpath("//input[@id='input-payment-address-2']");

    private final By cityBilling = By.xpath("//input[@id='input-payment-city']");

    private final By postCodeBilling = By.xpath("//input[@id='input-payment-postcode']");

    private final By newAddressDelivery = By.xpath("input[value='new'][name='shipping_address']");

    private final By countryBilling = By.xpath("//select[@id='input-payment-country']");

    private final By regionStateBilling = By.xpath("//select[@id='input-payment-zone']");

    private final By firstNameDelivery = By.xpath("//input[@id='input-shipping-firstname']");

    private final By lastNameDelivery = By.xpath("//input[@id='input-shipping-lastname']");

    private final By companyDelivery = By.xpath("//input[@id='input-shipping-company']");

    private final By address1Delivery = By.xpath("//input[@id='input-shipping-address-1']");

    private final By address2Delivery = By.xpath("//input[@id='input-shipping-address-2']");

    private final By cityDelivery = By.xpath("//input[@id='input-shipping-city']");

    private final By postCodeDelivery = By.xpath("//input[@id='input-shipping-postcode']");

    private final By countryDelivery = By.xpath("//select[@id='input-shipping-country']");

    private final By regionStateDelivery = By.xpath("//select[@id='input-shipping-zone']");

    private final By txtEmail = By.xpath("//input[@id='input-email']");

    private final By txtPassword = By.xpath("//input[@id='input-password']");

    private final By btnLogin = By.xpath("//input[@id='button-login']");

    private final By msgValidationFirstNameBilling = By.xpath("//input[@name='firstname']//following-sibling::div[@class='text-danger']");

    private final By msgValidationLastNameBilling = By.xpath("//input[@name='lastname']//following-sibling::div[@class='text-danger']");

    private final By msgValidationAddress1Billing = By.xpath("//input[@name='address_1']//following-sibling::div[@class='text-danger']");

    private final By msgValidationCityBilling = By.xpath("//input[@name='city']//following-sibling::div[@class='text-danger']");

    private final By msgValidationPostCodeBilling = By.xpath("//input[@name='postcode']//following-sibling::div[@class='text-danger']");

    private final By msgValidationRegionStateBilling = By.xpath("//select[@id='input-payment-zone']//following-sibling::div[@class='text-danger']");

    public boolean checkCheckoutPageDisplay(){
        return isElementDisplayed(titleCheckout, "Tiêu đề trang checkout");
    }

    public boolean isCheckoutURLCorrect(){
        try {
            return wait.until(ExpectedConditions.urlContains("/checkout"));
        } catch (Exception e) {
            throw new RuntimeException("Lỗi do URL hiện tại không chứa '/checkout'", e);
        }
    }

    public boolean isSelectedRadioBilling(){
        return isElementSelected(radioBilling, "I want to use an existing address (Billing)");
    }

    public String getBilling(){
        return getText(selectBilling, "Địa chỉ đã tồn tại (Billing)");
    }

    public CheckoutPage clickBtnContinueBilling(){
        click(btnContinueBilling, "Nút continue (Billing)");
        return this;
    }

    public boolean isSelectedRadioDeliveryDetail(){
        return isElementSelected(radioDeliveryDetail, "I want to use an existing address (Delivery Detail)");
    }

    public String getDeliveryDetail(){
        return getText(selectDeliveryDetail, "Địa chỉ đã tồn tại (Delivery Detail)");
    }

    public CheckoutPage clickBtnContinueDeliveryDetail(){
        click(btnContinueDeliveryDetail, "Nút continue (Delivery Detail)");
        return this;
    }

    public boolean isSelectedRadioDeliveryMethod(){
        return isElementSelected(radioDeliveryMethod, "I want to use an existing address (Delivery Method)");
    }

    public CheckoutPage clickBtnContinueDeliveryMethod(){
        click(btnContinueDeliveryMethod, "Nút continue (Delivery Method)");
        return this;
    }

    public boolean isSelectedRadioPaymentMethod(){
        return isElementSelected(radioPaymentMethod, "Cash On Delivery (Payment Method)");
    }

    public CheckoutPage selectTermsAndConditions(){
        click(selectTermsAndConditions, "Agree Terms And Conditions");
        return this;
    }

    public CheckoutPage clickBtnContinuePaymentMethod(){
        click(btnContinuePaymentMethod, "Nút Continue (Payment Method)");
        return this;
    }

    public CheckoutPage clickBtnConfirmOrderBeforeCloseAlert(){
        click(btnConfirmOrder, "Nút Confirm Order sau khi đóng Alert");
        return this;
    }

    public OrderSuccessPage clickBtnConfirmOrderAfterCloseAlert(){
        click(btnConfirmOrder, "Nút Confirm Order sau khi đóng Alert");
        return new OrderSuccessPage(driver);
    }

    public boolean verifyTotalPrice(List<List<Object>> list){
        double subTotal = 0;
        boolean flag = true;
        for(int i = 0; i < list.size(); i++){
            List<Object> subList = list.get(i);
            subTotal += Double.parseDouble(subList.get(subList.size() - 1).toString().substring(1));
        }
        double currentSubTotal = Double.parseDouble(getText(xpathSubTotal, "Sub-Total").substring(1).replace(",", ""));
        if(currentSubTotal != subTotal){
            flag = false;
        }
        double flatShippingValue = Double.parseDouble(getText(flatShippingRate, "Flat Shipping Rate").substring(1).replace(",", ""));
        double curentTotal = Double.parseDouble(getText(xpathTotal, "Total").substring(1).replace(",", ""));
        double expectTotal = subTotal + flatShippingValue;
        if(Math.abs(curentTotal - expectTotal) > 0.01){
            flag = false;
        }
        return flag;
    }

    public List<List<Object>> getInformationProduct(){
        int numberOfColums = getElements(columsTable).size();
        int numberOfRows = getElements(rowBodyTable).size();

        List<List<Object>> listValues = new ArrayList<>();
        for(int i = 1; i <= numberOfRows; i++){
            List<Object> subList = new ArrayList<>();
            for(int j = 1; j <= numberOfColums; j++){
                By xpathEle = By.xpath("//div[@class='table-responsive']//tbody//td[" + j + "]");
                subList.add(getText(xpathEle, "Hàng " + i + " Cột " + j).replace(",", ""));
            }
            listValues.add(subList);
        }
        return listValues;
    }

    public boolean compareConfirmOrder(List<List<Object>> listShoppingCart, List<List<Object>> listCheckout){
        return listShoppingCart.equals(listCheckout);
    }

    public CheckoutPage closeAlert(){
        try{
            wait.until(ExpectedConditions.alertIsPresent()).accept();
            logger.info("Thành công: Đã đóng cảnh báo trong trang checkout");
            return this;
        }catch (Exception e){
            logger.error("Lỗi: Không thể đóng cảnh báo trong trang checkout. Chi tiết: " + e);
            throw new RuntimeException("Test dừng do không thể đóng cảnh báo trong trang checkout", e);
        }
    }

    public CheckoutPage fillBillingForm(CheckoutData data) {
        click(newAddressBilling, "I want to use a new address (Billing)");
        type(firstNameBilling, data.getFirstName(), "First Name (Billing)");
        type(lastNameBilling, data.getLastName(), "Last Name (Billing)");
        type(companyBilling, data.getCompany(), "Company (Billing)");
        type(address1Billing, data.getAddress1(), "Address 1 (Billing)");
        type(address2Billing, data.getAddress2(), "Address 2 (Billing)");
        type(cityBilling, data.getCity(), "City (Billing)");
        type(postCodeBilling, data.getPostCode(), "Post Code (Billing)");
        WebElement selectCountryBilling = getElement(countryBilling, "Country (Billing)");

        Select selectCountry = new Select(selectCountryBilling);
        selectCountry.selectByVisibleText(data.getCountry());

        wait.until(d -> {
            WebElement regionEle = d.findElement(regionStateBilling);
            Select selectRegion = new Select(regionEle);
            return selectRegion.getOptions().size() > 1;
        });
        WebElement selectRegionStateBilling = getElement(regionStateBilling, "Region / State (Billing)");
        Select selectRegionState = new Select(selectRegionStateBilling);
        selectRegionState.selectByVisibleText(data.getRegion_state());

        return this;
    }

    public CheckoutPage fillDeliveryForm(CheckoutData data){
        click(newAddressDelivery, "I want to use a new address (Delivery)");
        type(firstNameDelivery, data.getFirstName(), "First Name (Delivery)");
        type(lastNameDelivery, data.getLastName(), "Last Name (Delivery)");
        type(companyDelivery, data.getCompany(), "Company (Delivery)");
        type(address1Delivery, data.getAddress1(), "Address 1 (Delivery)");
        type(address2Delivery, data.getAddress2(), "Address 2 (Delivery)");
        type(cityDelivery, data.getCity(), "City (Delivery)");
        type(postCodeDelivery, data.getPostCode(), "Post Code (Delivery)");
        WebElement selectCountryDelivery = getElement(countryDelivery, "Country (Delivery)");

        Select selectCountry = new Select(selectCountryDelivery);
        selectCountry.selectByVisibleText(data.getCountry());

        wait.until(d -> {
            WebElement regionEle = d.findElement(regionStateDelivery);
            Select selectRegion = new Select(regionEle);
            return selectRegion.getOptions().size() > 1;
        });
        WebElement selectRegionStateDelivery = getElement(regionStateDelivery, "Region / State (Delivery)");
        Select selectRegionState = new Select(selectRegionStateDelivery);
        selectRegionState.selectByVisibleText(data.getRegion_state());
        return this;
    }

    public CheckoutPage login(String email, String password){
        type(txtEmail, email, "Trường Email đăng nhập");
        type(txtPassword, password, "Trường Password đăng nhập");
        click(btnLogin, "Nút Login");
        return this;
    }

    public CheckoutPage clickRadioBillingNewAddress(){
        click(newAddressBilling, "Thêm mới địa chỉ");
        return this;
    }

    public String getWarningFirstNameBilling(){
        return getText(msgValidationFirstNameBilling, "Cảnh báo trường First Name");
    }

    public String getWarningLastNameBilling(){
        return getText(msgValidationLastNameBilling, "Cảnh báo trường Last Name");
    }

    public String getWarningAddress1Billing(){
        return getText(msgValidationAddress1Billing, "Cảnh báo trường Address 1");
    }

    public String getWarningCityBilling(){
        return getText(msgValidationCityBilling, "Cảnh báo trường City");
    }

    public String getWarningPostCodeBilling(){
        return getText(msgValidationPostCodeBilling, "Cảnh báo trường Post Code");
    }

    public String getWarningRegionStateBilling(){
        return getText(msgValidationRegionStateBilling, "Cảnh báo trường Region / State");
    }

    public String getPlacehoderFirstNameBilling(){
        return getAttribute(firstNameBilling, "Trường First Name", "placeholder");
    }

    public String getPlacehoderLastNameBilling(){
        return getAttribute(lastNameBilling, "Trường Last Name", "placeholder");
    }

    public String getPlacehoderCompanyBilling(){
        return getAttribute(companyBilling, "Trường Company", "placeholder");
    }

    public String getPlacehoderAddress1Billing(){
        return getAttribute(address1Billing, "Trường Address 1", "placeholder");
    }

    public String getPlacehoderAddress2Billing(){
        return getAttribute(address2Billing, "Trường Address 2", "placeholder");
    }

    public String getPlacehoderCityBilling(){
        return getAttribute(cityBilling, "Trường City", "placeholder");
    }

    public String getPlacehoderPostcodeBilling(){
        return getAttribute(postCodeBilling, "Trường Postcode", "placeholder");
    }
}

