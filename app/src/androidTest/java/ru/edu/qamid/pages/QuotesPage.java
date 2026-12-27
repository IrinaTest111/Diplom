package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.Matchers.allOf;

import androidx.test.espresso.contrib.RecyclerViewActions;

import io.qameta.allure.Step;
import ru.edu.qamid.R;

public class QuotesPage {

    @Step("Нажать на иконку «Бабочка» (цитаты)")
    public QuotesPage clickQuotesIcon() {
        onView(withId(R.id.our_mission_image_button)).perform(click());
        return this;
    }

    @Step("Проверить, что открылся экран цитат")
    public QuotesPage checkQuotesScreenDisplayed() {
        onView(withId(R.id.our_mission_item_list_recycler_view)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Нажать на первую карточку цитаты")
    public QuotesPage clickFirstQuoteCard() {
        onView(withId(R.id.our_mission_item_list_recycler_view))
                .perform(RecyclerViewActions.actionOnItemAtPosition(0, click()));
        return this;
    }

    @Step("Проверить, что описание первой цитаты отображается")
    public QuotesPage checkFirstQuoteDescriptionDisplayed() {
        onView(allOf(
                withId(R.id.our_mission_item_description_text_view),
                isDisplayed()
        )).check(matches(isDisplayed()));
        return this;
    }

    @Step("Проверить, что описание первой цитаты скрыто")
    public QuotesPage checkFirstQuoteDescriptionNotDisplayed() {
        onView(allOf(
                withId(R.id.our_mission_item_description_text_view),
                isDisplayed()
        )).check(doesNotExist());
        return this;
    }
}