package com.example.myawesomeapp.step

import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.element.SlideshowElement

class SlideshowStep {
    private val slideshowElement = SlideshowElement()

    fun checkToolbarHasTitle(title: String) {
        slideshowElement.toolbar()
            .check(matches(hasDescendant(withText(title))))
    }

    fun checkSlideshowTextIsDisplayed(expectedText: String) {
        slideshowElement.slideshowText()
            .check(matches(withText(expectedText)))
    }
}