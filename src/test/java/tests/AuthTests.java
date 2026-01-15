package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

@Epic("Авторизация")
@Feature("Логин")
public class AuthTests {

    @Story("Авторизация с валидными кредами в ЛК MKB")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("allure8")
    @Description("Проверка успешной авторизации с корректным логином и паролем")
    @Test
    void mkbLoginTest() {
        Allure.step("Открыть главную страницу личного кабинета MKB");
        Allure.step("Заполнить логин и пароль на форме авторизации");
        Allure.step("Нажать кнопку входа и проверить успешную авторизацию");
        Allure.step("Проверить данные пользователя");
    }

    @Story("Авторизация с невалидными кредами в ЛК MKB")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("allure8")
    @Description("Проверка неуспешной авторизации с корректным логином и паролем")
    @Test
    void mkbLoginTestFail() {
        Allure.step("Открыть главную страницу личного кабинета MKB");
        Allure.step("Заполнить логин и пароль на форме авторизации - невалидные данные");
        Allure.step("Нажать кнопку входа и проверить вывод ошибки");
        Allure.step("Проверить такст ошибки и доступность кнопки восстановления пароля");
    }
}