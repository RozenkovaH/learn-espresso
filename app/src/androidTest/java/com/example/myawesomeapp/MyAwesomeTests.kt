package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.step.NavigationSteps
import com.example.myawesomeapp.step.VerificationSteps
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MyAwesomeTests {
    private lateinit var scenario: ActivityScenario<MainActivity>

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun checkMainScreen() {
        VerificationSteps.verifyHomeScreenIsDisplayed()
        NavigationSteps.navigateToSlideshow()
        VerificationSteps.verifyToolbarTitleIsSlideshow()
        VerificationSteps.verifySlideshowScreenIsDisplayed()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}
