package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class LoginPage extends BasePage {
    private String pageUrl = "signin";

    private SelenideElement
            loginForm = $("[data-testid=login-form]"),
            userNameInput = $("[data-testid=username-input]"),
            passwordNameInput = $("[data-testid=password-input]"),
            submitButton = $("[data-testid=submit-button]"),
            errorMessage = $("[data-testid=error-message]");

    public void openPage() {
        open(pageUrl);
        checkPageIsOpened();
    }

    public void checkPageIsOpened() {
        loginForm.shouldBe(visible);
    }

    public void typeUserName(String userName) {
        userNameInput.setValue(userName);
    }

    public void typePassword(String password) {
        passwordNameInput.setValue(password);
    }

    public void submitForm() {
        submitButton.click();
    }

    public void checkErrorMessage(String message) {
        errorMessage.shouldHave(text(message));
    }
}
