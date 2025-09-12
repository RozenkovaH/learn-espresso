package com.example.myawesomeapp.step

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.swipeUp
import androidx.test.espresso.action.ViewActions.swipeRight
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.espresso.matcher.RootMatchers.isDialog
import com.example.myawesomeapp.element.GalleryElement
import com.example.myawesomeapp.element.ToolbarElement
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.containsString

class GalleryStep {
    private val galleryElement = GalleryElement()
    private val toolbarElement = ToolbarElement()

    fun checkGalleryMenuItemIsDisplayed() {
        galleryElement.galleryMenuItem()
            .check(matches(isDisplayed()))
    }

    fun clickGalleryMenuItem() {
        galleryElement.galleryMenuItem()
            .perform(click()) //Перед взаимодействием, желательно проверить отображение
    }

    fun checkGalleryMenuItemIsChecked() {
        galleryElement.galleryMenuItem()
            .check(matches(isChecked()))
    }

    fun checkGalleryScreenIsDisplayed() {
        toolbarElement.galleryTitle()
            .check(matches(isDisplayed()))

        galleryElement.galleryList()
            .check(matches(isDisplayed()))
    }

    fun checkToolbarTitleChangedFromHomeToGallery() {
        toolbarElement.galleryTitle()
            .check(matches(isDisplayed()))
    }

    fun clickFirstListItem() {
        // Кликаем на первый видимый элемент (индекс 0)
        galleryElement.listItemByIndex(0)
            .perform(click()) // Перед взаимодействием, желательно проверить отображение
    }

    fun checkNotificationIsDisplayed(text: String) {
        onView(withText(text))
            .inRoot(isDialog())
            .check(matches(isDisplayed()))
    }

    fun checkNotificationContainsText(text: String) {
        onView(allOf(withText(containsString(text)), isDisplayed()))
            .check(matches(isDisplayed()))
    }

    fun swipeNotificationRight() {
        galleryElement.notificationWithText("clicked successfully!")
            .perform(swipeRight())
        Thread.sleep(300)
    }

    fun scrollToLastItemAndClick() {
        // Сначала скрываем уведомление свайпом вправо
        swipeNotificationRight()

        // Многократно скроллим вниз чтобы дойти до конца
        repeat(3) {
            galleryElement.galleryList()
                .perform(swipeUp())
            Thread.sleep(300)
        }

        // Ждем немного и кликаем на последний видимый элемент (индекс 6)
        galleryElement.listItemByIndex(6) //Лучше испольовать функцию clickVisibleListItem, она содержит тот же код
            .perform(click())
    }

    // Простой метод для клика по видимому элементу с индексом
    fun clickVisibleListItem(index: Int) {
        galleryElement.listItemByIndex(index)
            .perform(click())
    }
}