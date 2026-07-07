package pages;

import com.codeborne.selenide.SelenideElement;
import pages.components.HeaderComponent;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.url;
import static tests.TestData.baseUrl;

public class MainPage extends BasePage {
    private String pageUrl = "";

    private SelenideElement clubsPageContainer = $(".clubs-page");

    public void openPage() {
        open(pageUrl);
        checkPageIsOpened();
    }

    public void checkPageIsOpened() {
        webdriver().shouldHave(url(baseUrl));
        clubsPageContainer.shouldBe(visible);
    }
}
