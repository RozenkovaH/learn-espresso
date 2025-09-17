package com.example.myawesomeapp.step

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.swipeUp
import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.espresso.matcher.RootMatchers.isDialog
import com.example.myawesomeapp.element.GalleryElement
import com.example.myawesomeapp.element.ToolbarElement
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.containsString
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.recyclerview.widget.RecyclerView

class GalleryStep {
    private val galleryElement = GalleryElement()
    private val toolbarElement = ToolbarElement()

    fun checkGalleryMenuItemIsDisplayed() {
        galleryElement.galleryMenuItem()
            .check(matches(isDisplayed()))
    }

    fun clickGalleryMenuItem() {
        galleryElement.galleryMenuItem()
            .perform(click())
    }

    fun checkGalleryMenuItemIsChecked() {
        galleryElement.galleryMenuItem()
            .check(matches(isChecked()))
    }

    fun checkGalleryScreenIsDisplayed() {
        toolbarElement.galleryTitle()
            .check(matches(isDisplayed()))

        galleryElement.galleryList()
            .check(matches(isDisplayed()))
    }

    fun checkToolbarTitleChangedFromHomeToGallery() {
        toolbarElement.galleryTitle()
            .check(matches(isDisplayed()))
    }

    fun clickFirstListItem() {
        galleryElement.listItemByIndex(0)
            .perform(click())
    }

    fun checkNotificationIsDisplayed(text: String) {
        onView(withText(text))
            .inRoot(isDialog())
            .check(matches(isDisplayed()))
    }

    fun checkNotificationContainsText(text: String) {
        onView(allOf(withText(containsString(text)), isDisplayed()))
            .check(matches(isDisplayed()))
    }

    fun swipeNotificationRight() {
        galleryElement.notificationWithText("clicked successfully!")
            .perform(swipeRight())
        Thread.sleep(300)
    }

    fun scrollToLastItemAndClick() {
        swipeNotificationRight()
        val lastIndex = 9
            galleryElement.galleryList()
                .perform(
                        RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(lastIndex))
            Thread.sleep(300)
        clickVisibleListItem(6)
    }

    fun clickVisibleListItem(index: Int) {
        galleryElement.listItemByIndex(index)
            .perform(click())
    }
}