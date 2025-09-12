package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.MenuElement
import com.example.myawesomeapp.element.ToolbarElement

class MenuStep {
    private val toolbarElement = ToolbarElement()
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

    // Добавляем методы для клика по пунктам меню
    fun clickHomeMenuItem() {
        menuElement.homeMenuItem()
            .check(matches(isDisplayed()))
            .perform(click())
    }

    fun clickGalleryMenuItem() {
        menuElement.galleryMenuItem()
            .check(matches(isDisplayed()))
            .perform(click())
    }

    fun clickSlideshowMenuItem() {
        menuElement.slideshowMenuItem()
            .check(matches(isDisplayed()))
            .perform(click())
    }

    // Методы для тулбара
    fun checkToolbarHasTitle(title: String) {
        toolbarElement.titleWithText(title)
            .check(matches(isDisplayed()))
    }
}