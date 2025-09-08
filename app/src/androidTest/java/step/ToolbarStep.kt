package com.example.myawesomeapp.step

import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.ToolbarElement

class ToolbarStep {
    private val toolbarElement = ToolbarElement()

    fun checkToolbarIsDisplayed() {
        toolbarElement.toolbar().check(matches(isDisplayed()))
    }

    fun checkTitleIsDisplayed() {
        toolbarElement.homeTitle().check(matches(isDisplayed()))
    }

    fun checkOptionsButtonIsDisplayed() {
        toolbarElement.optionsButton().check(matches(isDisplayed()))
    }

    fun checkAllToolbarElements() {
        checkToolbarIsDisplayed()
        checkTitleIsDisplayed()
        checkOptionsButtonIsDisplayed()
    }
}