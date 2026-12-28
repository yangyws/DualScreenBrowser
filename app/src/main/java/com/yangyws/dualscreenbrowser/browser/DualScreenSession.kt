package com.yangyws.dualscreenbrowser.browser

import android.app.ActivityOptions
import android.content.Context
import android.content.Intent
import android.view.KeyEvent
import android.view.MotionEvent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class SecondaryPresentationConfig(
    val initialUrl: String,
    val jsEnabled: Boolean,
    val spanEngine: SpanEngine,
    val searchEngineProvider: () -> SearchEngine,
    val adBlockEnabledProvider: () -> Boolean,
    val userScriptsProvider: () -> Triple<Boolean, Boolean, List<UserScript>>,
    val spanModeProvider: () -> Boolean,
    val touchpadVisibleProvider: () -> Boolean,
    val themeProvider: () -> ThorTheme,
    val customPrimaryProvider: () -> Int,
    val bottomColorProvider: () -> Pair<Int, Int>,
    val onAdBlocked: () -> Unit,
    val onSendUrlToPrimary: (String) -> Unit,
    val onSwapScreens: (currentSecondaryUrl: String) -> Unit,
    val isBookmarkedProvider: (String) -> Boolean,
    val onToggleBookmark: (url: String, title: String) -> Unit,
    val onReopenTop: () -> Unit,
    val onToggleSpanMode: () -> Unit,
    val bookmarksProvider: () -> List<BookmarkItem>,
    val historyProvider: () -> List<HistoryItem>,
    val onOpenGamepadGuide: () -> Unit,
    val settingsBridge: BottomSettingsBridge,
    val onForwardKeyEvent: (KeyEvent) -> Boolean,
    val onForwardMotionEvent: (MotionEvent) -> Boolean,
    val onUrlChanged: (String, String) -> Unit,
    val gamepadTargetProvider: () -> GamepadTargetScreen,
    val onExitApp: () -> Unit,
    val onRequestClose: () -> Unit
)

object DualScreenSession {
    var config: SecondaryPresentationConfig? = null
    var activePresentation: SecondaryBrowserPresentation? by mutableStateOf(null)
    var activeActivity: SecondaryBrowserActivity? = null
    var bottomScreenActive: Boolean by mutableStateOf(false)

    fun launchOrBringToFront(context: Context, displayId: Int) {
        val intent = Intent(context, SecondaryBrowserActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
        }
        val options = ActivityOptions.makeBasic().setLaunchDisplayId(displayId)
        context.startActivity(intent, options.toBundle())
    }

    fun dismissSecondary() {
        val act = activeActivity
        if (act != null && !act.isFinishing && !act.isDestroyed) {
            act.finishAndRemoveTask()
        }
        activePresentation = null
        activeActivity = null
        bottomScreenActive = false
    }
}
