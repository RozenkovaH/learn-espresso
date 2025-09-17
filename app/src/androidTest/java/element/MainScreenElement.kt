package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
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

    fun greenButton(): ViewInteraction {
        return onView(
            allOf(
                withId(R.id.fab),
                isDisplayed()
            )
        )
    }

    fun notification(): ViewInteraction {
        return onView(
            allOf(
                withText("Replace with your own action"),
                isDisplayed()
            )
        )
    }

    fun notificationContainer(): ViewInteraction {
        return onView(withText("Replace with your own action"))
    }
}