package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf

class MenuElement {

    fun homeMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_home),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }

    fun galleryMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_gallery),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }

    fun slideshowMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_slideshow),
                isDescendantOfA(withId(R.id.nav_view))
            )
        )
    }
}