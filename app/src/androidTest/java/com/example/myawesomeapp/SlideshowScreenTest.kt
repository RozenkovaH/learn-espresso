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

    // Инициализируем все шаги
    private val mainScreen = MainScreenStep()
    private val navigation = NavigationStep()
    private val slideshow = SlideshowStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testSlideshowScreenNavigation() {
        // Шаг 1: проверить что приложение запущено и мы на главном экране
        mainScreen.checkMainScreenTextIsDisplayed()

        // Шаг 2: Кликнуть на боковое меню (гамбургер)
        mainScreen.openNavigationMenu()

        // Шаг 3: проверить что меню открылось и есть пункт Slideshow
        navigation.checkSlideshowMenuItemIsDisplayed()

        // Шаг 4: кликнуть на Slideshow
        navigation.clickSlideshowMenuItem()

        // Шаг 5: Проверить, что мы оказались на экране Slideshow
        slideshow.checkToolbarHasTitle("Slideshow")
        slideshow.checkSlideshowTextIsDisplayed("This is slideshow Fragment")
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}