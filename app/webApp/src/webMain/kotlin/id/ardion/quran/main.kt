package id.ardion.quran

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import androidx.navigation.ExperimentalBrowserHistoryApi
import androidx.navigation.bindToBrowserNavigation
import id.ardion.quran.di.initKoin

@OptIn(ExperimentalComposeUiApi::class, ExperimentalBrowserHistoryApi::class)
fun main() {
    initKoin()
    ComposeViewport {
        // Sync the nav back stack with browser history so the phone's back button pops screens.
        App(onNavHostReady = { it.bindToBrowserNavigation() })
    }
}
