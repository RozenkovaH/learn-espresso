package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.withText

class SnackbarElement {

    fun snackbarMessage(text: String) = onView(withText(text))

    fun defaultSnackbarMessage() = snackbarMessage("Replace with your own action")
}