package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.step.MainScreenStep
import com.example.myawesomeapp.step.MenuScreenStep
import com.example.myawesomeapp.step.SlideshowStep
import com.example.myawesomeapp.step.ToolbarStep
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MyAwesomeTests {
    private lateinit var scenario: ActivityScenario<MainActivity>

    private val main = MainScreenStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun checkMainScreen() {
        main.checkMainScreenTextIsDisplayed()
    }

    @Test
    fun testSlideshowScreen() {
        val toolbar = ToolbarStep()
        val menu = MenuScreenStep()
        val slideshow = SlideshowStep()

        toolbar.clickToolbarMenuButton()
        menu.clickSlideshowButton()
        slideshow.checkSlideshowHeadingTextIsDisplayed()
        slideshow.checkSlideshowScreenTextIsDisplayed()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}