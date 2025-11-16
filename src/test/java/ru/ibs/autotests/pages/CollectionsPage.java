package ru.ibs.autotests.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CollectionsPage extends BasePage {

    private final SelenideElement navbarBrand = $(CollectionsPageLocators.NAVBAR_BRAND);

    private final SelenideElement mainContent = $(CollectionsPageLocators.MAIN_CONTENT);
    private final SelenideElement pageTitle = $(CollectionsPageLocators.PAGE_TITLE);

    private final SelenideElement countInput = $(CollectionsPageLocators.COUNT_INPUT);

    private final SelenideElement sortCheckbox = $(CollectionsPageLocators.SORT_CHECKBOX);

    private final SelenideElement refreshButton = $(CollectionsPageLocators.REFRESH_BUTTON);

    private final SelenideElement collectionTable = $(CollectionsPageLocators.COLLECTION_TABLE);
    private final SelenideElement tableHeader = $(CollectionsPageLocators.TABLE_HEADER);
    private final ElementsCollection tableRows = $$(CollectionsPageLocators.TABLE_ROW);

    private final SelenideElement loadingIndicator = $(CollectionsPageLocators.LOADING_INDICATOR);

    @Step("Открытие страницы Collections Debug")
    public CollectionsPage openCollections() {
        open("/collections/");
        return this;
    }

    @Step("Проверка загрузки страницы")
    public void verifyPageIsLoaded() {

        navbarBrand.shouldBe(visible);
        mainContent.shouldBe(visible);
        pageTitle.shouldBe(visible);

    }

    @Step("Получение текста бренда")
    public String getBrandName() {
        return navbarBrand.getText();
    }

    @Step("Проверка видимости заголовка страницы")
    public boolean hasPageTitle() {
        return pageTitle.exists();
    }

    @Step("Проверка видимости основного контента")
    public boolean hasMainContent() {
        return mainContent.exists();
    }

    @Step("Установка количества записей: {count}")
    public CollectionsPage setCount(int count) {
        countInput.shouldBe(visible).clear();
        countInput.setValue(String.valueOf(count));
        return this;
    }

    @Step("Получение текущего значения количества записей")
    public int getCountValue() {
        String value = countInput.shouldBe(visible).getValue();
        return value == null || value.isEmpty() ? 0 : Integer.parseInt(value);
    }

    @Step("Проверка включения сортировки")
    public boolean isSortingEnabled() {
        return sortCheckbox.shouldBe(visible).isSelected();
    }

    @Step("Включение сортировки")

    public void enableSorting() {
        if (!sortCheckbox.isSelected()) {
            sortCheckbox.click();
        }

    }

    @Step("Отключение сортировки")
    public void disableSorting() {

        if (sortCheckbox.isSelected()) {
            sortCheckbox.click();
        }

    }

    @Step("Проверка активности кнопки 'Обновить'")
    public boolean isRefreshButtonEnabled() {
        return refreshButton.isEnabled();
    }

    @Step("Нажатие кнопки 'Обновить'")
    public CollectionsPage clickRefresh() {
        refreshButton.shouldBe(visible, enabled).click();
        waitForLoadingComplete();
        return this;
    }

    @Step("Установка {count} записей и обновление")
    public CollectionsPage setCountAndRefresh(int count) {
        return this.setCount(count).clickRefresh();
    }

    @Step("Установка {count} записей, сортировка={sorted}, и обновление")
    public CollectionsPage setCountSortAndRefresh(int count, boolean sorted) {
        setCount(count);

        if (sorted) {
            enableSorting();
        } else {
            disableSorting();
        }
        return clickRefresh();
    }


    @Step("Проверка наличия таблицы")
    public boolean hasTable() {
        return collectionTable.exists();
    }

    @Step("Проверка пустоты таблицы")
    public boolean isTableEmpty() {
        return tableRows.size() == 0;
    }

    @Step("Получение количества строк в таблице")
    public int getTableRowsCount() {
        return tableRows.size();
    }

    @Step("Получение всех номеров из таблицы")
    public List<Integer> getAllIndices() {
        return tableRows.stream()
                .map(row -> {
                    String text = row.find(CollectionsPageLocators.ITEM_INDEX).getText();
                    return Integer.parseInt(text);
                })
                .collect(Collectors.toList());
    }

    @Step("Получение всех текстов из таблицы")
    public List<String> getAllTexts() {
        return tableRows.stream()
                .map(row -> row.find(CollectionsPageLocators.ITEM_TEXT).getText())
                .collect(Collectors.toList());
    }

    @Step("Получение всех цветов из таблицы")
    public List<String> getAllColors() {
        return tableRows.stream()
                .map(row -> {
                    SelenideElement icon = row.find(CollectionsPageLocators.ITEM_COLOR_ICON);
                    return icon.getAttribute("style");
                })
                .collect(Collectors.toList());
    }

    @Step("Получение строки {rowNumber} из таблицы")
    public SelenideElement getTableRow(int rowNumber) {
        if (rowNumber < 1 || rowNumber > tableRows.size()) {
            throw new IllegalArgumentException("Некорректный номер строки: " + rowNumber);
        }
        return tableRows.get(rowNumber - 1);
    }

    @Step("Получение текста из ячейки ({row}, {col})")
    public String getCellText(int row, int col) {
        SelenideElement tableRow = getTableRow(row);
        ElementsCollection cells = tableRow.findAll(CollectionsPageLocators.TABLE_CELL);

        if (col < 1 || col > cells.size()) {
            throw new IllegalArgumentException("Некорректный номер колонки: " + col);
        }

        return cells.get(col - 1).getText();
    }

    @Step("Проверка сортировки таблицы по текстам")
    public boolean isTableSortedByText() {
        List<String> texts = getAllTexts();

        for (int i = 0; i < texts.size() - 1; i++) {
            if (texts.get(i).compareTo(texts.get(i + 1)) > 0) {
                return false;
            }
        }
        return true;
    }

    @Step("Получение заголовков таблицы")
    public List<String> getTableHeaders() {
        ElementsCollection headers = tableHeader.findAll(CollectionsPageLocators.TABLE_HEADER_CELL);
        return headers.stream()
                .map(SelenideElement::getText)
                .collect(Collectors.toList());
    }

    @Step("Проверка наличия текста '{text}' в таблице")
    public boolean tableContainsText(String text) {
        return getAllTexts().stream().anyMatch(t -> t.equalsIgnoreCase(text));
    }

    @Step("Проверка наличия индекса {index} в таблице")
    public boolean tableContainsIndex(int index) {
        return getAllIndices().stream().anyMatch(i -> i == index);
    }

    @Step("Проверка видимости всех строк таблицы")
    public boolean areAllRowsVisible() {
        return tableRows.stream().allMatch(SelenideElement::isDisplayed);
    }

    @Step("Обновление страницы")
    public void refreshPage() {
        refresh();
        waitForLoadingComplete();
    }

    private void waitForLoadingComplete() {
        sleep(300);
        if (loadingIndicator.exists()) {
            loadingIndicator.shouldBe(hidden);
        }
        sleep(300);
    }

    public void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
