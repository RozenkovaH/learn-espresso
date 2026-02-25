package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R
import org.hamcrest.Matchers.allOf

class ToolbarElement {

    fun toolbar() = onView(withId(R.id.toolbar))

    fun toolbarTitle(title: String) = onView(
        allOf(
            withParent(withId(R.id.toolbar)),
            withText(title)
        )
    )

    fun toolbarTitleByDescendant(title: String) = onView(
        allOf(
            withText(title),
            isDescendantOfA(withId(R.id.toolbar))
        )
    )

    fun moreOptionsButton() = onView(withContentDescription("More options"))

    fun navigationDrawerButton() = onView(withContentDescription("Open navigation drawer"))
}