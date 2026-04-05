package com.example.myawesomeapp.step

import androidx.test.espresso.action.ViewActions.click
import com.example.myawesomeapp.element.ToolbarElement


class ToolbarStep {
    private val toolbarElement = ToolbarElement()

    fun clickToolbarMenuButton() {
        toolbarElement.toolbarMenuButton()
            .perform(click())
    }
}