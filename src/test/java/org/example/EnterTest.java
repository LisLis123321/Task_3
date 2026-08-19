package org.example;

import io.qameta.allure.Step;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class EnterTest extends BaseTest {

    EnterPage enterPage;
    CommonLocatorsPage commonLocatorsPage;


    @BeforeEach
    @Step("Инициализация Page-объектов")
    void initPage() {
        enterPage = new EnterPage(driver, wait);
        commonLocatorsPage = new CommonLocatorsPage(driver, wait);
    }

    @Test
    @Step("Вход через кнопку «Войти в аккаунт» на главной странице")
    public void checkEnterUsedEnterAccountButton() {
        commonLocatorsPage.clickEnterAccount();
        enterPage.fillLoginFields();
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        Assertions.assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }

    @Test
    @Step("Вход через кнопку «Личный кабинет»")
    public void checkEnterUsedPersonalAccountButton() {
        enterPage.clickOnPersonalAccountButton();
        enterPage.fillLoginFields();
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        Assertions.assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }

    @Test
    @Step("Вход через кнопку «Регистрация» на главной странице")
    public void checkEnterUsedRegisterButton() {
        commonLocatorsPage.clickEnterAccount();
        commonLocatorsPage.clickRegistrationButtonOnMainPage();
        enterPage.clickOnEnterButtonAfterClickRegisterOrRecovery();
        enterPage.fillLoginFields();
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        Assertions.assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }

    @Test
    @Step("Вход через кнопку «Восстановить пароль»")
    public void checkEnterUsedRecoverThePasswordButton() {
        commonLocatorsPage.clickEnterAccount();
        enterPage.clickOnRecoverThePasswordButton();
        enterPage.clickOnEnterButtonAfterClickRegisterOrRecovery();
        enterPage.fillLoginFields();
        commonLocatorsPage.clickOnEnterLoginButton();
        commonLocatorsPage.waitPlaceAnOrderButtonWhenAuth();
        Assertions.assertTrue(commonLocatorsPage.getPlaceAnOrderButton().isEnabled());
    }
}
