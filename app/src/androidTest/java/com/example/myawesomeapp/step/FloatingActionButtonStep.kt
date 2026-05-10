package com.example.myawesomeapp.step

import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.FloatingActionButtonElement
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.action.ViewActions.click

class FloatingActionButtonStep {
    private val floatingActionButtonElement = FloatingActionButtonElement()

    fun checkFloatingActionButtonIsDisplayed() {
        floatingActionButtonElement.floatingActionButton()
            .check(matches(isDisplayed()))
    }

    fun clickFloatingActionButton() {
        floatingActionButtonElement.floatingActionButton()
            .perform(click())
    }
}