package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.MainScreenElement
import com.example.myawesomeapp.element.ToolbarElement

class MainScreenStep {
    private val mainElement = MainScreenElement()
    private val toolbarElement = ToolbarElement()

    fun checkMainScreenTextIsDisplayed() {
        mainElement.mainScreenText()
            .check(matches(isDisplayed()))
    }

    fun openNavigationMenu() {
        mainElement.navigationMenuButton().check(matches(isDisplayed()))
        mainElement.navigationMenuButton().perform(click())
    }

    fun checkGreenButtonIsDisplayed() {
        mainElement.greenButton()
            .check(matches(isDisplayed()))
    }

    fun clickGreenButton() {
        mainElement.greenButton().check(matches(isDisplayed()))
        mainElement.greenButton().perform(click())
    }

    fun checkNotificationIsDisplayed() {
        mainElement.notification().check(matches(isDisplayed()))
    }

    fun swipeNotification() {
        mainElement.notificationContainer().perform(swipeRight())
    }

    fun checkNotificationIsGone() {
        Thread.sleep(1000) // Пауза для исчезновения нотификации
        mainElement.notification().check(doesNotExist())
    }

    fun checkMainScreenIsDisplayed() {
        toolbarElement.homeTitle()
            .check(matches(isDisplayed()))
    }
}