package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class RegistrationPage extends BasePage {

    private final CommonLocatorsPage commonLocators;

    public RegistrationPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
        this.commonLocators = new CommonLocatorsPage(driver, wait);
    }

    @FindBy(xpath = ".//label[text() = 'Email']/following-sibling::input")
    private WebElement emailRegisterField;

    @FindBy(xpath = ".//label[text() = 'Пароль']/following-sibling::input")
    private WebElement passwordRegisterField;

    @FindBy(xpath = ".//label[text() = 'Имя']/following-sibling::input")
    private WebElement nameRegisterField;

    @FindBy(xpath = "//button[text() = 'Зарегистрироваться']")
    private WebElement registrationButtonOnRegisterPage;



    @FindBy(xpath = ".//p[text() = 'Некорректный пароль']")
    private WebElement specificValidatorMessage;




    public void clickOnEnterAccountButton() {
        commonLocators.clickEnterAccount();
    }

    public void clickOnRegisterButtonOnMainPage() {
        commonLocators.clickRegistrationButtonOnMainPage();
    }

    public void fillFieldsNameEmailPasswordOnRegisterPage(String name, String email, String password) {
        wait.until(ExpectedConditions.visibilityOf(emailRegisterField));
        nameRegisterField.sendKeys(name);
        emailRegisterField.sendKeys(email);
        passwordRegisterField.sendKeys(password);
    }

    public void clickOnRegisterButtonOnRegisterPage() {
        wait.until(ExpectedConditions.visibilityOf(registrationButtonOnRegisterPage));
        clickOnElement(registrationButtonOnRegisterPage);
    }

    public WebElement waitSpecificValidatorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(specificValidatorMessage));
    }
}
