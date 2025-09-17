package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.Matchers.allOf
import com.example.myawesomeapp.R
import org.hamcrest.Matchers.containsString
import com.example.myawesomeapp.element.CustomMatchers.withIndex

class GalleryElement {

    fun galleryMenuItem(): ViewInteraction {
        return onView(withText("Gallery"))
    }

    fun galleryList(): ViewInteraction {
        return onView(withId(R.id.recycle_view))
    }

    fun listItemByIndex(index: Int): ViewInteraction {
        return onView(
            withIndex(
                allOf(
                    withId(R.id.item_title),
                    withText("My title"),
                    isDisplayed()
                ),
                index
            )
        )
    }

    fun notificationWithText(text: String): ViewInteraction {
        return onView(allOf(withText(containsString(text)), isDisplayed()))
    }
}