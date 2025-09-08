package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.MenuElement

class MenuStep {
    private val menuElement = MenuElement()

    fun checkUserAvatarIsDisplayed() {
        menuElement.userAvatar().check(matches(isDisplayed()))
    }

    fun checkUsernameIsDisplayed() {
        menuElement.username().check(matches(isDisplayed()))
    }

    fun checkUserEmailIsDisplayed() {
        menuElement.userEmail().check(matches(isDisplayed()))
    }

    fun checkHomeMenuItemIsDisplayed() {
        menuElement.homeMenuItem().check(matches(isDisplayed()))
    }

    fun checkGalleryMenuItemIsDisplayed() {
        menuElement.galleryMenuItem().check(matches(isDisplayed()))
    }

    fun checkSlideshowMenuItemIsDisplayed() {
        menuElement.slideshowMenuItem().check(matches(isDisplayed()))
    }

    fun clickHomeMenuItem() {
        menuElement.homeMenuItem().perform(click())
    }

    fun checkAllMenuItemsAreDisplayed() {
        checkUserAvatarIsDisplayed()
        checkUsernameIsDisplayed()
        checkUserEmailIsDisplayed()
        checkHomeMenuItemIsDisplayed()
        checkGalleryMenuItemIsDisplayed()
        checkSlideshowMenuItemIsDisplayed()
    }
}