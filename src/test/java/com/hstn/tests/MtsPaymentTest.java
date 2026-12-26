package com.hstn.tests;

import com.hstn.pages.MtsPaymentPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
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
    @DisplayName("Проверка заголовка блока онлайн-пополнения")
    public void checkPaymentBlockTitle() {

        String actualTitle = paymentPage.getPaymentBlockTitle();

        assertEquals(
                "ОНЛАЙН ПОПОЛНЕНИЕ БЕЗ КОМИССИИ",
                actualTitle,
                "Заголовок блока не совпадает с ожидаемым"
        );
    }

    @Test
    @DisplayName("Проверка отображения логотипов платёжных систем")
    public void checkPaymentLogos() {

        List<String> expectedLogos = Arrays.asList(
                "Visa",
                "MasterCard",
                "Белкарт",
                "КРОК"
        );

        List<String> actualLogos = paymentPage.getPaymentLogos();

        for (String logo : expectedLogos) {
            assertTrue(
                    actualLogos.contains(logo),
                    "Логотип отсутствует или не отображается: " + logo
            );
        }
    }

    @Test
    @DisplayName("Проверка заполнения формы и перехода к оплате")
    public void checkPaymentForm() {

        paymentPage.fillPaymentForm("297777777", "10");
        paymentPage.clickCardButton();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        assertTrue(
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.cssSelector("iframe[src*='checkout.bepaid.by']")
                        )
                ).isDisplayed(),
                "Страница оплаты не открылась"
        );
    }

    @Test
    @DisplayName("Проверка ссылки на описание сервиса")
    public void checkServiceLink() {

        assertTrue(
                paymentPage.getServiceLink().isDisplayed(),
                "Ссылка не отображается"
        );

        assertEquals(
                "Подробнее о сервисе",
                paymentPage.getServiceLink().getText().trim(),
                "Текст ссылки не совпадает"
        );

        assertEquals(
                "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/",
                paymentPage.getServiceLinkUrl(),
                "Адрес ссылки не совпадает"
        );

        paymentPage.clickServiceLink();

        waitForServicePage();
    }

    private void waitForServicePage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe(
                        "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/"
                ));
    }
}