package com.example.eteq8

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Rule
import org.junit.Test

class NotificationScreenTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun notificationScreenShowsSendButton() {
        composeRule.onNodeWithText("PendingIntent notification demo").assertIsDisplayed()
        composeRule.onNodeWithText("Send notification").assertIsDisplayed()
    }
}
