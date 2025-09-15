package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.R
import org.hamcrest.Matchers.allOf

class NavigationElement {
    fun slideshowMenuItem(): ViewInteraction {
        return onView(withText(R.string.menu_slideshow))
    }

    fun galleryMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText(R.string.menu_gallery),
                isDisplayed()
            )
        )
    }

    fun homeMenuItem(): ViewInteraction {
        return onView(withText(R.string.menu_home))
    }
}