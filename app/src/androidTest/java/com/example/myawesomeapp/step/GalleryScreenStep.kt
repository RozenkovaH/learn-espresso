package com.example.myawesomeapp.step
import androidx.recyclerview.widget.RecyclerView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import com.example.myawesomeapp.element.GalleryScreenElement
import com.example.myawesomeapp.util.performClickAction

class GalleryScreenStep {
    private val galleryScreenElement = GalleryScreenElement()

    fun checkToolbarGalleryTextIsDisplayed () {
        galleryScreenElement.galleryScreenText()
        .check(matches(isDisplayed()))
    }

    fun checkGalleryRecycleViewIsDisplayed () {
        Thread.sleep(1000)
        galleryScreenElement.galleryRecycleView()
            .check(matches(isDisplayed()))
    }

    fun clickGalleryItemListFirstPosition() {
        galleryScreenElement.galleryItemList(1)
            .check(matches(isDisplayed()))
            .perform(performClickAction())
    }

    fun clickGalleryItemListTenPosition() {
        galleryScreenElement.galleryItemList(10)
            .check(matches(isDisplayed()))
            .perform(performClickAction())
    }

    // RecyclerView частично выходит за нижний край экрана, поэтому swipeUp() не работает —
    // его точка старта (BOTTOM_CENTER) оказывается вне видимой области и жест не доставляется.
    fun swipeGalleryRecycleView () {
        galleryScreenElement.galleryRecycleView()
            .perform(RecyclerViewActions.scrollToPosition<RecyclerView.ViewHolder>(9))
    }
}
