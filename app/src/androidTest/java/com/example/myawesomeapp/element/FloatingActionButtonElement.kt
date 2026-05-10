package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf

class FloatingActionButtonElement {
    fun floatingActionButton(): ViewInteraction {
        return onView(
            allOf(
                withId(R.id.fab),
                withContentDescription("Floating action button"))
            )
    }
}