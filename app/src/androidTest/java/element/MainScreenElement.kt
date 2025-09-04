package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R
import org.hamcrest.core.AllOf.allOf

class MainScreenElement {

    fun mainScreenText(): ViewInteraction {
        return onView(
            allOf(
                withId(R.id.text_home),
                withText("This is home Fragment")
            )
        )
    }

    fun navigationMenuButton(): ViewInteraction {
    return onView(withContentDescription("Открыть панель навигации"))
    }
}