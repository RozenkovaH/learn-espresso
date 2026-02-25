package com.example.myawesomeapp.step

import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.R
import com.example.myawesomeapp.element.GalleryScreenElement
import com.example.myawesomeapp.utils.ViewActions

class GalleryScreenStep {

    private val galleryElement = GalleryScreenElement()

    fun checkToolbarTitleIsDisplayed() {
        galleryElement.toolbarTitle()
            .check(matches(isDisplayed()))
    }

    fun checkRecyclerViewIsDisplayed() {
        galleryElement.recyclerView()
            .check(matches(isDisplayed()))
    }

    fun clickRecyclerViewItem(position: Int) {
        galleryElement.recyclerView()
            .perform(
                RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(
                    position,
                    ViewActions.clickChildViewWithId(R.id.item_title)
                )
            )
    }

    fun scrollToRecyclerViewItem(position: Int) {
        galleryElement.recyclerView()
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(position))
    }

    fun scrollToAndClickRecyclerViewItem(position: Int, waitTimeMillis: Long = 1000) {
        scrollToRecyclerViewItem(position)
        waitForAnimation(waitTimeMillis)
        clickRecyclerViewItem(position)
    }

    private fun waitForAnimation(timeMillis: Long) {
        Thread.sleep(timeMillis)
    }
}