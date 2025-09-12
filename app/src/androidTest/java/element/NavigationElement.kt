package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.google.android.material.R.id.design_menu_item_text
import org.hamcrest.Matchers.allOf

class NavigationElement {
    fun slideshowMenuItem(): ViewInteraction {
        return onView(withText("Slideshow"))//Необходимо использовать строковый ресурс при возможности R.string.menu_slideshow
    }

    fun galleryMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withText("Gallery"), //Необходимо использовать строковый ресурс при возможности R.string.menu_gallery
                withId(design_menu_item_text),
                isDisplayed()
            )
        )
    }

    fun homeMenuItem(): ViewInteraction {
        return onView(withText("Home"))//Необходимо использовать строковый ресурс при возможности R.string.menu_home
    }
}