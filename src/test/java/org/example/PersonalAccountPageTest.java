package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.junit.jupiter.api.DisplayName;


class PersonalAccountPageTest extends BaseTest {

    EnterPage enterPage;
    CommonLocatorsPage commonLocatorsPage;
    PersonalAccountPage personalAccountPage;


    @BeforeEach
    @DisplayName("Инициализация Page-объектов")
    void initPage() {
        enterPage = new EnterPage(driver, wait);
        commonLocatorsPage = new CommonLocatorsPage(driver, wait);
        personalAccountPage = new PersonalAccountPage(driver, wait);
    }

    @Test
    @DisplayName("Проверка открытия личного кабинета")
    public void checkClickingOnPersonalAccount() throws InterruptedException {
        login();
        personalAccountPage.clickOnPersonalAccountButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getTextInPersonalAccount()));
        Assertions.assertTrue(personalAccountPage.getTextInPersonalAccount().isDisplayed());
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    public void checkSwitchingFromYourPersonalAccountToTheConstructor() {
        login();
        personalAccountPage.clickOnCostractorButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getAssembleABurgerSection()));
        Assertions.assertTrue(personalAccountPage.getTextAssembleABurgerSection().equals("Соберите бургер"));
    }

    @Test
    @DisplayName("Выход из аккаунта через личный кабинет")
    public void checkLogOutAccount()   {
        login();
        personalAccountPage.clickOnPersonalAccountButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getTextInPersonalAccount()));
        personalAccountPage.clickOnPersonalAccountButton();
        wait.until(ExpectedConditions.visibilityOf(personalAccountPage.getLogOutButton()));
        personalAccountPage.clickOnLogOutButton();
        Assertions.assertTrue(commonLocatorsPage.waitHeadingEnterOnLoginPage().isEnabled());
    }

    @ParameterizedTest
    @CsvSource({"Булки", "Соусы", "Начинки"})
    @DisplayName("Переключение на вкладки")
    void checkTabSwitching(String tabName) {
        personalAccountPage.clickTab(tabName);
        personalAccountPage.waitTabActive(tabName);

        Assertions.assertTrue(personalAccountPage.isTabActive(tabName),
                "Вкладка '" + tabName + "' не стала активной после клика");
    }
}