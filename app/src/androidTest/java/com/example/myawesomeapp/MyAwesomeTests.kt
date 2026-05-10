package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.myawesomeapp.step.FloatingActionButtonStep
import com.example.myawesomeapp.step.GalleryScreenStep
import com.example.myawesomeapp.step.MainScreenStep
import com.example.myawesomeapp.step.MenuScreenStep
import com.example.myawesomeapp.step.NotificationStep
import com.example.myawesomeapp.step.SlideshowStep
import com.example.myawesomeapp.step.ToolbarStep
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MyAwesomeTests {
    private lateinit var scenario: ActivityScenario<MainActivity>

    private val main = MainScreenStep()
    private val toolbar = ToolbarStep()
    private val menu = MenuScreenStep()
    private val slideshow = SlideshowStep()
    private val fab = FloatingActionButtonStep()
    private val gallery = GalleryScreenStep()
    private val notification = NotificationStep()



    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun checkMainScreen() {
        main.checkMainScreenTextIsDisplayed()
    }

    @Test
    fun testSlideshowScreen() {
        toolbar.clickToolbarMenuButton()
        menu.clickSlideshowButton()
        slideshow.checkSlideshowHeadingTextIsDisplayed()
        slideshow.checkSlideshowScreenTextIsDisplayed()
    }

    @Test
    fun testMenuScreen() {
        toolbar.checkToolbarMenuButtonIsDisplayed()
        toolbar.checkToolbarTextIsDisplayed()
        toolbar.checkToolbarOptionButtonIsDisplayed()
        toolbar.clickToolbarMenuButton()
        menu.checkAvatarIsDisplayed()
        menu.checkHeaderTitleIsDisplayed()
        menu.checkHeaderSubtitleIsDisplayed()
        menu.checkHomeButtonIsDisplayed()
        menu.checkGalleryButtonIsDisplayed()
        menu.checkSlideshowButtonIsDisplayed()
        menu.clickHomeButton()
        main.checkMainScreenTextIsDisplayed()
    }

    @Test
    fun testFloatingActionButton() {
        fab.checkFloatingActionButtonIsDisplayed()
        fab.clickFloatingActionButton()
        notification.checkNotificationFabTextIsDisplayed()
        notification.swipeNotificationFabText()
        Thread.sleep(1000)
        notification.checkNotificationFabNotExist()
    }

    @Test
    fun testGalleryScreen() {
        toolbar.clickToolbarMenuButton()
        menu.clickGalleryButton()
        menu.checkGalleryButtonIsChecked()
        gallery.checkToolbarGalleryTextIsDisplayed()
        gallery.checkGalleryRecycleViewIsDisplayed()
        gallery.clickGalleryItemListFirstPosition()
        notification.checkGalleryNotificationTextIsDisplayed("1")
        gallery.swipeGalleryRecycleView()
        gallery.clickGalleryItemListTenPosition()
        notification.checkGalleryNotificationTextIsDisplayed("10")
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}