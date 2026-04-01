package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.ToolbarElement

class ToolbarStep {

    private val toolbarElement = ToolbarElement()

    fun checkToolbarIsDisplayed() {
        toolbarElement.toolbar()
            .check(matches(isDisplayed()))
    }

    fun checkToolbarTitle(title: String) {
        toolbarElement.toolbarTitle(title)
            .check(matches(isDisplayed()))
    }

    fun checkToolbarTitleByDescendant(title: String) {
        toolbarElement.toolbarTitleByDescendant(title)
            .check(matches(isDisplayed()))
    }

    fun checkMoreOptionsButtonIsDisplayed() {
        toolbarElement.moreOptionsButton()
            .check(matches(isDisplayed()))
    }

    fun openNavigationDrawer() {
        toolbarElement.navigationDrawerButton()
            .perform(click())
    }
}
