package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static tests.TestData.baseUrl;

public class MainPage extends BasePage {
    private String pageUrl = "";

    private SelenideElement clubsPageContainer = $(".clubs-page");

    public MainPage openPage() {
        open(pageUrl);
        checkMainPageIsOpened();

        return this;
    }

    public MainPage checkMainPageIsOpened() {
        webdriver().shouldHave(url(baseUrl));
        clubsPageContainer.shouldBe(visible);

        return this;
    }
}
