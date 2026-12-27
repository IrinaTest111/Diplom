package ru.edu.qamid;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Context;
import android.os.SystemClock;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.IdlingPolicies;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.UiDevice;

import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.android.testing.HiltAndroidRule;
import dagger.hilt.android.testing.HiltAndroidTest;
import dagger.hilt.components.SingletonComponent;

import io.qameta.allure.Step;
import io.qameta.allure.android.runners.AllureAndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.runner.RunWith;

import ru.edu.qamid.auth.AppAuth;
import ru.edu.qamid.ui.AppActivity;

import java.util.concurrent.TimeUnit;

@HiltAndroidTest
@RunWith(AllureAndroidJUnit4.class)
public abstract class BaseTest {

    @Rule
    public HiltAndroidRule hiltRule = new HiltAndroidRule(this);

    protected ActivityScenario<AppActivity> scenario;

    @EntryPoint
    @InstallIn(SingletonComponent.class)
    public interface AuthEntryPoint {
        AppAuth appAuth();
    }

    @Before
    public void setUp() {
        hiltRule.inject();
        IdlingPolicies.setMasterPolicyTimeout(30, TimeUnit.SECONDS);
        IdlingPolicies.setIdlingResourceTimeout(30, TimeUnit.SECONDS);
    }

    @Step("Авторизация в приложении (login2 / password2)")
    protected void loginAsAdmin() {
        waitForView(R.id.login_edit_text, 15_000);
        onView(withId(R.id.login_edit_text)).perform(replaceText("login2"), closeSoftKeyboard());
        onView(withId(R.id.password_edit_text)).perform(replaceText("password2"), closeSoftKeyboard());
        onView(withId(R.id.enter_button)).perform(click());
    }

    @Step("Сброс сессии (AppAuth + SharedPreferences)")
    protected void clearSessionIfNeeded() {
        try {
            Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();

            AppAuth appAuth = EntryPointAccessors
                    .fromApplication(context, AuthEntryPoint.class)
                    .appAuth();
            appAuth.setAuthState(null);

            context.getSharedPreferences("auth", Context.MODE_PRIVATE)
                    .edit()
                    .clear()
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    @Step("Запуск приложения")
    protected void launchApp() {
        clearSessionIfNeeded();
        scenario = ActivityScenario.launch(AppActivity.class);
    }

    @Step("Ожидание появления элемента с id: {id}")
    protected void waitForView(int id, long timeoutMs) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            try {
                onView(withId(id)).check(matches(isDisplayed()));
                return;
            } catch (Throwable ignored) {
                SystemClock.sleep(200);
            }
        }
        throw new AssertionError("Элемент с id " + id + " не появился за " + timeoutMs + " мс");
    }

    @Step("Повернуть экран в ландшафтную ориентацию")
    protected void rotateToLandscape() {
        try {
            UiDevice device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
            device.setOrientationLeft();
        } catch (Throwable ignored) {
        }
    }

    @Step("Вернуть портретную ориентацию")
    protected void rotateToPortrait() {
        try {
            UiDevice device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
            device.setOrientationNatural();
        } catch (Throwable ignored) {
        }
    }

    @Step("Ожидание появления текста: {text}")
    protected void waitForText(String text, long timeoutMs) {
        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeoutMs) {
            try {
                onView(withText(text)).check(matches(isDisplayed()));
                return;
            } catch (Throwable ignored) {
                SystemClock.sleep(200);
            }
        }
        throw new AssertionError("Текст \"" + text + "\" не появился за " + timeoutMs + " мс");
    }
}