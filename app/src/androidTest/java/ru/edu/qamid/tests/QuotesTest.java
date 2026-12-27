package ru.edu.qamid.tests;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;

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
import ru.edu.qamid.pages.QuotesPage;

import static androidx.test.espresso.matcher.ViewMatchers.withId;

@HiltAndroidTest
@Epic("Цитаты")
@Feature("Экран Love is all")
@RunWith(AndroidJUnit4.class)
public class QuotesTest extends BaseTest {

    @Before
    public void launch() {
        launchApp();
    }

    private void login() {
        waitForView(R.id.login_edit_text, 15_000);
        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());
        waitForView(R.id.all_news_text_view, 15_000);
    }

    @Test
    @Description("TC-QUOTES-01: Отображение и навигация по цитатам")
    public void testQuotesDisplay() {
        login();
        new QuotesPage().clickQuotesIcon();
        waitForView(R.id.our_mission_item_list_recycler_view, 15_000);
        new QuotesPage().checkQuotesScreenDisplayed();
    }

    @Test
    @Description("TC-QUOTES-02: Разворачивание цитаты")
    public void testQuoteExpand() {
        login();
        new QuotesPage().clickQuotesIcon();
        waitForView(R.id.our_mission_item_list_recycler_view, 15_000);
        new QuotesPage().checkQuotesScreenDisplayed();

        new QuotesPage().clickFirstQuoteCard();
        new QuotesPage().checkFirstQuoteDescriptionDisplayed();

        new QuotesPage().clickFirstQuoteCard();
        new QuotesPage().checkFirstQuoteDescriptionNotDisplayed();
    }
}