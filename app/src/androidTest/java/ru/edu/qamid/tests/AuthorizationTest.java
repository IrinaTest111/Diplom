package ru.edu.qamid.tests;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.not;

import android.os.SystemClock;

import androidx.test.ext.junit.runners.AndroidJUnit4;

import dagger.hilt.android.testing.HiltAndroidTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import ru.edu.qamid.BaseTest;
import ru.edu.qamid.R;

@HiltAndroidTest
@Epic("Авторизация")
@Feature("Вход в приложение")
@RunWith(AndroidJUnit4.class)
public class AuthorizationTest extends BaseTest {

    @Before
    public void launch() {
        launchApp();
    }

    @Test
    @Description("TC-AUTH-01: Успешная авторизация с валидными данными")
    public void testSuccessfulAuthorization() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(typeText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(typeText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        waitForView(R.id.main_news_list_container, 15_000);
        onView(withText("ALL NEWS")).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-AUTH-02: Авторизация с пустыми полями")
    public void testEmptyFields() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.enter_button)).perform(click());

        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-AUTH-03: Авторизация с невалидными данными")
    public void testInvalidCredentials() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(typeText("login111"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(typeText("111"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-AUTH-04: Ввод кириллицы в поле Login")
    public void testCyrillicInput() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(replaceText("Логин"), closeSoftKeyboard());

        onView(withId(R.id.login_edit_text)).check(matches(withText("")));
    }

    @Test
    @Description("TC-AUTH-05: Ввод спецсимволов и эмодзи")
    public void testSpecialSymbolsAndEmoji() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(replaceText("!@#$%^"), closeSoftKeyboard());
        onView(withId(R.id.login_edit_text)).check(matches(withText("")));

        onView(withId(R.id.password_edit_text)).perform(replaceText("😀😀😀"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).check(matches(withText("")));

        onView(withId(R.id.enter_button)).perform(click());
        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-AUTH-06: Ввод слишком длинной строки в поле Login")
    public void testTooLongLogin() {
        waitForView(R.id.login_edit_text, 15_000);

        StringBuilder longLogin = new StringBuilder();
        for (int i = 0; i < 150; i++) {
            longLogin.append("a");
        }

        onView(withId(R.id.login_edit_text)).perform(replaceText(longLogin.toString()), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.login_edit_text)).check(matches(withText(not(longLogin.toString()))));
    }

    @Test
    @Description("TC-AUTH-07: Вход с пробелами в начале и конце (Trim)")
    public void testSpacesTrim() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(replaceText(" login2 "), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText(" password2 "), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-AUTH-08: Сохранение данных при повороте экрана")
    public void testRotationPreservesData() {
        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());

        rotateToLandscape();
        SystemClock.sleep(1000);
        rotateToPortrait();
        SystemClock.sleep(1000);

        onView(withId(R.id.login_edit_text)).check(matches(withText("login2")));
        onView(withId(R.id.password_edit_text)).check(matches(withText("password2")));
    }

    @Test
    @Description("TC-AUTH-12: Повторный вход после Log out")
    public void testLoginAfterLogout() {
        waitForView(R.id.login_edit_text, 15_000);
        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        waitForView(R.id.all_news_text_view, 15_000);
        onView(withText("ALL NEWS")).check(matches(isDisplayed()));

        onView(withId(R.id.authorization_image_button)).perform(click());
        onView(withText("Log out")).perform(click());

        waitForView(R.id.login_edit_text, 15_000);

        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        waitForView(R.id.all_news_text_view, 15_000);
        onView(withText("ALL NEWS")).check(matches(isDisplayed()));
    }
}