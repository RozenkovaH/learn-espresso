package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import com.example.myawesomeapp.R
import org.hamcrest.CoreMatchers.containsString
import org.hamcrest.core.AllOf.allOf

class MenuElement {

    fun userAvatar(): ViewInteraction {
        return onView(
            allOf(
                withClassName(containsString("ImageView")),
                withContentDescription(R.string.nav_header_desc)
            )
        )
    }

    fun username(): ViewInteraction {
        return onView(withText(R.string.nav_header_title))
    }

    fun userEmail(): ViewInteraction {
        return onView(withText(R.string.nav_header_subtitle))
    }

    fun homeMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_home),
                isDescendantOfA(withId(R.id.nav_view)) // ← ID NavigationView
            )
        )
    }

    fun galleryMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_gallery),
                isDescendantOfA(withId(R.id.nav_view)) // ← ID NavigationView
            )
        )
    }

    fun slideshowMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_slideshow),
                isDescendantOfA(withId(R.id.nav_view)) // ← ID NavigationView
            )
        )
    }
}