package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.ResourceBundle;

public class DataProviders {
    private final ResourceBundle rb = TestDataFactory.rb;
    //DataProvider 1
    @DataProvider(name="NewsletterData")
    public Boolean[][] setData(){
        Boolean data[][] = {{true}, {false}};
        return data;
    }

    //DataProvider 2
    @DataProvider(name = "emailValidationData")
    public Object[][] emailValidationData() {
        return new Object[][] {
                {"TC_RF_010_INVALID_FORMAT_MISSING_DOMAIN", "abc@", "E-Mail Address does not appear to be valid!"},

                {"TC_RF_010_EMPTY_EMAIL", "", "E-Mail Address does not appear to be valid!"},

                {"TC_RF_010_MISSING_AT_SIGN", "hoanngoc.gmail.com", "E-Mail Address does not appear to be valid!"},

                {"TC_RF_010_EMAIL_WITH_SPACE", "hoan ngoc@gmail.com", "E-Mail Address does not appear to be valid!"},

                {"TC_RF_010_MISSING_DOT_COM", "hoanngoc@gmail", "E-Mail Address does not appear to be valid!"},

                {"TC_RF_010_EMAIL_TOO_LONG", "thisisaverylongemailaddressexceedingthelimitofopencartvalidationatthismoment@gmail.com", "E-Mail Address does not appear to be valid!"}
        };
    }

    //DataProvider 3
    @DataProvider(name = "phoneValidationData")
    public Object[][] phoneValidationData() {
        return new Object[][] {
                { "TC_RF_011_TOO_SHORT", "01", "Telephone must be between 3 and 32 characters!" },

                { "TC_RF_011_TOO_LONG", "0123456789012345678901234567890123", "Telephone must be between 3 and 32 characters!" },

                { "TC_RF_011_CONTAIN_LETTERS", "0987abc123", "Telephone is invalid!" },

                { "TC_RF_011_EMPTY_PHONE", "", "Telephone must be between 3 and 32 characters!" },

                { "TC_RF_011_SPECIAL_CHARS", "@#$%^&*", "Telephone is invalid!" }
        };
    }

    //DataProvider 4
    @DataProvider(name = "loginValidationData")
    public Object[][] loginValidationData(){
        return new Object[][] {
                {"TC_LF_002_LoginWithInvalidCredentials", "wrong_email@gmail.com", "wrong_password", "Warning: No match for E-Mail Address and/or Password."},
                {"TC_LF_004_LoginWithValidEmailInvalidPassword", rb.getString("email"), "wrong_password", "Warning: No match for E-Mail Address and/or Password."},
                {"TC_LF_003_LoginWithInvalidEmailValidPassword", "wrong_email@gmail.com", rb.getString("password"), "Warning: No match for E-Mail Address and/or Password."},
                {"TC_LF_005_LoginWithoutCredentials", "", "", "Warning: No match for E-Mail Address and/or Password."}
        };
    }
}
