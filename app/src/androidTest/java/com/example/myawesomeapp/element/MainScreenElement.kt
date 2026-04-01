package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription

class MainScreenElement {

    fun mainScreenText(): ViewInteraction {
        return onView(
            allOf(
                withId(R.id.text_home),
                withText("This is home Fragment")
            )
        ).check(matches(isDisplayed()))

    }

    fun navigationDrawerButton() = onView(withContentDescription("Open navigation drawer"))

    fun navSlideshowMenuItem() = onView(withId(R.id.nav_slideshow))
}



