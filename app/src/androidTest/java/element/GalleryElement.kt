package com.example.myawesomeapp.element

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.BaseMatcher
import org.hamcrest.Description
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import com.example.myawesomeapp.R

class GalleryElement {

    fun galleryMenuItem(): ViewInteraction {
        return onView(withText("Gallery"))
    }

    fun galleryList(): ViewInteraction {
        return onView(withId(R.id.recycle_view))
    }

    fun allListItems(): ViewInteraction {
        return onView(
            allOf(
                withId(R.id.item_title),
                withText("My title")
            )
        )
    }

    // Простая функция для работы с индексом видимых элементов
    private fun withIndex(matcher: Matcher<View>, index: Int): Matcher<View> {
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

    // Метод для получения элемента по индексу (0-6 для видимых элементов)
    fun listItemByIndex(index: Int): ViewInteraction {
        return onView(
            withIndex(
                allOf(
                    withId(R.id.item_title),
                    withText("My title"),
                    isDisplayed()
                ),
                index
            )
        )
    }

    fun notificationWithText(text: String): ViewInteraction {
        return onView(withText(text))
    }
}