package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static tests.TestData.baseUrl;

public class LoginPage extends BasePage {
    private String pageUrl = "signin";

    private SelenideElement
            loginForm = $("[data-testid=login-form]"),
            userNameInput = $("[data-testid=username-input]"),
            passwordNameInput = $("[data-testid=password-input]"),
            submitButton = $("[data-testid=submit-button]"),
            errorMessage = $("[data-testid=error-message]");

    public LoginPage openPage() {
        open(pageUrl);
        checkLoginPageIsOpened();

        return this;
    }

    public LoginPage checkLoginPageIsOpened() {
        webdriver().shouldHave(url(baseUrl + pageUrl));
        loginForm.shouldBe(visible);

        return this;
    }

    public LoginPage typeUserName(String userName) {
        userNameInput.setValue(userName);

        return this;
    }

    public LoginPage typePassword(String password) {
        passwordNameInput.setValue(password);

        return this;
    }

    public MainPage submitForm() {
        submitButton.click();

        return new MainPage();
    }

    public MainPage login(String userName, String password) {
        return typeUserName(userName)
                .typePassword(password)
                .submitForm();
    }

    public LoginPage checkErrorMessage(String message) {
        errorMessage.shouldHave(text(message));

        return this;
    }
}
