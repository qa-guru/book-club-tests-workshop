package tests;

import org.junit.jupiter.api.Test;

import static tests.TestData.*;


public class LoginTests extends TestBase {

    @Test
    public void successfulAuthorization() {
        loginPage.openPage()
                .login(userName, password)
                .checkMainPageIsOpened()
                .header.checkProfileLinkText(profileLabelText);
    }

    @Test
    public void wrongCredentialsAuthorization() {
        loginPage.openPage()
                .login(userName, wrongPassword);
        loginPage.checkLoginPageIsOpened()
                .checkErrorMessage(wrongCredentialsErrorMessage);
    }
}
