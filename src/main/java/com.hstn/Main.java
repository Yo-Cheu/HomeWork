package com.hstn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class Main {

    public static void main(String[] args) {

        WebDriver chrome = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(chrome, Duration.ofSeconds(5));
        chrome.manage().window().maximize();

        // 1 задание
        try {
            chrome.get("https://www.mts.by/");

            chrome.findElement(By.id("cookie-agree")).click();

            WebElement block = chrome.findElement(By.cssSelector(
                    "#pay-section > div > div > div.col-12.col-xl-8 > section > div > h2"
            ));

            String actualText = block.getText();

            String expectedText = "ОНЛАЙН ПОПОЛНЕНИЕ\n" +
                    "БЕЗ КОМИССИИ";

            if (!actualText.equals(expectedText)) {
                throw new AssertionError(
                        "Текст блока не совпадает. Ожидалось: "
                                + expectedText + ", получено: " + actualText
                );
            }

            System.out.println("Название блока совпадает!");

            // 2 задание
            String[] expectedLogos = {
                    "Visa",
                    "MasterCard",
                    "Белкарт",
                    "КРОК"
            };

            for (String name : expectedLogos) {
                List<WebElement> logo = chrome.findElements(
                        By.cssSelector("#pay-section img[alt='" + name + "']")
                );

                if (logo.isEmpty() || !logo.get(0).isDisplayed()) {
                    throw new AssertionError("Логотип отсутствует: " + name);
                }

                System.out.println("Логотип найден: " + name);
            }

            // 4 задание
            WebElement phoneField = chrome.findElement(By.id("connection-phone"));

            phoneField.clear();
            phoneField.sendKeys("297777777");
            WebElement sumField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("connection-sum")));

            sumField.clear();
            sumField.sendKeys("10");

            WebElement cardButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-method='card']")));

            cardButton.click();

            System.out.println("Кнопка Продолжить работает!");

            // 3 задание
            WebElement link = chrome.findElement(
                    By.linkText("Подробнее о сервисе")
            );

            if (!link.isDisplayed()) {
                throw new AssertionError("Ссылка не отображается");
            }

            if (!link.getText().equals("Подробнее о сервисе")) {
                throw new AssertionError("Неверный текст ссылки");
            }

            System.out.println("Ссылка найдена и отображается");

            String expectedUrl =
                    "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/";

            String actualUrl = link.getAttribute("href");

            if (!actualUrl.equals(expectedUrl)) {
                throw new AssertionError(
                        "Неверный адрес ссылки: " + actualUrl
                );
            }
            link.click();
            System.out.println("Переход по ссылке работает!");

        } finally {
            chrome.quit();
        }
    }
}