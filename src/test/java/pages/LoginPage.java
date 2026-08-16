package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class LoginPage {

    private final SelenideElement userInput = $("input[name='user']");
    private final SelenideElement passwordInput = $("input[name='password']");
    private final SelenideElement loginButton = $("button[type='submit']");

    public void open() {
        Selenide.open("https://qa.copy.mirapolis.ru/mira/");
    }

    public void login(String username, String password) {
        userInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();
    }

    public String getErrorMessage() {
        return Selenide.switchTo().alert().getText();
    }

    public void acceptAlert() {
        Selenide.switchTo().alert().accept();
    }

    public void clearFields() {
        userInput.clear();
        passwordInput.clear();
    }
}