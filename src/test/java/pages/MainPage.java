package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private final SelenideElement menu = $(".mira-vertical-portal-menu");

    public boolean isMenuVisible() {
        return menu.shouldBe(Condition.visible, Duration.ofSeconds(10)).isDisplayed();
    }
}