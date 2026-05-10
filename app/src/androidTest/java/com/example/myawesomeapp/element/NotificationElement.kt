package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withText

class NotificationElement {
    fun notificationFabText(): ViewInteraction {
        return onView(withText("Replace with your own action"))
    }
    fun notificationText(notificationText: String): ViewInteraction {
        return onView(withText(notificationText))
    }
}