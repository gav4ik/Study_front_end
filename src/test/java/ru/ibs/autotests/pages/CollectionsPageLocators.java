package ru.ibs.autotests.pages;

import org.openqa.selenium.By;

public class CollectionsPageLocators {

//   Логотип (QualIT)
    public static final By NAVBAR_BRAND = By.cssSelector("a.navbar-brand");
    
// Основной контейнер контента
    public static final By MAIN_CONTENT = By.cssSelector("div.content");

// Заголовок страницы "Отладка коллекций"
    public static final By PAGE_TITLE = By.xpath("//h5[contains(text(), 'Отладка коллекций')]");

//   Input для количества записей
    public static final By COUNT_INPUT = By.id("countInput");
    
//Чекбокс "Отсортировать по тексту"
    public static final By SORT_CHECKBOX = By.id("sorted");
    
// Кнопка "Обновить"
    public static final By REFRESH_BUTTON = By.id("refreshButton");
    
// Таблица с данными
    public static final By COLLECTION_TABLE = By.xpath(
            "//div[@id='collection']//table | " +
            "//table[contains(@class, 'table')]"
    );
    
// Заголовок таблицы
    public static final By TABLE_HEADER = By.xpath(
            "//table[contains(@class, 'table')]//thead"
    );
    
// Ячейка заголовка таблицы
    public static final By TABLE_HEADER_CELL = By.cssSelector("table.table thead tr th");

// Строка в таблице
    public static final By TABLE_ROW = By.xpath(
            "//tbody[@id='tbody']//tr"
    );
    
// Ячейка таблицы
    public static final By TABLE_CELL =
                By.cssSelector("table thead tr th, table tbody tr td, table tbody tr th");


// Номер записи (индекс) в таблице
    public static final By ITEM_INDEX = By.xpath(
            ".//th[@scope='row']"
    );
    
// Текст записи в таблице
    public static final By ITEM_TEXT = By.xpath(
            ".//td[position()=1]"
    );
    
// Цвет (иконка) записи в таблице
    public static final By ITEM_COLOR_ICON = By.xpath(
            ".//i[@class='fa fa-thumbs-up']"
    );
    

// Индикатор загрузки
    public static final By LOADING_INDICATOR = By.xpath(
            "//button[@id='refreshButton']//span[contains(@class, 'ladda-spinner')] | " +
            "//div[contains(@class, 'spinner')]"
    );
}
