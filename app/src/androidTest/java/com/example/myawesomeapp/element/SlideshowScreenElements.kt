@file:Suppress("ktlint:standard:no-wildcard-imports")

package com.example.myawesomeapp.element

import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R
import org.hamcrest.CoreMatchers.allOf

object SlideshowScreenElements {
    fun slideshowFragmentText() =
        allOf(
            withId(R.id.text_slideshow),
            withText("This is slideshow Fragment"),
        )

    fun toolbarTitle() =
        allOf(
            isDescendantOfA(withId(R.id.toolbar)),
            withText(R.string.menu_slideshow),
        )
}
