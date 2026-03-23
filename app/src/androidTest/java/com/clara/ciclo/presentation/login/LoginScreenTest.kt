package com.clara.ciclo.presentation.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertTrue

/**
 * UI tests for the Login Screen.
 * We are testing the stateless version of our screen (LoginScreenContent)
 * to ensure that given a specific state, the UI renders correctly.
 */
class LoginScreenTest {

    // Professor's Note: This rule sets up the Compose testing environment.
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun initial_state_displays_title_and_login_button() {
        // Arrange: Start with the default state (not loading, not logged in)
        val uiState = LoginUiState(isLoading = false, isLoggedIn = false, errorMessage = null)

        // Act: Render our UI with this state
        composeTestRule.setContent {
            // Wait! We haven't created LoginScreenContent yet! 
            // This is standard TDD: write the test for the API you wish you had.
            LoginScreenContent(
                uiState = uiState,
                onLoginClick = {},
                onDismissError = {}
            )
        }

        // Assert: Verify the title and button are present and visible on screen
        composeTestRule.onNodeWithTag("login_title").assertIsDisplayed()
        composeTestRule.onNodeWithTag("login_google_button").assertIsDisplayed()
        
        // Ensure the loading indicator is NOT displayed
        composeTestRule.onNodeWithTag("login_loading").assertDoesNotExist()
    }

    @Test
    fun loading_state_displays_loading_indicator_and_hides_content() {
        // Arrange: State is now loading
        val uiState = LoginUiState(isLoading = true, isLoggedIn = false, errorMessage = null)

        composeTestRule.setContent {
            LoginScreenContent(
                uiState = uiState,
                onLoginClick = {},
                onDismissError = {}
            )
        }

        // Assert: The loading indicator should be visible
        composeTestRule.onNodeWithTag("login_loading").assertIsDisplayed()
        
        // Assert: The content (title/button) should generally NOT be visible 
        // (or disabled, depending on our design choice. Let's say hidden for now).
        composeTestRule.onNodeWithTag("login_google_button").assertDoesNotExist()
    }

    @Test
    fun interacting_with_login_button_triggers_callback() {
        // Arrange
        val uiState = LoginUiState(isLoading = false, isLoggedIn = false, errorMessage = null)
        var loginClicked = false

        composeTestRule.setContent {
            LoginScreenContent(
                uiState = uiState,
                onLoginClick = { loginClicked = true },
                onDismissError = {}
            )
        }

        // Act: Find the button and simulate a user click
        composeTestRule.onNodeWithTag("login_google_button").performClick()

        // Assert: Our callback lambda should have been triggered
        assertTrue("The onLoginClick callback was not triggered!", loginClicked)
    }
}
