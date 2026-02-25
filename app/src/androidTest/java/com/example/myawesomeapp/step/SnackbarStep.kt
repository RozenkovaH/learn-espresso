package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.SnackbarElement
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.Espresso.onView

class SnackbarStep {

    private val snackbarElement = SnackbarElement()


    fun checkDefaultSnackbarIsDisplayed() {
        snackbarElement.defaultSnackbarMessage()
            .check(matches(isDisplayed()))
    }

    fun dismissDefaultSnackbarBySwipe() {
        snackbarElement.defaultSnackbarMessage()
            .perform(swipeRight())
    }

    fun checkDefaultSnackbarDoesNotExist() {
        snackbarElement.defaultSnackbarMessage()
            .check(doesNotExist())
    }

    fun waitForSnackbarDismiss(timeMillis: Long = 1000) {
        Thread.sleep(timeMillis)
    }

    fun checkSnackbarWithTextIsDisplayed(text: String) {
        onView(withText(text))
            .check(matches(isDisplayed()))
    }

    fun checkItemClickedSnackbar(itemNumber: Int) {
        checkSnackbarWithTextIsDisplayed("Item #$itemNumber clicked successfully!")
    }
}