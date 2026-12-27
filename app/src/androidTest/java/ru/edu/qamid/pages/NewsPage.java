package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.swipeDown;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.any;

import android.view.View;
import android.widget.TextView;

import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.contrib.RecyclerViewActions;

import org.hamcrest.Matcher;

import io.qameta.allure.Step;
import ru.edu.qamid.R;

public class NewsPage {

    @Step("Нажать кнопку ALL NEWS")
    public NewsPage clickAllNews() {
        onView(withId(R.id.all_news_text_view)).perform(click());
        return this;
    }

    @Step("Проверить, что открылся список новостей")
    public NewsPage checkNewsListDisplayed() {
        onView(withId(R.id.news_list_recycler_view)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Нажать на иконку редактирования (Карандаш)")
    public NewsPage clickEditButton() {
        onView(withId(R.id.news_edit_button)).perform(click());
        return this;
    }

    @Step("Проверить, что открылась панель управления новостями")
    public NewsPage checkControlPanelDisplayed() {
        onView(withId(R.id.news_list_recycler_view)).check(matches(isDisplayed()));
        return this;
    }


    @Step("Проверить, что карточка новости отображается")
    public NewsPage checkNewsCardDisplayed() {
        onView(withId(R.id.news_list_recycler_view)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Нажать на иконку сортировки")
    public NewsPage clickSortButton() {
        onView(withId(R.id.news_sort_button)).perform(click());
        return this;
    }

    @Step("Нажать на иконку фильтра")
    public NewsPage clickFilterButton() {
        onView(withId(R.id.news_filter_button)).perform(click());
        return this;
    }

    @Step("Проверить, что открылась панель фильтров")
    public NewsPage checkFilterPanelDisplayed() {
        onView(withId(R.id.filter_news_apply_button)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Нажать кнопку FILTER")
    public NewsPage clickApplyFilter() {
        onView(withId(R.id.filter_news_apply_button)).perform(click());
        return this;
    }

    @Step("Нажать на кнопку «+» (создать новость)")
    public NewsPage clickAddNews() {
        onView(withId(R.id.add_news_image_view)).perform(click());
        return this;
    }

    @Step("Проверить, что открылась форма создания новости")
    public NewsPage checkCreateFormDisplayed() {
        onView(withId(R.id.news_title_edit_text)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Нажать кнопку SAVE")
    public NewsPage clickSave() {
        onView(withId(R.id.news_save_button)).perform(click());
        return this;
    }

    @Step("Ввести категорию новости: {category}")
    public NewsPage selectCategory(String category) {
        onView(withId(R.id.news_category_auto_complete)).perform(replaceText(category), closeSoftKeyboard());
        return this;
    }

    @Step("Ввести заголовок новости: {title}")
    public NewsPage enterTitle(String title) {
        onView(withId(R.id.news_title_edit_text)).perform(replaceText(title), closeSoftKeyboard());
        return this;
    }

    @Step("Ввести описание новости: {description}")
    public NewsPage enterDescription(String description) {
        onView(withId(R.id.news_description_edit_text)).perform(replaceText(description), closeSoftKeyboard());
        return this;
    }

    @Step("Ввести дату публикации: {date}")
    public NewsPage enterPublicationDate(String date) {
        onView(withId(R.id.news_publish_date_edit_text)).perform(replaceText(date), closeSoftKeyboard());
        return this;
    }

    @Step("Ввести время публикации: {time}")
    public NewsPage enterPublicationTime(String time) {
        onView(withId(R.id.news_publish_time_edit_text)).perform(replaceText(time), closeSoftKeyboard());
        return this;
    }

    @Step("Нажать кнопку CANCEL (отменить создание)")
    public NewsPage clickCancel() {
        onView(withId(R.id.news_cancel_button)).perform(click());
        return this;
    }

    @Step("Нажать на иконку редактирования у карточки с заголовком: {title}")
    public NewsPage clickEditNewsCard(String title) {
        onView(withId(R.id.news_list_recycler_view))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(title))));

        onView(allOf(
                withId(R.id.news_item_edit_image_view),
                isDescendantOfA(allOf(
                        withId(R.id.news_item_material_card_view),
                        hasDescendant(withText(title))
                ))
        )).perform(click());
        return this;
    }

    @Step("Нажать на иконку удаления у карточки с заголовком: {title}")
    public NewsPage clickDeleteNewsCard(String title) {
        onView(withId(R.id.news_list_recycler_view))
                .perform(RecyclerViewActions.scrollTo(hasDescendant(withText(title))));

        onView(allOf(
                withId(R.id.news_item_delete_image_view),
                isDescendantOfA(allOf(
                        withId(R.id.news_item_material_card_view),
                        hasDescendant(withText(title))
                ))
        )).perform(click());
        return this;
    }

    @Step("Обновить список новостей")
    public NewsPage refreshNewsList() {
        onView(withId(R.id.news_list_recycler_view)).perform(swipeDown());
        return this;
    }

    @Step("Получить заголовок первой новости в списке")
    public String getFirstNewsTitle() {
        final String[] title = {null};
        onView(withId(R.id.news_list_recycler_view))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0,
                        new ViewAction() {
                            @Override
                            public Matcher<View> getConstraints() {
                                return any(View.class);
                            }

                            @Override
                            public String getDescription() {
                                return "Получить заголовок первой новости";
                            }

                            @Override
                            public void perform(UiController uiController, View view) {
                                TextView tv = view.findViewById(R.id.news_item_title_text_view);
                                if (tv != null) {
                                    title[0] = tv.getText().toString();
                                }
                            }
                        }));
        return title[0];
    }
}