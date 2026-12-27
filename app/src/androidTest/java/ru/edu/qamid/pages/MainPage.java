package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import io.qameta.allure.Step;
import ru.edu.qamid.R;

public class MainPage {

    @Step("Проверить, что отображается иконка профиля")
    public MainPage checkProfileIconDisplayed() {
        onView(withId(R.id.authorization_image_button)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Проверить, что отображается иконка цитат (Бабочка)")
    public MainPage checkOurMissionIconDisplayed() {
        onView(withId(R.id.our_mission_image_button)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Проверить, что отображается иконка гамбургера")
    public MainPage checkMainMenuIconDisplayed() {
        onView(withId(R.id.main_menu_image_button)).check(matches(isDisplayed()));
        return this;
    }

    @Step("Нажать на иконку цитат (Бабочка)")
    public MainPage clickQuotesIcon() {
        onView(withId(R.id.our_mission_image_button)).perform(click());
        return this;
    }

    @Step("Нажать на иконку профиля")
    public MainPage clickProfileIcon() {
        onView(withId(R.id.authorization_image_button)).perform(click());
        return this;
    }
}