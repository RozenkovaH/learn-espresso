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

    private val mainScreen = MainScreenStep()
    private val toolbar = ToolbarStep()
    private val menu = MenuStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testMenuValidation() {
        // Шаг 1: Запустить приложение (уже сделано в @Before)

        // Шаг 2: Проверить тулбар с элементами
        toolbar.checkAllToolbarElements()

        // Шаг 3: Открыть меню и проверить элементы
        mainScreen.openNavigationMenu()
        menu.checkAllMenuItemsAreDisplayed()

        // Шаг 4: Вернуться на Home через меню
        menu.clickHomeMenuItem()

        // Проверить что вернулись на главный экран
        mainScreen.checkMainScreenTextIsDisplayed()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}