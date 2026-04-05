package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
//import com.example.myawesomeapp.R

class ToolbarElement {
    fun toolbarMenuButton(): ViewInteraction {
        return onView(withContentDescription("Открыть панель навигации"))
    }
}