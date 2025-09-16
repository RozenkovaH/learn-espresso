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

    private val mainScreenStep = MainScreenStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testGreenButtonAndNotification() {
        mainScreenStep.checkGreenButtonIsDisplayed()

        mainScreenStep.clickGreenButton()

        mainScreenStep.checkNotificationIsDisplayed()

        mainScreenStep.swipeNotification()

        mainScreenStep.checkNotificationIsGone()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}