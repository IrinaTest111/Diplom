package ru.edu.qamid.tests;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.containsString;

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
import ru.edu.qamid.pages.NewsPage;


@HiltAndroidTest
@Epic("Новости")
@Feature("Список новостей и панель управления")
@RunWith(AndroidJUnit4.class)
public class NewsTest extends BaseTest {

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

    private void openControlPanel() {
        new NewsPage().clickAllNews();
        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().clickEditButton();
        waitForView(R.id.news_list_recycler_view, 15_000);
    }

    @Test
    @Description("TC-NEWS-01: Переход в список новостей")
    public void testNewsListNavigation() {
        login();
        new NewsPage().clickAllNews();
        new NewsPage().checkNewsListDisplayed();
    }

    @Test
    @Description("TC-NEWS-02: Обновление списка новостей (REFRESH)")
    public void testRefreshNewsList() {
        login();
        new NewsPage().clickAllNews();
        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().refreshNewsList();
        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().checkNewsListDisplayed();
    }

    @Test
    @Description("TC-NEWS-03: Переход в панель управления")
    public void testControlPanelNavigation() {
        login();
        new NewsPage().clickAllNews();
        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().clickEditButton();
        new NewsPage().checkControlPanelDisplayed();
    }

    @Test
    @Description("TC-NEWS-04: Отображение и сворачивание карточки")
    public void testNewsCardDisplay() {
        login();
        openControlPanel();
        new NewsPage().checkNewsCardDisplayed();
    }

    @Test
    @Description("TC-NEWS-05: Сортировка новостей")
    public void testNewsSorting() {
        login();
        openControlPanel();
        new NewsPage().clickSortButton();
        new NewsPage().checkNewsCardDisplayed();
    }

    @Test
    @Description("TC-NEWS-06: Фильтрация новостей")
    public void testNewsFiltering() {
        login();
        openControlPanel();
        new NewsPage().clickFilterButton();
        new NewsPage().checkFilterPanelDisplayed();
        new NewsPage().clickApplyFilter();
        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().checkNewsCardDisplayed();
    }

    @Test
    @Description("TC-NEWS-07: Отображение статуса новости (ACTIVE / NOT ACTIVE)")
    public void testStatusDisplay() {
        login();
        openControlPanel();

        String existingTitle = new NewsPage().getFirstNewsTitle();

        onView(allOf(
                anyOf(withText("ACTIVE"), withText("NOT ACTIVE")),
                isDescendantOfA(allOf(
                        withId(R.id.news_item_material_card_view),
                        hasDescendant(withText(existingTitle))
                ))
        )).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-NEWS-08: Успешное создание новости")
    public void testCreateNewsSuccess() {
        login();
        openControlPanel();
        new NewsPage().clickAddNews();
        waitForView(R.id.news_title_edit_text, 15_000);

        String uniqueTitle = "Автотест новость " + System.currentTimeMillis();
        String today = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date());

        new NewsPage()
                .selectCategory("Объявление")
                .enterTitle(uniqueTitle)
                .enterDescription("Описание автотестовой новости")
                .enterPublicationDate(today)
                .enterPublicationTime("12:00");

        new NewsPage().clickSave();
        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().refreshNewsList();
        waitForText(uniqueTitle, 15_000);

        onView(withText(uniqueTitle)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-NEWS-09: Отображение даты создания новости")
    public void testCreationDateDisplay() {
        login();
        openControlPanel();

        String existingTitle = new NewsPage().getFirstNewsTitle();

        String expectedYear = new java.text.SimpleDateFormat("yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date());

        onView(allOf(
                withId(R.id.news_item_create_date_text_view),
                isDescendantOfA(allOf(
                        withId(R.id.news_item_material_card_view),
                        hasDescendant(withText(existingTitle))
                ))
        )).check(matches(withText(containsString(expectedYear))));
    }

    @Test
    @Description("TC-NEWS-10: Создание новости с пустыми полями")
    public void testCreateNewsEmptyFields() {
        login();
        openControlPanel();
        new NewsPage().clickAddNews();
        waitForView(R.id.news_title_edit_text, 15_000);
        new NewsPage().clickSave();
        new NewsPage().checkCreateFormDisplayed();
    }

    @Test
    @Description("TC-NEWS-11: Отмена создания новости")
    public void testCancelCreateNews() {
        login();
        openControlPanel();
        new NewsPage().clickAddNews();
        waitForView(R.id.news_title_edit_text, 15_000);

        String uniqueTitle = "Отменённая новость " + System.currentTimeMillis();
        String today = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault())
                .format(new java.util.Date());

        new NewsPage()
                .selectCategory("Объявление")
                .enterTitle(uniqueTitle)
                .enterDescription("Описание отменённой новости")
                .enterPublicationDate(today)
                .enterPublicationTime("12:00");

        new NewsPage().clickCancel();
        onView(withId(android.R.id.button1)).perform(click());
        waitForView(R.id.news_list_recycler_view, 15_000);
        onView(withText(uniqueTitle)).check(doesNotExist());
    }

    @Test
    @Description("TC-NEWS-12: Успешное редактирование новости")
    public void testEditNews() {
        login();
        openControlPanel();

        String existingTitle = new NewsPage().getFirstNewsTitle();
        new NewsPage().clickEditNewsCard(existingTitle);
        waitForView(R.id.news_title_edit_text, 15_000);

        String newTitle = "Отредактированная новость " + System.currentTimeMillis();
        new NewsPage().enterTitle(newTitle);
        new NewsPage().clickSave();

        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().refreshNewsList();
        waitForText(newTitle, 15_000);

        onView(withText(newTitle)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-NEWS-13: Отмена удаления новости")
    public void testCancelDeleteNews() {
        login();
        openControlPanel();

        String existingTitle = new NewsPage().getFirstNewsTitle();
        new NewsPage().clickDeleteNewsCard(existingTitle);
        onView(withId(android.R.id.button2)).perform(click());

        waitForView(R.id.news_list_recycler_view, 15_000);
        onView(withText(existingTitle)).check(matches(isDisplayed()));
    }

    @Test
    @Description("TC-NEWS-14: Успешное удаление новости")
    public void testDeleteNewsSuccess() {
        login();
        openControlPanel();

        String existingTitle = new NewsPage().getFirstNewsTitle();
        new NewsPage().clickDeleteNewsCard(existingTitle);
        onView(withId(android.R.id.button1)).perform(click());

        waitForView(R.id.news_list_recycler_view, 15_000);
        new NewsPage().refreshNewsList();
        onView(withText(existingTitle)).check(doesNotExist());
    }
}