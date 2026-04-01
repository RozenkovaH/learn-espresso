package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.NavigationDrawerElement
import androidx.test.espresso.matcher.ViewMatchers.isEnabled

class NavigationDrawerStep {

    private val drawerElement = NavigationDrawerElement()

    fun checkUserImageIsDisplayed() {
        drawerElement.userImage()
            .check(matches(isDisplayed()))
    }

    fun checkUserNameIsDisplayed() {
        drawerElement.userName()
            .check(matches(isDisplayed()))
    }

    fun checkUserEmailIsDisplayed() {
        drawerElement.userEmail()
            .check(matches(isDisplayed()))
    }

    fun checkNavHomeMenuItemIsDisplayed() {
        drawerElement.navHomeMenuItem()
            .check(matches(isDisplayed()))
    }

    fun checkNavGalleryMenuItemIsDisplayed() {
        drawerElement.navGalleryMenuItem()
            .check(matches(isDisplayed()))
    }

    fun checkNavSlideshowMenuItemIsDisplayed() {
        drawerElement.navSlideshowMenuItem()
            .check(matches(isDisplayed()))
    }

    fun checkAllMenuItemsAreDisplayed() {
        checkNavHomeMenuItemIsDisplayed()
        checkNavGalleryMenuItemIsDisplayed()
        checkNavSlideshowMenuItemIsDisplayed()
    }

    fun clickNavHomeMenuItem() {
        drawerElement.navHomeMenuItem()
            .perform(click())
    }

    fun checkUserProfileIsDisplayed() {
        checkUserImageIsDisplayed()
        checkUserNameIsDisplayed()
        checkUserEmailIsDisplayed()
    }

    fun openNavigationDrawer() {
        drawerElement.navigationDrawerButton()
            .perform(click())
    }

    fun openGalleryScreen() {
        drawerElement.navGalleryMenuItem()
            .perform(click())
    }

    fun checkGalleryMenuItemIsActive() {
        drawerElement.navGalleryMenuItem()
            .check(matches(isDisplayed()))
            .check(matches(isEnabled()))
    }
}