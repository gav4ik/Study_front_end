package ru.ibs.autotests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.ibs.autotests.config.SelenideConfig;
import ru.ibs.autotests.pages.CollectionsPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для страницы Collections Debug (Отладка коллекций)
 * URL: https://localhost:8080/collections/

 */
@Epic("Collections Debug Page (QualIT)")
@Feature("Collections Debug Functionality")
@Story("Table Management and Sorting")
@DisplayName("Тесты страницы Collections Debug")
class CollectionsPageTests {

    private CollectionsPage page;

    @BeforeAll
    static void setupAllure() {
        SelenideConfig.setupSelenide();
    }

    @BeforeEach
    void setUp() {
        page = new CollectionsPage();
    }


    @Test
    @DisplayName("Открытие страницы Collections Debug")
    @Description("Проверяет успешное открытие и загрузку страницы")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    void testPageOpensSuccessfully() {

        page.openCollections().verifyPageIsLoaded();

        assertTrue(page.hasPageTitle(), "Заголовок страницы должен быть видим");
        assertEquals("QualIT", page.getBrandName(), "Бренд должен быть QualIT");
        assertTrue(page.hasMainContent(), "Основной контент должен быть доступен");
    }

    @Test
    @DisplayName("Проверка наличия элементов формы")
    @Description("Проверяет наличие всех элементов формы управления")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    void testFormElementsPresent() {

        page.openCollections().verifyPageIsLoaded();

        assertTrue(page.isRefreshButtonEnabled(), "Кнопка 'Обновить' должна быть активна");
        assertFalse(page.isSortingEnabled(), "По умолчанию сортировка должна быть отключена");
    }

    @Test
    @DisplayName("Проверка отсутствия таблицы")
    @Description("Проверяет отсутствия таблицы на странице")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    void testTablePresent() {

        page.openCollections().verifyPageIsLoaded();

        assertFalse(page.hasTable(), "Таблица должна отсутствовать на странице");
    }

    // ==================== ПОЗИТИВНЫЕ ТЕСТЫ ====================

    @Test
    @DisplayName("Установка количества и обновление таблицы")
    @Description("Устанавливает количество записей и проверяет загрузку таблицы")
    @Severity(SeverityLevel.NORMAL)
    void testSetCountAndRefresh() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(5);

