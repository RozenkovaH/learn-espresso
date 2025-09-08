package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import com.example.myawesomeapp.step.MainScreenStep
import androidx.test.ext.junit.runners.AndroidJUnit4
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
        main.clickGreenButton()
            .checkNotificationIsDisplayed()

        // 4. Смахнуть нотификацию и проверить, что она исчезла
        main.swipeNotification()
            .checkNotificationIsGone()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}