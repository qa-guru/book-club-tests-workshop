package tests;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;


public class LoginTests extends TestBase {
    @Test
    public void successfulAuthorization() {
        open("/signin");
        $("[data-testid=login-form]").shouldBe(visible);

        $("[data-testid=username-input]").setValue("user-workshop");
        $("[data-testid=password-input]").setValue("user-pass");
        $("[data-testid=submit-button]").click();

        webdriver().shouldNotHave(urlContaining("/signin"));
        $("[data-testid=login-form]").should(disappear);
        $("[data-testid=profile-link]").shouldHave(text("Профиль"));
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
        open("/signin");
        $("[data-testid=login-form]").shouldBe(visible);

        $("[data-testid=username-input]").setValue("user-workshop");
        $("[data-testid=password-input]").setValue("wrong-password");
        $("[data-testid=submit-button]").click();

        webdriver().shouldHave(urlContaining("/signin"));
        $("[data-testid=login-form]").shouldNot(disappear);
        $("[data-testid=error-message]").shouldHave(text("Ты не пройдешь!"));
    }
}
