package pages.components;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class HeaderComponent {
    private SelenideElement
            profileLink = $("[data-testid=profile-link]");


    public void checkProfileLinkText(String linkText) {
        profileLink.shouldHave(text(linkText));
    }
}
