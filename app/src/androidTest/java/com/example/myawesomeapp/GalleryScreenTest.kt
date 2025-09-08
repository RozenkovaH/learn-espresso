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
        // Шаг 1: Запустить приложение и проверить главный экран
        Thread.sleep(2000)
        mainScreen.checkMainScreenIsDisplayed()

        // Шаг 2: Открыть меню
        mainScreen.openNavigationMenu()
        Thread.sleep(1000)

        // Шаг 3: В меню нажать на опцию Gallery
        navigation.checkGalleryMenuItemIsDisplayed()
        navigation.clickGalleryMenuItem()
        Thread.sleep(1500)

        // Шаг 4: Проверить, что открылся экран Gallery
        gallery.checkGalleryScreenIsDisplayed()
        gallery.checkToolbarTitleChangedFromHomeToGallery()

        // Шаг 5: Нажать на первый видимый элемент списка (индекс 0)
        Thread.sleep(500)
        gallery.clickVisibleListItem(0)
        Thread.sleep(1000)
        gallery.checkNotificationContainsText("Item #1 clicked successfully!")

        // Шаг 6: Пролистать и кликнуть на последний видимый элемент (индекс 6)
        Thread.sleep(500)
        gallery.scrollToLastItemAndClick()
        Thread.sleep(1000)
        gallery.checkNotificationContainsText("Item #10 clicked successfully!")
    }
    @After
    fun tearDown() {
        scenario.close()
    }
}