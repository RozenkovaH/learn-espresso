package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withParent
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf


class SlideshowScreenElement {

    fun toolbarTitle() = onView(
        allOf(
            withText("Slideshow"),
            withParent(withId(R.id.toolbar))
        )
    )

    fun slideshowText() = onView(
        allOf(
            withId(R.id.text_slideshow),
            withText("This is slideshow Fragment")
        )
    )
}