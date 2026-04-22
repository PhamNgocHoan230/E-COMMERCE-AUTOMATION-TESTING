package utilities;

import com.github.javafaker.Faker;
import models.CheckoutData;
import models.RegisterData;

import java.util.ResourceBundle;

public class TestDataFactory {
    public static final Faker faker = new Faker();
    public static final ResourceBundle rb;

    static {
        try {
            rb = ResourceBundle.getBundle("config");
            System.out.println("INFO: Đã nạp file cấu hình thành công.");
        } catch (Exception e) {
            throw new RuntimeException("CRITICAL: File config.properties bị thiếu hoặc lỗi!");
        }
    }

    public static RegisterData validData() {
        String password = faker.internet().password(6, 10);
        return RegisterData.builder()
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .email(faker.internet().emailAddress())
                .phone(faker.phoneNumber().cellPhone())
                .password(password)
                .confirmPassword(password)
                .newsletter(true)
                .privacyPolicy(true)
                .build();
    }

    public static CheckoutData checkoutData() {
        return CheckoutData.builder()
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .company(faker.company().name())
                .address1("Minh Khai - Bắc Từ Liêm - Hà Nội - Việt Nam")
                .address2("Minh Khai - Bắc Từ Liêm - Hà Nội - Việt Nam")
                .city("Hà Nội")
                .postCode(faker.number().digits(6))
                .country("Viet Nam")
                .region_state("Ha Noi")
                .build();
    }

    public static String getExistingEmail() {
        return rb.getString("email");
    }
}