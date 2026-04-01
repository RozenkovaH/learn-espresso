package com.example.myawesomeapp.step

import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.SlideshowScreenElement

class SlideshowScreenStep {

    private val slideshowElement = SlideshowScreenElement()

    fun checkToolbarTitleIsDisplayed() {
        slideshowElement.toolbarTitle()
            .check(matches(isDisplayed()))
    }

    fun checkSlideshowTextIsDisplayed() {
        slideshowElement.slideshowText()
            .check(matches(isDisplayed()))
    }
}