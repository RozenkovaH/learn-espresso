package com.example.myawesomeapp.element

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.ViewInteraction
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.myawesomeapp.R // Добавляем импорт наших ресурсов
import org.hamcrest.core.AllOf.allOf

class ToolbarElement {

    fun toolbar(): ViewInteraction {
        return onView(withId(R.id.toolbar))
    }

    fun homeTitle(): ViewInteraction {
        return onView(
            allOf(
                withText("Home"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun galleryTitle(): ViewInteraction {
        return onView(
            allOf(
                withText("Gallery"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun slideshowTitle(): ViewInteraction {
        return onView(
            allOf(
                withText("Slideshow"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun titleWithText(title: String): ViewInteraction {
        return onView(
            allOf(
                withText(title),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun optionsButton(): ViewInteraction {
        return onView(
            allOf(
                withContentDescription("Ещё"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }

    fun menuButton(): ViewInteraction {
        return onView(
            allOf(
                withContentDescription("Open navigation drawer"),
                isDescendantOfA(withId(R.id.toolbar))
            )
        )
    }
}