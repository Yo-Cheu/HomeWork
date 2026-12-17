package com.hstn.tests;

import com.hstn.pages.MtsPaymentPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsPaymentTest {

    private WebDriver driver;
    private MtsPaymentPage paymentPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        paymentPage = new MtsPaymentPage(driver);
        paymentPage.open();
        paymentPage.acceptCookies();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Проверка заголовка блока оплаты")
    public void checkPaymentBlockTitle() {
        String actualText = paymentPage.getPaymentBlockTitle()
                .replaceAll("\\s+", " ")
                .trim();

        assertEquals(
                "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ",
                actualText
        );
    }

    @Test
    @DisplayName("Проверка логотипов на главной странице")
    public void checkPaymentLogos() {
        List<String> expectedLogos = Arrays.asList(
                "Visa", "MasterCard", "Белкарт", "КРОК"
        );

        List<String> actualLogos = paymentPage.getPaymentLogos();

        for (String logo : expectedLogos) {
            assertTrue(
                    actualLogos.contains(logo),
                    "Логотип отсутствует: " + logo
            );
        }
    }

    @Test
    @DisplayName("Проверка ссылки на описание сервиса")
    public void checkServiceLink() {
        WebElement link = paymentPage.getServiceLink();

        assertTrue(link.isDisplayed());

        assertEquals(
                "Подробнее о сервисе",
                link.getText().trim()
        );

        assertEquals(
                "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/",
                link.getAttribute("href")
        );
    }

    @Test
    @DisplayName("Проверка подсказки поля телефона")
    public void checkPhonePlaceholder() {
        assertEquals(
                "Номер телефона",
                paymentPage.getPhonePlaceholder()
        );
    }

    @Test
    @DisplayName("Проверка подсказки поля суммы")
    public void checkSumPlaceholder() {
        assertEquals(
                "Сумма",
                paymentPage.getSumPlaceholder()
        );
    }

    @ParameterizedTest(name = "Проверка полей: {0}")
    @CsvSource({
            "Услуги связи, Номер телефона",
            "Домашний интернет, Номер абонента",
            "Рассрочка, Номер счета на 44",
            "Задолженность, Номер счета на 2073"
    })
    @DisplayName("Проверка незаполненных полей вариантов оплаты")
    public void checkPaymentFields(
            String option,
            String expectedFirstPlaceholder
    ) {
        paymentPage.selectPaymentOption(option);

        List<String> placeholders =
                paymentPage.getVisiblePaymentPlaceholders();

        assertTrue(
                placeholders.contains(expectedFirstPlaceholder),
                "Не найдено поле "
                        + expectedFirstPlaceholder
                        + " для варианта "
                        + option
                        + ". Фактически: "
                        + placeholders
        );

        assertTrue(
                placeholders.contains("Сумма"),
                "Не найдено поле суммы для варианта: " + option
        );

        assertTrue(
                placeholders.contains("E-mail для отправки чека"),
                "Не найдено поле E-mail для варианта: " + option
        );
    }

    @Test
    @DisplayName("Проверка суммы и номера телефона")
    public void checkPaymentInformation() {
        paymentPage.openPaymentPage("297777777", "10");

        assertEquals(
                "10.00 BYN",
                paymentPage.getPaymentAmount()
        );

        assertTrue(
                paymentPage.getPaymentPhone().contains("375297777777"),
                "Неверный номер телефона"
        );

        assertTrue(
                paymentPage.getPayButtonText().contains("10.00 BYN"),
                "На кнопке отображается неверная сумма"
        );
    }

    @Test
    @DisplayName("Проверка полей банковской карты")
    public void checkCardFields() {
        paymentPage.openPaymentPage("297777777", "10");

        By expirationField = By.cssSelector(
                "input[formcontrolname='expirationDate']"
        );

        assertEquals(
                "ММ / ГГ",
                paymentPage.getCardPlaceholder(expirationField)
        );

        List<String> expectedLabels = Arrays.asList(
                "Номер карты",
                "Срок действия",
                "CVC",
                "Имя и фамилия на карте"
        );

        List<String> actualLabels = paymentPage.getCardFieldLabels();

        assertEquals(expectedLabels, actualLabels);
    }

    @Test
    @DisplayName("Проверка логотипов платёжных систем")
    public void checkCardPaymentLogos() {
        paymentPage.openPaymentPage("297777777", "10");

        assertTrue(
                paymentPage.isCardBrandDisplayed("visa-system"),
                "Не найден логотип Visa"
        );

        assertTrue(
                paymentPage.isCardBrandDisplayed("mastercard-system"),
                "Не найден логотип MasterCard"
        );

        assertTrue(
                paymentPage.isCardBrandDisplayed("belkart-system"),
                "Не найден логотип Белкарт"
        );
    }
}