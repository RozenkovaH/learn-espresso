package com.example.myawesomeapp.element

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R
import org.hamcrest.CoreMatchers.allOf
import org.hamcrest.Matcher

object HomeScreenElements {
    fun homeFragmentText() =
        allOf(
            withId(R.id.text_home),
            withText("This is home Fragment"),
        )

    fun openDrawerButton() = withContentDescription("Open navigation drawer")

    fun toolbar() = withId(R.id.toolbar)
}
