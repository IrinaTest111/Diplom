package ru.edu.qamid;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;

import dagger.hilt.android.testing.HiltTestApplication;
import io.qameta.allure.android.runners.AllureAndroidJUnitRunner;
import io.qameta.allure.kotlin.junit4.AllureJunit4;

public class HiltTestRunner extends AllureAndroidJUnitRunner {

    @Override
    public void onCreate(Bundle arguments) {
        String listener = arguments.getCharSequence("listener") != null
                ? arguments.getCharSequence("listener") + ","
                : "";
        listener += AllureJunit4.class.getName();
        arguments.putCharSequence("listener", listener);
        super.onCreate(arguments);
    }

    @Override
    public Application newApplication(ClassLoader cl, String className, Context context)
            throws InstantiationException, IllegalAccessException, ClassNotFoundException {
        return super.newApplication(cl, HiltTestApplication.class.getName(), context);
    }
}