package tests;

import org.junit.jupiter.api.Test;
import pages.LoginPage;
import pages.MainPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private final LoginPage login = new LoginPage();

    @Test
    void successfulLogin() {
        login.open();
        login.login("fominaelena", "1P73BP4Z");

        MainPage main = new MainPage();
        assertTrue(main.isMenuVisible(), "Меню не отображается — вход не выполнен");
    }

    @Test
    void invalidPassword() {
        login.open();
        login.login("fominaelena", "wrongPassword");
        assertTrue(login.getErrorMessage().contains("Неверные данные"));
        login.acceptAlert();
    }

    @Test
    void emptyLogin() {
        login.open();
        login.login("", "1P73BP4Z");

        assertTrue(login.getErrorMessage().contains("Неверные данные"));
    }

    @Test
    void emptyPassword() {
        login.open();
        login.login("fominaelena", "");

        assertTrue(login.getErrorMessage().contains("Неверные данные"));
    }

    @Test
    void invalidLogin() {
        login.open();
        login.login("nonExistentUser", "1P73BP4Z");

        assertTrue(login.getErrorMessage().contains("Неверные данные"));
    }
}