package com.example.myawesomeapp.util

import android.view.View
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction
import androidx.test.espresso.matcher.ViewMatchers.isEnabled
import org.hamcrest.Matcher

// Клик через View.performClick(): не требует 90%-видимости, в отличие от ViewActions.click().
// Нужен, когда вью гарантированно в иерархии и кликабельна, но физически перекрыта (toolbar и т.п.).
// loopMainThreadForAtLeast(300): даём время Snackbar-у заменить предыдущий и подцепиться к иерархии,
// потому что loopMainThreadUntilIdle() игнорирует отложенные (postDelayed) сообщения SnackbarManager.
fun performClickAction(): ViewAction = object : ViewAction {
    override fun getConstraints(): Matcher<View> = isEnabled()
    override fun getDescription(): String = "click via View.performClick()"
    override fun perform(uiController: UiController, view: View) {
        view.performClick()
        uiController.loopMainThreadForAtLeast(300)
    }
}
