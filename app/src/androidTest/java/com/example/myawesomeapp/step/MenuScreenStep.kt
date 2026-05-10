package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isChecked
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.MenuScreenElement


class MenuScreenStep {
    private val menuScreenElement = MenuScreenElement()

    fun checkAvatarIsDisplayed() {
        menuScreenElement.avatar()
            .check(matches(isDisplayed()))
    }
    fun checkHeaderTitleIsDisplayed() {
        menuScreenElement.headerTitle()
            .check(matches(isDisplayed()))
    }
    fun checkHeaderSubtitleIsDisplayed() {
        menuScreenElement.headerSubtitle()
            .check(matches(isDisplayed()))
    }
    fun checkHomeButtonIsDisplayed() {
        menuScreenElement.homeButton()
            .check(matches(isDisplayed()))
    }
    fun clickHomeButton() {
        menuScreenElement.homeButton()
            .perform(click())
    }
    fun checkGalleryButtonIsDisplayed() {
        menuScreenElement.galleryButton()
            .check(matches(isDisplayed()))
    }
    fun clickGalleryButton() {
        menuScreenElement.galleryButton()
            .perform(click())
    }
    fun checkGalleryButtonIsChecked() {
        menuScreenElement.galleryButton()
            .check(matches(isChecked()))
    }
    fun checkSlideshowButtonIsDisplayed() {
        menuScreenElement.slideshowButton()
            .check(matches(isDisplayed()))
    }
    fun clickSlideshowButton() {
        menuScreenElement.slideshowButton()
            .perform(click())
    }
}