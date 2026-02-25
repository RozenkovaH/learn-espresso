package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.example.myawesomeapp.R

class FabElement {

    fun fabButton() = onView(withId(R.id.fab))
}