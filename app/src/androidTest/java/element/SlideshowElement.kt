package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.example.myawesomeapp.R

class SlideshowElement {

    fun toolbar(): ViewInteraction {
        return onView(withId(R.id.toolbar))
    }

    fun slideshowText(): ViewInteraction {
        return onView(withId(R.id.text_slideshow))
    }
}