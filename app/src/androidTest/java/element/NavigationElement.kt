package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.Matchers.allOf
import com.google.android.material.R.id.design_menu_item_text

class NavigationElement {
    fun slideshowMenuItem(): ViewInteraction {
        return onView(withText("Slideshow"))
    }
    fun galleryMenuItem(): ViewInteraction {
        return onView(allOf(
            withText("Gallery"),
            withId(design_menu_item_text),
            isDisplayed()
        ))
    }

    fun homeMenuItem(): ViewInteraction {
        return onView(withText("Home"))
    }
}