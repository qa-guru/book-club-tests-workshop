package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static tests.TestData.baseUrl;

public class RegistrationPage extends BasePage {
    private String pageUrl = "signup";

    private SelenideElement
            registerForm = $("[data-testid=signup-form]"),
            userNameInput = $("[data-testid=username-input]"),
            passwordInput = $("[data-testid=password-input]"),
            confirmPasswordInput = $("[data-testid=confirm-password-input]"),
            signupButton = $("[data-testid=signup-button]"),
            errorMessage = $("[data-testid=error-message]");

    public RegistrationPage openPage() {
        open(pageUrl);
        checkRegistrationPageIsOpened();

        return this;
    }

    public RegistrationPage checkRegistrationPageIsOpened() {
        webdriver().shouldHave(url(baseUrl + pageUrl));
        registerForm.shouldBe(visible);

        return this;
    }

    public RegistrationPage typeUserName(String userName) {
        userNameInput.setValue(userName);

        return this;
    }

    public RegistrationPage typePassword(String password) {
        passwordInput.setValue(password);

        return this;
    }

    public RegistrationPage confirmPassword(String password) {
        confirmPasswordInput.setValue(password);

        return this;
    }

    public MainPage submitForm() {
        signupButton.click();

        return new MainPage();
    }

    public MainPage register(String userName, String password) {
        return typeUserName(userName)
                .typePassword(password)
                .confirmPassword(password)
                .submitForm();
    }

    public RegistrationPage checkErrorMessage(String message) {
        errorMessage.shouldHave(text(message));

        return this;
    }
}
