package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.MenuElement

class MenuStep {
    private val menuElement = MenuElement()

    fun checkHomeMenuItemIsDisplayed() {
        menuElement.homeMenuItem()
            .check(matches(isDisplayed()))
    }

    fun checkGalleryMenuItemIsDisplayed() {
        menuElement.galleryMenuItem()
            .check(matches(isDisplayed()))
    }

    fun checkSlideshowMenuItemIsDisplayed() {
        menuElement.slideshowMenuItem()
            .check(matches(isDisplayed()))
    }

    fun checkAllMenuItemsAreDisplayed() {
        checkHomeMenuItemIsDisplayed()
        checkGalleryMenuItemIsDisplayed()
        checkSlideshowMenuItemIsDisplayed()
    }

    fun clickHomeMenuItem() {
        menuElement.homeMenuItem()
            .check(matches(isDisplayed()))
            .perform(click())
    }
}