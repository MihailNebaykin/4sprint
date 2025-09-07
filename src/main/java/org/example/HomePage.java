package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class HomePage {
    private WebDriver driver;

    // *** ЛОКАТОРЫ ВОПРОСОВ ***
    private String[] questions = new String[]{
            ".//div[@class='accordion__item'][1]", //Сколько это стоит? И как оплатить?
            ".//div[@class='accordion__item'][2]", //Хочу сразу несколько самокатов! Так можно?
            ".//div[@class='accordion__item'][3]", //Как рассчитывается время аренды?
            ".//div[@class='accordion__item'][4]", //Можно ли заказать самокат прямо на сегодня?
            ".//div[@class='accordion__item'][5]", //Можно ли продлить заказ или вернуть самокат раньше?
            ".//div[@class='accordion__item'][6]", //Вы привозите зарядку вместе с самокатом?
            ".//div[@class='accordion__item'][7]", //Можно ли отменить заказ?
            ".//div[@class='accordion__item'][8]"  //Я живу за МКАДом, привезёте?
    };

    // *** ЛОКАТОРЫ ОТВЕТОВ ***
    private String[] answers = new String[]{
            "accordion__panel-0", //Сколько это стоит? И как оплатить?
            "accordion__panel-1", //Хочу сразу несколько самокатов! Так можно?
            "accordion__panel-2", //Как рассчитывается время аренды?
            "accordion__panel-3", //Можно ли заказать самокат прямо на сегодня?
            "accordion__panel-4", //Можно ли продлить заказ или вернуть самокат раньше?
            "accordion__panel-5", //Вы привозите зарядку вместе с самокатом?
            "accordion__panel-6", //Можно ли отменить заказ?
            "accordion__panel-7"   //Я живу за МКАДом, привезёте?
    };

    // *** ЛОКАТОРЫ КНОПОК ***
    private By buttonHeader = By.cssSelector(".Button_Button__ra12g"); // кнопка «Заказать» в Header
    private By buttonMiddle = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM"); // кнопка «Заказать» в центре

    // *** ЛОКАТОР КУКИ ***
    private By acceptCookieButton = By.cssSelector(".App_CookieButton__3cvqF");

    // конструктор
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    //_________________МЕТОДЫ_______________________

    // клик по кнопке "Заказать" в Header
    public void clickButtonHeader() {
        driver.findElement(buttonHeader).click();
    }

    // клик и скролл для кнопки Заказать в центре
    public void clickButtonMiddle() {
        WebElement buttonMiddleWe = driver.findElement(buttonMiddle);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", buttonMiddleWe);
        driver.findElement(buttonMiddle).click();
    }

    // клик по кнопке Куки "да все привыкли"
    public void clickAcceptCookieButton() {
        driver.findElement(acceptCookieButton).click();
    }

    // метод клик по вопросу
    public void clickQuestion(int indexNum) {
        String question_xpath = questions[indexNum];
        By question = By.xpath(question_xpath);
        driver.findElement(question).click();
    }

    // Метод получения текста из ответа
    public String getTextAnswer(int indexNum) {
        String answer_xpath = answers[indexNum];
        By answer = By.id(answer_xpath);

        // ждем элемент
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(answer));

        // получаем текст
        String answerText = driver.findElement(answer).getText();
        return answerText;
    }

    // ИТОГОВЫЙ ШАГ - клик по вопросу, получение текста ответа, сравнение с константой
    public void checkAnswer(String answerConstanta, int indexNum) {
        // Кликаем по кнопке
        clickQuestion(indexNum);

        // Получаем ответ
        String answerText = getTextAnswer(indexNum);

        // Сравнение результата
        assertEquals(answerConstanta, answerText);
    }

    private void assertEquals(String answerConstanta, String answerText) {

    }
}