package tests;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class TextBoxTests {

    @BeforeAll
    static void beforeAll() {
        // ЯВНО указываем Firefox и отключаем Chrome
        Configuration.browser = "firefox";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 20000;

        // Дополнительные настройки для Firefox
        Configuration.headless = false; // Сначала запустим в видимом режиме
        Configuration.pageLoadStrategy = "eager";
        Configuration.holdBrowserOpen = true;
    }

    @Test
    void fillFormTest() {
        System.out.println("Запуск теста с Firefox...");

        open("https://demoqa.com/text-box");
        System.out.println("Страница загружена");

        $("#userName").setValue("Alex");
        $("#userEmail").setValue("alex@egorov.com");
        $("#currentAddress").setValue("Some street 1");
        $("#permanentAddress").setValue("Another street 1");
        $("#submit").click();

        $("#output").shouldHave(
                text("Alex"),
                text("alex@egorov.com"),
                text("Some street 1"),
                text("Another street 1")
        );

        System.out.println("Тест успешно завершен!");
    }
}