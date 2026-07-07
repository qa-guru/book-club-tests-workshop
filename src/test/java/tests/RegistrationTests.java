package tests;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static tests.TestData.*;


public class RegistrationTests extends TestBase {

    @Test
    public void successfulRegistration() {
        String randomUserName = userName + System.currentTimeMillis();

        registrationPage.openPage()
                .register(randomUserName, password)
                .checkMainPageIsOpened()
                .header.checkProfileLinkText(profileLabelText);
    }

    // todo implement more tests
}
