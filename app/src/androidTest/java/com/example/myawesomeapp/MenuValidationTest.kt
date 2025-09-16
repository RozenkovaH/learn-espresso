package com.example.myawesomeapp.com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.MainActivity
import com.example.myawesomeapp.step.MainScreenStep
import com.example.myawesomeapp.step.MenuStep
import com.example.myawesomeapp.step.ToolbarStep
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MenuValidationTest {
    private lateinit var scenario: ActivityScenario<MainActivity>

    private val mainScreenStep = MainScreenStep()
    private val toolbarStep = ToolbarStep()
    private val menuStep = MenuStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testMenuValidation() {
        toolbarStep.checkAllToolbarElements()

        mainScreenStep.openNavigationMenu()

        menuStep.checkAllMenuItemsAreDisplayed()

        menuStep.clickHomeMenuItem()

        mainScreenStep.checkMainScreenTextIsDisplayed()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}