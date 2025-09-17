package com.example.myawesomeapp.step

import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.element.SlideshowElement
import com.example.myawesomeapp.element.ToolbarElement

class SlideshowStep {
    private val slideshowElement = SlideshowElement()
    private val toolbarElement = ToolbarElement()

    fun checkToolbarHasTitle(title: String) {
        toolbarElement.titleWithText(title)
            .check(matches(isDisplayed()))
    }

    fun checkSlideshowTextIsDisplayed(expectedText: String) {
        slideshowElement.slideshowText()
            .check(matches(withText(expectedText)))
            .check(matches(isDisplayed()))
    }
}