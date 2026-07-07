package tests;

import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.MainPage;
import pages.components.HeaderComponent;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;


public class LoginTests extends TestBase {

    @Test
    public void successfulAuthorization() {
        loginPage.openPage();

        loginPage.typeUserName("user-workshop");
        loginPage.typePassword("user-pass");
        loginPage.submitForm();

        mainPage.checkPageIsOpened();
        mainPage.header.checkProfileLinkText("Профиль");
    }

    @Test
    public void successfulAuthorizationWithPressEnter() {
        open("/signin");

        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldHave(text("Welcome, user1!"));
    }

    @Test
    public void wrongCredentialsAuthorization() {
        loginPage.openPage();

        loginPage.typeUserName("user-workshop");
        loginPage.typePassword("wrong-password");
        loginPage.submitForm();

        loginPage.checkErrorMessage("Ты не пройдешь!");
    }
}
