package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.ToolbarElement


class ToolbarStep {
    private val toolbarElement = ToolbarElement()

    fun clickToolbarMenuButton() {
        toolbarElement.toolbarMenuButton()
            .perform(click())
    }
    fun checkToolbarMenuButtonIsDisplayed() {
        toolbarElement.toolbarMenuButton()
            .check(matches(isDisplayed()))
    }
    fun checkToolbarTextIsDisplayed() {
        toolbarElement.toolbarText()
            .check(matches(isDisplayed()))
    }
    fun checkToolbarOptionButtonIsDisplayed() {
        toolbarElement.toolbarOptionButton()
            .check(matches(isDisplayed()))
    }
}