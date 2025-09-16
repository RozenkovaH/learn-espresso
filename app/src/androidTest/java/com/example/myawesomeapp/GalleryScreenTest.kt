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

    private val mainScreenStep = MainScreenStep()
    private val navigationStep = NavigationStep()
    private val galleryStep = GalleryStep()

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun testGalleryScreenNavigationAndInteractions() {
        mainScreenStep.checkMainScreenIsDisplayed()

        mainScreenStep.openNavigationMenu()

        navigationStep.checkGalleryMenuItemIsDisplayed()

        navigationStep.clickGalleryMenuItem()
        Thread.sleep(1500)

        galleryStep.checkGalleryScreenIsDisplayed()

        galleryStep.checkToolbarTitleChangedFromHomeToGallery()

        galleryStep.clickVisibleListItem(0)

        galleryStep.checkNotificationContainsText("Item #1 clicked successfully!")

        galleryStep.scrollToLastItemAndClick()

        galleryStep.checkNotificationContainsText("Item #10 clicked successfully!")
    }
    @After
    fun tearDown() {
        scenario.close()
    }
}