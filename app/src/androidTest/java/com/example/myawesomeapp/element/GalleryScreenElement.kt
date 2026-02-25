package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R
import org.hamcrest.Matchers.allOf

class GalleryScreenElement {

    fun toolbarTitle() = onView(
        allOf(
            withText("Gallery"),
            withParent(withId(R.id.toolbar))
        )
    )

    fun recyclerView() = onView(withId(R.id.recycle_view))
}