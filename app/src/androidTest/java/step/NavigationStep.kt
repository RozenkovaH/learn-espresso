package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.NavigationElement

class NavigationStep {
    private val navigationElement = NavigationElement()

    fun checkSlideshowMenuItemIsDisplayed() {
        navigationElement.slideshowMenuItem()
            .check(matches(isDisplayed()))
    }

    fun clickSlideshowMenuItem() {
        navigationElement.slideshowMenuItem()
            .perform(click())
    }
    // ДОБАВЛЕНО ДЛЯ GALLERY ТЕСТА ↓
    fun checkGalleryMenuItemIsDisplayed() {
        navigationElement.galleryMenuItem()
            .check(matches(isDisplayed()))
    }

    fun clickGalleryMenuItem() {
        navigationElement.galleryMenuItem()
            .perform(click())
    }

    fun clickHomeMenuItem() {
        navigationElement.homeMenuItem()
            .perform(click())
    }
    // ДОБАВЛЕНО ДЛЯ GALLERY ТЕСТА ↑
}
