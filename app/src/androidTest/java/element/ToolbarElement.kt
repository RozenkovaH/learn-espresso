package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf

class ToolbarElement {

    fun toolbar(): ViewInteraction {
        return onView(withId(R.id.toolbar))
    }

    // Только элементы тулбара (заголовки)
    fun homeTitle(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_home),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun galleryTitle(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_gallery),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun slideshowTitle(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_slideshow),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun titleWithText(title: String): ViewInteraction {
        return onView(
            allOf(
                withText(title),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun optionsButton(): ViewInteraction {
        return onView(
            allOf(
                withContentDescription("Ещё"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun menuButton(): ViewInteraction {
        return onView(
            allOf(
                withContentDescription(R.string.navigation_drawer_open),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }
}