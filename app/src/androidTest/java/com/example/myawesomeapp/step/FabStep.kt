package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.FabElement

class FabStep {

    private val fabElement = FabElement()

    fun checkFabIsDisplayed() {
        fabElement.fabButton()
            .check(matches(isDisplayed()))
    }

    fun clickFab() {
        fabElement.fabButton()
            .perform(click())
    }
}