package com.hstn.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MtsPaymentPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы элементов страницы
    private final By cookieButton = By.id("cookie-agree");

    private final By paymentBlockTitle = By.cssSelector(
            "#pay-section > div > div > div.col-12.col-xl-8 > section > div > h2"
    );

    private final By paymentLogos = By.cssSelector(
            "#pay-section img[alt]"
    );

    private final By phoneField = By.id("connection-phone");
    private final By sumField = By.id("connection-sum");

    private final By cardButton = By.cssSelector(
            "button[data-method='card']"
    );

    private final By serviceLink = By.linkText(
            "Подробнее о сервисе"
    );

    public MtsPaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Открытие главной страницы
    public void open() {
        driver.get("https://www.mts.by/");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentBlockTitle)
        );
    }

    // Закрытие баннера cookies, если он появился
    public void acceptCookies() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(cookieButton))
                    .click();
        } catch (Exception ignored) {
            // Баннер может отсутствовать
        }
    }

    // Получение заголовка блока оплаты
    public String getPaymentBlockTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentBlockTitle)
        ).getText().replaceAll("\\s+", " ").trim();
    }

    // Получение названий отображаемых логотипов
    public List<String> getPaymentLogos() {
        List<String> logos = new ArrayList<>();

        List<WebElement> elements = driver.findElements(paymentLogos);

        for (WebElement element : elements) {
            if (element.isDisplayed()) {
                String alt = element.getAttribute("alt");

                if (alt != null && !alt.trim().isEmpty()) {
                    logos.add(alt.trim());
                }
            }
        }

        return logos;
    }

    // Заполнение формы оплаты
    public void fillPaymentForm(String phone, String sum) {
        WebElement phoneInput = wait.until(
                ExpectedConditions.elementToBeClickable(phoneField)
        );

        phoneInput.clear();
        phoneInput.sendKeys(phone);

        WebElement sumInput = wait.until(
                ExpectedConditions.elementToBeClickable(sumField)
        );

        sumInput.clear();
        sumInput.sendKeys(sum);
    }

    // Нажатие кнопки оплаты банковской картой
    public void clickCardButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cardButton)
        ).click();
    }

    // Получение ссылки на описание сервиса
    public WebElement getServiceLink() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(serviceLink)
        );
    }

    // Получение адреса ссылки
    public String getServiceLinkUrl() {
        return getServiceLink().getAttribute("href");
    }

    // Переход по ссылке
    public void clickServiceLink() {
        wait.until(
                ExpectedConditions.elementToBeClickable(serviceLink)
        ).click();
    }
}