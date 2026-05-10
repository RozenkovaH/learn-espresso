package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.hasSibling
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf

class GalleryScreenElement {
    fun galleryScreenText(): ViewInteraction {
        return onView(
            allOf(
                withText("Gallery"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }
    fun galleryRecycleView() : ViewInteraction {
        return onView(withId(R.id.recycle_view))
    }
    fun galleryItemList(position: Int): ViewInteraction {
        return onView(
            allOf(withId(R.id.item_title),
                hasSibling(
                    allOf(
                        withText(position.toString()),
                        withId(R.id.item_number)
                    )
                )
            )
        )
    }
}

