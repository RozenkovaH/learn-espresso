package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf

class MenuScreenElement {
    fun avatar(): ViewInteraction {
        return onView(
            allOf(
                withId(R.id.imageView),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
    fun headerTitle(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.nav_header_title),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
    fun headerSubtitle(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.nav_header_subtitle),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
    fun homeButton(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_home),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
    fun galleryButton(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_gallery),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
    fun slideshowButton(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_slideshow),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
}