package com.example.myawesomeapp.step

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.HomeScreenElements
import com.example.myawesomeapp.element.SlideshowScreenElements

object VerificationSteps {
    fun verifyHomeScreenIsDisplayed() {
        onView(HomeScreenElements.homeFragmentText()).check(matches(isDisplayed()))
    }

    fun verifySlideshowScreenIsDisplayed() {
        onView(SlideshowScreenElements.slideshowFragmentText()).check(matches(isDisplayed()))
    }

    fun verifyToolbarTitleIsSlideshow() {
        onView(SlideshowScreenElements.toolbarTitle()).check(matches(isDisplayed()))
    }
}
