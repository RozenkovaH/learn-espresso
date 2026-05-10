package com.example.myawesomeapp.step

import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import com.example.myawesomeapp.element.NotificationElement

class NotificationStep {
    private val notificationElement = NotificationElement()

    fun checkNotificationFabTextIsDisplayed() {
        notificationElement.notificationFabText()
            .check(matches(isDisplayed()))
    }

    fun swipeNotificationFabText() {
        notificationElement.notificationFabText()
            .perform(swipeRight())
    }

    fun checkNotificationFabNotExist() {
        notificationElement.notificationFabText()
            .check(doesNotExist())
    }

    fun checkGalleryNotificationTextIsDisplayed(position: String) {
        notificationElement.notificationText("Item #$position clicked successfully!")
            .check(matches(isDisplayed()))
    }

}