package com.example.myawesomeapp.com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.MainActivity
import com.example.myawesomeapp.step.GalleryStep
import com.example.myawesomeapp.step.MainScreenStep
import com.example.myawesomeapp.step.NavigationStep
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GalleryScreenTest {
    private lateinit var scenario: ActivityScenario<MainActivity>

    private val mainScreen = MainScreenStep()
    private val navigation = NavigationStep()
    private val gallery = GalleryStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testGalleryScreenNavigationAndInteractions() {
        mainScreen.checkMainScreenIsDisplayed()

        mainScreen.openNavigationMenu()

        navigation.checkGalleryMenuItemIsDisplayed()

        navigation.clickGalleryMenuItem()
        Thread.sleep(1500)

        gallery.checkGalleryScreenIsDisplayed()

        gallery.checkToolbarTitleChangedFromHomeToGallery()

        gallery.clickVisibleListItem(0)

        gallery.checkNotificationContainsText("Item #1 clicked successfully!")

        gallery.scrollToLastItemAndClick()

        gallery.checkNotificationContainsText("Item #10 clicked successfully!")
    }
    @After
    fun tearDown() {
        scenario.close()
    }
}