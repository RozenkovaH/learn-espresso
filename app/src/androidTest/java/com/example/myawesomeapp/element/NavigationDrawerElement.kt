package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R

class NavigationDrawerElement {

    fun userImage() = onView(withId(R.id.imageView))

    fun userName() = onView(withText("Android Studio"))

    fun userEmail() = onView(withId(R.id.textView))

    fun navHomeMenuItem() = onView(withId(R.id.nav_home))

    fun navGalleryMenuItem() = onView(withId(R.id.nav_gallery))

    fun navSlideshowMenuItem() = onView(withId(R.id.nav_slideshow))

    fun navigationDrawerButton() = onView(withContentDescription("Open navigation drawer"))
}