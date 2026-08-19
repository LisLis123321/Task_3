package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PersonalAccountPage extends BasePage{


    public PersonalAccountPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @FindBy(xpath = ".//p[text()='Личный Кабинет']")
    private WebElement personalAccountButton;

    @FindBy(xpath = ".//p[text()='В этом разделе вы можете изменить свои персональные данные']")
    private WebElement textInPersonalAccount;

    @FindBy(xpath = ".//p[text()='Конструктор']")
    private WebElement costractorButton;

    @FindBy(xpath = ".//h1[text()='Соберите бургер']")
    private WebElement assembleABurgerSection;

    @FindBy(xpath = ".//button[text()='Выход']")
    private WebElement logOutButton;

    @FindBy(xpath = ".//span[text()='Булки']")
    private WebElement bunButton;

    @FindBy(xpath = ".//span[text()='Соусы']")
    private WebElement sauceButton;

    @FindBy(xpath = ".//span[text()='Начинки']")
    private WebElement toppingsButton;


    public WebElement getLogOutButton() {
        return logOutButton;
    }


    public WebElement getAssembleABurgerSection() {
        return assembleABurgerSection;
    }

    public WebElement getTextInPersonalAccount() {
        return textInPersonalAccount;
    }

    public void clickOnPersonalAccountButton() {
        clickOnElement(personalAccountButton);
    }

    public void clickOnCostractorButton() {
        clickOnElement(costractorButton);
    }

    public String getTextAssembleABurgerSection() {
        return assembleABurgerSection.getText();
    }

    public void clickOnLogOutButton() {
        clickOnElement(logOutButton);
    }

    private WebElement getTab(String name) {
        return driver.findElement(By.xpath(
                "//div[contains(@class, 'tab_tab')][.//span[text() = '" + name + "']]"));
    }

    public void clickTab(String name) {
        WebElement tab = getTab(name);
        wait.until(ExpectedConditions.elementToBeClickable(tab));
        clickByJavaScript(tab);
    }
    public boolean isTabActive(String name) {
        return getTab(name).getAttribute("class").contains("tab_type_current");
    }
    public void waitTabActive(String name) {
        wait.until(d -> isTabActive(name));
    }



}
