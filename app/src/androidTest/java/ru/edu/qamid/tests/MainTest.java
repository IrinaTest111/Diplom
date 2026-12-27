package ru.edu.qamid.tests;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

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
import ru.edu.qamid.pages.MainPage;

@HiltAndroidTest
@Epic("Главный экран")
@Feature("Отображение и навигация")
@RunWith(AndroidJUnit4.class)
public class MainTest extends BaseTest {

    @Before
    public void launch() {
        launchApp();
    }

    @Test
    @Description("TC-MAIN-01: Отображение элементов главного экрана")
    public void testMainScreenElements() {
        waitForView(R.id.login_edit_text, 15_000);
        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        waitForView(R.id.all_news_text_view, 15_000);

        new MainPage()
                .checkMainMenuIconDisplayed()
                .checkOurMissionIconDisplayed()
                .checkProfileIconDisplayed();

        onView(withText("ALL NEWS")).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-MAIN-02: Навигация по иконкам Toolbar")
    public void testMainScreenNavigation() {
        waitForView(R.id.login_edit_text, 15_000);
        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());

        waitForView(R.id.all_news_text_view, 15_000);

        new MainPage().clickQuotesIcon();
        waitForView(R.id.our_mission_item_list_recycler_view, 15_000);

        onView(withId(R.id.our_mission_item_list_recycler_view)).check(matches(isDisplayed()));
    }
}