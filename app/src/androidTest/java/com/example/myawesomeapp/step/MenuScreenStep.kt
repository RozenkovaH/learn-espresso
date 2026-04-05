package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import com.example.myawesomeapp.element.MenuScreenElement


class MenuScreenStep {
    private val menuScreenElement = MenuScreenElement()

    fun clickSlideshowButton() {
        menuScreenElement.slideshowButton()
            .perform(click())
    }
}