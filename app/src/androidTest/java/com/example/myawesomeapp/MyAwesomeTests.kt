package com.example.myawesomeapp

import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import com.example.myawesomeapp.step.MainScreenStep
import com.example.myawesomeapp.step.SlideshowScreenStep
import com.example.myawesomeapp.step.ToolbarStep
import com.example.myawesomeapp.step.NavigationDrawerStep
import com.example.myawesomeapp.step.FabStep
import com.example.myawesomeapp.step.SnackbarStep
import com.example.myawesomeapp.step.GalleryScreenStep

@RunWith(AndroidJUnit4::class)
class MyAwesomeTests {
    private lateinit var scenario: ActivityScenario<MainActivity>

    @Before
    fun setup() {
        scenario = ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    fun checkMainScreen() {
        val main = MainScreenStep()
        main.checkMainScreenTextIsDisplayed()
    }

    @Test
    fun checkSlideshowScreen() {
        val mainScreen = MainScreenStep()
        val slideshowScreen = SlideshowScreenStep()
        mainScreen.openNavigationDrawer()
        mainScreen.openSlideshowScreen()

        slideshowScreen.checkToolbarTitleIsDisplayed()
        slideshowScreen.checkSlideshowTextIsDisplayed()
    }

    @Test
    fun checkToolbar() {
        val toolbar = ToolbarStep()
        val navigationDrawer = NavigationDrawerStep()
        // Проверяем Toolbar
        toolbar.checkToolbarIsDisplayed()
        toolbar.checkToolbarTitle("Home")
        toolbar.checkMoreOptionsButtonIsDisplayed()

        // Открываем боковое меню
        toolbar.openNavigationDrawer()

        // Проверяем профиль пользователя
        navigationDrawer.checkUserProfileIsDisplayed()

        // Проверяем пункты меню
        navigationDrawer.checkAllMenuItemsAreDisplayed()

        // Переходим на Home
        navigationDrawer.clickNavHomeMenuItem()

        // Проверяем, что мы на экране Home
        toolbar.checkToolbarTitleByDescendant("Home")
    }

    @Test
    fun checkGreenButton() {
        val fab = FabStep()
        val snackbar = SnackbarStep()
        // Проверка отображения зелёной кнопки
        // Проверка и нажатие на FAB
        fab.checkFabIsDisplayed()
        fab.clickFab()

        // Проверка отображения Snackbar
        snackbar.checkDefaultSnackbarIsDisplayed()

        // Смахнуть Snackbar
        snackbar.dismissDefaultSnackbarBySwipe()
        snackbar.waitForSnackbarDismiss()

        // Проверка, что Snackbar исчез
        snackbar.checkDefaultSnackbarDoesNotExist()
    }

    @Test
    fun checkGallery() {
        val navigationDrawer = NavigationDrawerStep()
        val galleryScreen = GalleryScreenStep()
        val snackbar = SnackbarStep()
        // Открыть меню и перейти в Gallery
        navigationDrawer.openNavigationDrawer()
        navigationDrawer.openGalleryScreen()

        // Проверить, что Gallery активна
        navigationDrawer.openNavigationDrawer()
        navigationDrawer.checkGalleryMenuItemIsActive()
        navigationDrawer.openGalleryScreen()

        // Проверить заголовок и RecyclerView
        galleryScreen.checkToolbarTitleIsDisplayed()
        galleryScreen.checkRecyclerViewIsDisplayed()

        // Нажать на первый элемент
        galleryScreen.clickRecyclerViewItem(0)
        snackbar.checkItemClickedSnackbar(1)

        snackbar.waitForSnackbarDismiss(3000)

        // Скролл к последнему элементу и клик
        galleryScreen.scrollToAndClickRecyclerViewItem(9, 1000)
        snackbar.checkItemClickedSnackbar(10)
    }

    @After
    fun tearDown() {
        scenario.close()
    }
}