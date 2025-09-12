package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.step.MainScreenStep
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GreenButtonNotificationFlowTest {
    private lateinit var scenario: ActivityScenario<MainActivity>

    private val main = MainScreenStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testGreenButtonAndNotification() {
        // 2. Проверить, что на экране отображается зеленая кнопка
        main.checkGreenButtonIsDisplayed()

        // 3. Нажать на зеленую кнопку и проверить нотификацию
        // ИСПРАВЛЕНО: разбиваем цепочку на отдельные вызовы
        main.clickGreenButton()
        main.checkNotificationIsDisplayed()

        // 4. Смахнуть нотификацию и проверить, что она исчезла
        // ИСПРАВЛЕНО: разбиваем цепочку на отдельные вызовы
        main.swipeNotification()
        main.checkNotificationIsGone()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}