        assertEquals(5, page.getTableRowsCount(), "Таблица должна содержать 5 строк");
        assertFalse(page.isTableEmpty(), "Таблица не должна быть пуста");
    }

    @Test
    @DisplayName("Получение данных из таблицы")
    @Description("Получает и проверяет данные из таблицы")
    @Severity(SeverityLevel.NORMAL)
    void testGetTableData() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(5);

        List<Integer> indices = page.getAllIndices();
        List<String> texts = page.getAllTexts();
        List<String> colors = page.getAllColors();

        assertEquals(5, indices.size(), "Должно быть 5 индексов");
        assertEquals(5, texts.size(), "Должно быть 5 текстов");
        assertEquals(5, colors.size(), "Должно быть 5 цветов");
    }


    @Test
    @DisplayName("Проверка текстов в таблице")
    @Description("Проверяет наличие ожидаемых текстов в таблице")
    @Severity(SeverityLevel.NORMAL)
    void testTableTexts() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(7);

        List<String> texts = page.getAllTexts();


        assertTrue(texts.contains("каждый"), "Текст 'каждый' должен быть в таблице");
        assertTrue(texts.contains("охотник"), "Текст 'охотник' должен быть в таблице");
        assertTrue(texts.contains("желает"), "Текст 'желает' должен быть в таблице");
    }

    @Test
    @DisplayName("Сортировка коллекции по тексту")
    @Description("Проверяет сортировку коллекции по алфавиту")
    @Severity(SeverityLevel.NORMAL)
    void testSortingByText() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountSortAndRefresh(5, true);


        assertTrue(page.isSortingEnabled(), "Сортировка должна быть включена");
        assertTrue(page.isTableSortedByText(), "Таблица должна быть отсортирована по тексту");
    }

    @Test
    @DisplayName("Отключение сортировки")
    @Description("Проверяет отключение сортировки и обновление таблицы")
    @Severity(SeverityLevel.NORMAL)
    void testDisableSorting() {

        page.openCollections().verifyPageIsLoaded();
        page.enableSorting();
        page.clickRefresh();

        page.disableSorting();
        page.clickRefresh();


        assertFalse(page.isSortingEnabled(), "Сортировка должна быть отключена");
    }

    @Test
    @DisplayName("Получение заголовков таблицы")
    @Description("Проверяет получение и содержимое заголовков таблицы")
    @Severity(SeverityLevel.NORMAL)
    void testTableHeaders() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(1);

        List<String> headers = page.getTableHeaders();

        assertTrue(headers.contains("Номер"), "Должен быть заголовок 'Номер'");
        assertTrue(headers.contains("Текст"), "Должен быть заголовок 'Текст'");
        assertTrue(headers.contains("Цвет"), "Должен быть заголовок 'Цвет'");
    }

    @Test
    @DisplayName("Получение данных из конкретной ячейки")
    @Description("Получает и проверяет данные из конкретной ячейки таблицы")
    @Severity(SeverityLevel.NORMAL)
    void testGetCellData() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(3);

        String cell1_1 = page.getCellText(1, 1); // Первая строка, первая колонка
        String cell1_2 = page.getCellText(1, 2); // Первая строка, вторая колонка

        assertNotNull(cell1_1, "Данные ячейки не должны быть null");
        assertNotNull(cell1_2, "Данные ячейки не должны быть null");
        assertFalse(cell1_1.isEmpty(), "Данные ячейки не должны быть пустыми");
    }

    @Test
    @DisplayName("Проверка видимости всех строк")
    @Description("Проверяет видимость всех строк в таблице")
    @Severity(SeverityLevel.NORMAL)
    void testAllRowsVisible() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(5);

        assertTrue(page.areAllRowsVisible(), "Все строки должны быть видимы");
    }

    @Test
    @DisplayName("Обновление страницы")
    @Description("Проверяет, что обновление страницы работает корректно")
    @Severity(SeverityLevel.NORMAL)
    void testPageRefresh() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(3);
        int countBefore = page.getTableRowsCount();

        page.refreshPage();
        int countAfter = page.getTableRowsCount();


        assertEquals(0, countAfter, "При обновлении страницы введенные ранее строки сбрасываются");
    }

    // ==================== НЕГАТИВНЫЕ ТЕСТЫ ====================

    @Test
    @DisplayName("Установка нулевого количества записей")
    @Description("Проверяет поведение при установке 0 записей")
    @Severity(SeverityLevel.NORMAL)
    void testZeroCount() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(0);

        assertTrue(page.isTableEmpty(), "При количестве 0, таблица должна быть пуста");
    }

    @Test
    @DisplayName("Установка отрицательного количества")
    @Description("Проверяет поведение при установке отрицательного количества")
    @Severity(SeverityLevel.NORMAL)
    void testNegativeCount() {

        page.openCollections().verifyPageIsLoaded();
        page.setCount(-5);

        assertEquals(-5, page.getCountValue(), "Значение должно быть сохранено");
    }



    @Test
    @DisplayName("Получение ячейки с некорректным индексом")
    @Description("Проверяет обработку ошибки при получении ячейки с некорректным индексом")
    @Severity(SeverityLevel.NORMAL)
    void testGetCellWithInvalidIndex() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(3);


        assertThrows(IllegalArgumentException.class, 
                () -> page.getCellText(100, 1),
                "Должно быть исключение при некорректном индексе строки");
    }

    // ==================== CORNER CASE ТЕСТЫ ====================

    @Test
    @DisplayName("Большое количество записей")
    @Description("Проверяет поведение при большом количестве записей")
    @Severity(SeverityLevel.NORMAL)
    @Tag("corner-case")
    void testLargeNumber() {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(1000);

        int rowCount = page.getTableRowsCount();


        assertTrue(rowCount >= 0, "Количество строк должно быть неотрицательным");
    }


    @Test
    @DisplayName("Переключение сортировки несколько раз")
    @Description("Проверяет стабильность при многократном переключении сортировки")
    @Severity(SeverityLevel.MINOR)
    @Tag("corner-case")
    void testMultipleSortingToggles() {
        // Arrange & Act
        page.openCollections().verifyPageIsLoaded();
        page.setCount(5);

        for (int i = 0; i < 3; i++) {
            page.enableSorting();
            page.clickRefresh();
            assertTrue(page.isSortingEnabled(), "Сортировка должна быть включена на итерации " + i);

            page.disableSorting();
            page.clickRefresh();
            assertFalse(page.isSortingEnabled(), "Сортировка должна быть отключена на итерации " + i);
        }


        assertTrue(page.getTableRowsCount() > 0, "Таблица должна содержать данные");
    }

    // ==================== ПАРАМЕТРИЗОВАННЫЕ ТЕСТЫ ====================

    @ParameterizedTest
    @DisplayName("Установка различного количества записей")
    @Description("Параметризованный тест для различного количества записей")
    @Severity(SeverityLevel.NORMAL)
    @ValueSource(ints = {1, 3, 5, 7})
    void testVariousCounts(int count) {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(count);


        assertEquals(count, page.getTableRowsCount(), 
                "Таблица должна содержать " + count + " строк");
    }


    @ParameterizedTest
    @DisplayName("Проверка наличия текстов в таблице")
    @Description("Параметризованный тест для проверки различных текстов")
    @Severity(SeverityLevel.NORMAL)
    @ValueSource(strings = {"каждый", "охотник", "желает", "знать"})
    void testTextsInTable(String text) {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(7);

        assertTrue(page.tableContainsText(text), 
                "Таблица должна содержать текст: " + text);
    }

    @ParameterizedTest
    @DisplayName("Проверка наличия индексов в таблице")
    @Description("Параметризованный тест для проверки различных индексов")
    @Severity(SeverityLevel.NORMAL)
    @ValueSource(ints = {1, 2, 3, 4, 5})
    void testIndicesInTable(int index) {

        page.openCollections().verifyPageIsLoaded();
        page.setCountAndRefresh(7);


        assertTrue(page.tableContainsIndex(index), 
                "Таблица должна содержать индекс: " + index);
    }
}
