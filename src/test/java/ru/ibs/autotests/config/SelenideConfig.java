package ru.ibs.autotests.config;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.selenide.AllureSelenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import org.junit.jupiter.api.BeforeAll;


//Конфигурация для Selenide и Allure

public class SelenideConfig {

    public static final String BASE_URL = "http://localhost:8080";

    @BeforeAll
    public static void setupSelenide() {
        System.setProperty("webdriver.allowXPathStartingWithSlash", "true");
        Configuration.baseUrl = BASE_URL;
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 4000;
        Configuration.pageLoadTimeout = 8000;
        Configuration.screenshots = true;
        Configuration.savePageSource = true;
        Configuration.headless = false;
        
        // Настройка Allure
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }


}
