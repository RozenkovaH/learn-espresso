package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import com.example.myawesomeapp.step.MainScreenStep
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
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
//    fun checkMainScreen() {
//        onView(
//            allOf(
//                withId(R.id.text_home),
//                withText("This is home Fragment")
//            )
//        ).check(matches(isDisplayed()))
//    }

    fun checkMainScreen() {
        main.checkMainScreenTextIsDisplayed()
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}