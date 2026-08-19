package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonLocatorsPage extends BasePage {

    private final WebDriverWait wait;

    @FindBy(xpath = ".//button[text() = 'Войти в аккаунт']")
    private WebElement enterAccountButton;

    @FindBy(xpath = "//a[text() = 'Зарегистрироваться']")
    private WebElement registrationButtonOnMainPage;

    @FindBy(xpath = ".//h2[text() = 'Вход']")
    private WebElement headingEnterOnLoginPage;

    @FindBy(xpath = ".//button[text() = 'Оформить заказ']")
    private WebElement placeAnOrderButton;

    @FindBy(xpath = ".//button[text() = 'Войти']")
    private WebElement enterLoginButton;



    public CommonLocatorsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        PageFactory.initElements(driver, this);
        this.wait = wait;
    }


    public WebElement getEnterAccountButton() {
        return enterAccountButton;
    }
    public WebElement getHeadingEnterOnLoginPage() {
        return headingEnterOnLoginPage;
    }
    public WebElement getPlaceAnOrderButton() {
        return placeAnOrderButton;
    }


    public void clickEnterAccount() {
        wait.until(ExpectedConditions.visibilityOf(enterAccountButton));
        enterAccountButton.click();
        wait.until(ExpectedConditions.visibilityOf(headingEnterOnLoginPage));
    }

    public void clickRegistrationButtonOnMainPage() {
        wait.until(ExpectedConditions.visibilityOf(registrationButtonOnMainPage));
        registrationButtonOnMainPage.click();
    }

    public WebElement waitHeadingEnterOnLoginPage() {
        return wait.until(ExpectedConditions.visibilityOf(headingEnterOnLoginPage));
    }

    public WebElement waitPlaceAnOrderButtonWhenAuth() {
        return wait.until(ExpectedConditions.visibilityOf(placeAnOrderButton));
    }

    public void clickOnEnterLoginButton() {
        clickOnElement(enterLoginButton);
    }
}
