package ru.ibs.autotests.pages;

import io.qameta.allure.Step;

public abstract class BasePage {

    //  Задержка выполнения
    protected void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Обновление страницы
    @Step("Обновление страницы")
    public void refreshPage() {
        com.codeborne.selenide.Selenide.refresh();
    }
};

