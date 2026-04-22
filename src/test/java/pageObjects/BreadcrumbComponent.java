package pageObjects;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ResourceBundle;

public class BreadcrumbComponent{
    private WebDriver driver;
    private WebDriverWait wait;
    private Logger logger;

    public BreadcrumbComponent(WebDriver driver) {
        this.driver = driver;
        this.logger = LogManager.getLogger(this.getClass());
        ResourceBundle rb = ResourceBundle.getBundle("config");
        int waitTime = Integer.parseInt(rb.getString("explicit_wait"));

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
    }

    public CategoryPage clickBreadcrumb(String linkText) {
        By breadcrumbXPath = By.xpath("//ul[@class='nav navbar-nav']//a[contains(text(),'" + linkText + "')]");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(breadcrumbXPath)).click();
            logger.info("Thành công: Đã click vào [" + linkText + "]");
            return new CategoryPage(driver);
        } catch (Exception e) {
            logger.error("Lỗi: Không thể click vào [" + linkText + "]. Chi tiết: " + e);
            throw new RuntimeException("Test dừng do không thể tương tác với: " + linkText, e);
        }
    }
}
