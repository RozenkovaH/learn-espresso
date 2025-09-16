package com.example.myawesomeapp.element

import android.view.View
import org.hamcrest.BaseMatcher
import org.hamcrest.Description
import org.hamcrest.Matcher

object CustomMatchers {
    fun withIndex(matcher: Matcher<View>, index: Int): Matcher<View> {
        return object : BaseMatcher<View>() {
            var currentIndex = 0

            override fun describeTo(description: Description) {
                description.appendText("with index: ")
                description.appendValue(index)
                matcher.describeTo(description)
            }

            override fun matches(item: Any): Boolean {
                return matcher.matches(item) && currentIndex++ == index
            }
        }
    }
}