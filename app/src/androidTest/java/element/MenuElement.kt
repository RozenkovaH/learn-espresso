package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.core.AllOf.allOf
import org.hamcrest.CoreMatchers.containsString

class MenuElement {

    fun userAvatar(): ViewInteraction {
        return onView(
            allOf(
                withClassName(containsString("ImageView")),
                withContentDescription("Navigation header")
            )
        )
    }

    fun username(): ViewInteraction {
        return onView(withText("Android Studio"))
    }

    fun userEmail(): ViewInteraction {
        return onView(withText("android.studio@android.com"))
    }

    fun homeMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withClassName(containsString("CheckedTextView")), // ← Точный класс!
                withText("Home")
            )
        )
    }

    fun galleryMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withClassName(containsString("CheckedTextView")),
                withText("Gallery")
            )
        )
    }

    fun slideshowMenuItem(): ViewInteraction {
        return onView(
            allOf(
                withClassName(containsString("CheckedTextView")),
                withText("Slideshow")
            )
        )
    }
}