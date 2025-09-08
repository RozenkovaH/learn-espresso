package com.example.myawesomeapp.step

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.MainScreenElement
import com.example.myawesomeapp.element.ToolbarElement
import androidx.test.espresso.matcher.ViewMatchers.isRoot

class MainScreenStep {
    private val mainElement = MainScreenElement()
    private val toolbarElement = ToolbarElement()

    fun checkMainScreenTextIsDisplayed(){
        mainElement.mainScreenText()
            .check(matches(isDisplayed()))
    }
    fun openNavigationMenu() {
        mainElement.navigationMenuButton()
            .perform(click())
    }
    fun checkGreenButtonIsDisplayed(): MainScreenStep {
        mainElement.greenButton().check(matches(isDisplayed()))
        return this
    }

    fun clickGreenButton(): MainScreenStep {
        mainElement.greenButton().perform(click())
        return this
    }

    fun checkNotificationIsDisplayed(): MainScreenStep {
        mainElement.notification().check(matches(isDisplayed()))
        return this
    }

    fun swipeNotification(): MainScreenStep {
        mainElement.notificationContainer().perform(swipeRight())
        return this
    }

    fun checkNotificationIsGone(): MainScreenStep {
        Thread.sleep(1000) // Пауза для исчезновения нотификации
        mainElement.notification().check(doesNotExist())
        return this
    }
    // ДОБАВЛЕНО ДЛЯ GALLERY ТЕСТА ↓
    fun checkMainScreenIsDisplayed() {
        toolbarElement.homeTitle()
            .check(matches(isDisplayed()))
    }

    fun tapOutsideMenu() {
        // Тап вне меню для его закрытия
        onView(isRoot()).perform(click())
    }

    fun checkMenuButtonIsDisplayed() {
        toolbarElement.menuButton()
            .check(matches(isDisplayed()))
    }

    fun checkOptionsButtonIsDisplayed() {
        toolbarElement.optionsButton()
            .check(matches(isDisplayed()))
    }
    // ДОБАВЛЕНО ДЛЯ GALLERY ТЕСТА ↑
}