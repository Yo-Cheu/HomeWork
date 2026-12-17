package com.hstn.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

    private final By paymentBlockTitle = By.cssSelector(
            "#pay-section > div > div > div.col-12.col-xl-8 > section > div > h2"
    );

    private final By paymentLogos = By.cssSelector("#pay-section img[alt]");
    private final By serviceLink = By.linkText("Подробнее о сервисе");

    private final By paymentOptionHeader = By.cssSelector(
            "#pay-section .select__header"
    );

    private final By paymentOptionItems = By.cssSelector(
            "#pay-section .select__item"
    );

    private final By phoneInput = By.id("connection-phone");
    private final By sumInput = By.id("connection-sum");
    private final By cardButton = By.cssSelector("button[data-method='card']");

    private final By paymentFrame = By.cssSelector(
            "iframe[src*='checkout.bepaid.by']"
    );

    private final By paymentAmount = By.cssSelector(".pay-description__cost span");
    private final By paymentInformation = By.cssSelector(".pay-description__text");
    private final By payButton = By.cssSelector("button[type='submit']");

    private final By cardFieldLabels = By.cssSelector(
            ".card-page__card app-input label"
    );

    public MtsPaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://www.mts.by/");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentBlockTitle)
        );
    }

    public void acceptCookies() {
        try {
            By cookieButton = By.id("cookie-agree");

            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(cookieButton))
                    .click();

        } catch (Exception ignored) {
            // Баннер может отсутствовать
        }
    }

    public String getPaymentBlockTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentBlockTitle)
        ).getText().trim();
    }

    public List<String> getPaymentLogos() {
        List<String> logos = new ArrayList<>();

        for (WebElement image : driver.findElements(paymentLogos)) {
            if (image.isDisplayed()) {
                String alt = image.getAttribute("alt");

                if (alt != null && !alt.trim().isEmpty()) {
                    logos.add(alt.trim());
                }
            }
        }

        return logos;
    }

    public WebElement getServiceLink() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(serviceLink)
        );
    }

    public String getPhonePlaceholder() {
        return getPlaceholder("connection-phone");
    }

    public String getSumPlaceholder() {
        return getPlaceholder("connection-sum");
    }

    public String getPlaceholder(String elementId) {
        return driver.findElement(By.id(elementId))
                .getAttribute("placeholder");
    }

    public void selectPaymentOption(String option) {
        String formId;

        switch (option) {
            case "Услуги связи":
                formId = "pay-connection";
                break;
            case "Домашний интернет":
                formId = "pay-internet";
                break;
            case "Рассрочка":
                formId = "pay-instalment";
                break;
            case "Задолженность":
                formId = "pay-arrears";
                break;
            default:
                throw new IllegalArgumentException(
                        "Неизвестный вариант оплаты: " + option
                );
        }

        By targetForm = By.id(formId);

        wait.until(
                ExpectedConditions.elementToBeClickable(paymentOptionHeader)
        ).click();

        List<WebElement> options = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        paymentOptionItems
                )
        );

        WebElement selectedOption = null;

        for (WebElement element : options) {
            if (element.getText().trim().equals(option)) {
                selectedOption = element;
                break;
            }
        }

        if (selectedOption == null) {
            throw new IllegalArgumentException(
                    "Не найден вариант оплаты: " + option
            );
        }

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", selectedOption
        );

        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        paymentOptionHeader, option
                )
        );

        wait.until(driver -> {
            WebElement form = driver.findElement(targetForm);

            String classAttribute = form.getAttribute("class");

            return form.isDisplayed()
                    && classAttribute != null
                    && classAttribute.contains("opened");
        });
    }

    public List<String> getVisiblePaymentPlaceholders() {
        List<String> placeholders = new ArrayList<>();

        List<WebElement> inputs = driver.findElements(
                By.cssSelector(
                        "#pay-section .pay-form.opened input[placeholder]"
                )
        );

        for (WebElement input : inputs) {
            if (input.isDisplayed()) {
                String placeholder = input.getAttribute("placeholder");

                if (placeholder != null && !placeholder.trim().isEmpty()) {
                    placeholders.add(placeholder.trim());
                }
            }
        }

        return placeholders;
    }

    public void openPaymentPage(String phone, String sum) {
        WebElement phoneField = wait.until(
                ExpectedConditions.elementToBeClickable(phoneInput)
        );

        phoneField.clear();
        phoneField.sendKeys(phone);

        WebElement sumField = wait.until(
                ExpectedConditions.elementToBeClickable(sumInput)
        );

        sumField.clear();
        sumField.sendKeys(sum);

        wait.until(
                ExpectedConditions.elementToBeClickable(cardButton)
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentFrame)
        );
    }

    private void switchToPaymentFrame() {
        driver.switchTo().defaultContent();

        wait.until(
                ExpectedConditions.frameToBeAvailableAndSwitchToIt(paymentFrame)
        );
    }

    public String getPaymentAmount() {
        switchToPaymentFrame();

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentAmount)
        ).getText().trim();
    }

    public String getPaymentPhone() {
        switchToPaymentFrame();

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(paymentInformation)
        ).getText().trim();
    }

    public String getPayButtonText() {
        switchToPaymentFrame();

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(payButton)
        ).getText().replaceAll("\\s+", " ").trim();
    }

    public List<String> getCardFieldLabels() {
        switchToPaymentFrame();

        List<String> labels = new ArrayList<>();

        for (WebElement element : driver.findElements(cardFieldLabels)) {
            if (element.isDisplayed()) {
                String text = element.getText()
                        .replaceAll("\\s+", " ")
                        .trim();

                if (!text.isEmpty()) {
                    labels.add(text);
                }
            }
        }

        return labels;
    }

    public String getCardPlaceholder(By locator) {
        switchToPaymentFrame();

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).getAttribute("placeholder");
    }

    public boolean isCardBrandDisplayed(String imageName) {
        switchToPaymentFrame();

        String search = imageName.toLowerCase();

        try {
            return wait.until(driver -> {
                List<WebElement> images = driver.findElements(
                        By.cssSelector("img")
                );

                for (WebElement image : images) {
                    if (!image.isDisplayed()) {
                        continue;
                    }

                    String src = image.getAttribute("src");
                    String alt = image.getAttribute("alt");

                    if (src != null && src.toLowerCase().contains(search)) {
                        return true;
                    }

                    if (alt != null && alt.toLowerCase().contains(search)) {
                        return true;
                    }
                }

                return false;
            });

        } catch (Exception ignored) {
            return false;
        }
    }

    public void returnToMainPage() {
        driver.switchTo().defaultContent();
    }
}