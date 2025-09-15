package com.example.myawesomeapp.com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.MainActivity
import com.example.myawesomeapp.step.MainScreenStep
import com.example.myawesomeapp.step.NavigationStep
import com.example.myawesomeapp.step.SlideshowStep
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SlideshowScreenTest {
    private lateinit var scenario: ActivityScenario<MainActivity>

    private val mainScreen = MainScreenStep()
    private val navigation = NavigationStep()
    private val slideshow = SlideshowStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testSlideshowScreenNavigation() {
        mainScreen.checkMainScreenTextIsDisplayed()

        mainScreen.openNavigationMenu()

        navigation.checkSlideshowMenuItemIsDisplayed()

        navigation.clickSlideshowMenuItem()

        slideshow.checkToolbarHasTitle("Slideshow")

        slideshow.checkSlideshowTextIsDisplayed("This is slideshow Fragment")
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}