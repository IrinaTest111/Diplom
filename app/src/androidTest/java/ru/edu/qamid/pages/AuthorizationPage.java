package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import io.qameta.allure.Step;
import ru.edu.qamid.R;

public class AuthorizationPage {

    @Step("Ввести логин: {login}")
    public AuthorizationPage enterLogin(String login) {
        onView(withId(R.id.login_edit_text)).perform(replaceText(login), closeSoftKeyboard());
        return this;
    }

    @Step("Ввести пароль")
    public AuthorizationPage enterPassword(String password) {
        onView(withId(R.id.password_edit_text)).perform(replaceText(password), closeSoftKeyboard());
        return this;
    }

    @Step("Нажать кнопку SIGN IN")
    public AuthorizationPage clickSignIn() {
        onView(withId(R.id.enter_button)).perform(click());
        return this;
    }

    @Step("Проверить, что экран авторизации отображается")
    public AuthorizationPage checkLoginFieldIsDisplayed() {
        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Проверить, что отображается текст: {text}")
    public AuthorizationPage checkTextIsDisplayed(String text) {
        onView(withText(text)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Выйти из аккаунта, если уже авторизованы")
    public AuthorizationPage logoutIfNeeded() {
        try {
            onView(withId(R.id.authorization_image_button)).check(matches(isDisplayed()));
            onView(withId(R.id.authorization_image_button)).perform(click());
            onView(withText("Log out")).perform(click());
        } catch (Throwable ignored) {

        }
        return this;
    }
}
