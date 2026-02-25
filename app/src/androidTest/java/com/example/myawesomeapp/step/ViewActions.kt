package com.example.myawesomeapp.utils

import android.view.View
import androidx.test.espresso.UiController
import androidx.test.espresso.ViewAction

object ViewActions {

    fun clickChildViewWithId(id: Int): ViewAction {
        return object : ViewAction {
            override fun getConstraints() = null

            override fun getDescription() = "Click on a child view with specified id."

            override fun perform(uiController: UiController, view: View) {
                val v = view.findViewById<View>(id)
                v?.performClick()
            }
        }
    }
}