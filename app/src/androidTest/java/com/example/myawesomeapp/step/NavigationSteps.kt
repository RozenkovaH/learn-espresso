package com.example.myawesomeapp.step

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import com.example.myawesomeapp.element.HomeScreenElements
import com.example.myawesomeapp.element.NavigationElements

object NavigationSteps {
    fun openNavigationDrawer() {
        onView(HomeScreenElements.openDrawerButton()).perform(click())
        Thread.sleep(300)
    }

    fun navigateToSlideshow() {
        openNavigationDrawer()
        onView(NavigationElements.slideshowMenuItem()).perform(click())
        Thread.sleep(500)
    }
}
