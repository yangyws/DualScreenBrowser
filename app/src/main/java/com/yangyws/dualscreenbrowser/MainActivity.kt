package com.yangyws.dualscreenbrowser

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.hardware.display.DisplayManager
import android.os.Bundle
import android.os.SystemClock
import android.view.Display
import android.view.KeyEvent
import android.view.MotionEvent
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.ui.res.painterResource
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Computer
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.OpenInBrowser
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.Tab
import androidx.compose.material.icons.rounded.ViewStream
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.onKeyEvent as onKeyEventCompat
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.yangyws.dualscreenbrowser.browser.AdBlocker
import com.yangyws.dualscreenbrowser.browser.BookmarkItem
import com.yangyws.dualscreenbrowser.browser.BrowserPrefs
import com.yangyws.dualscreenbrowser.browser.BrowserTab
import com.yangyws.dualscreenbrowser.browser.DualScreenSession
import com.yangyws.dualscreenbrowser.browser.GamepadActions
import com.yangyws.dualscreenbrowser.browser.GamepadController
import com.yangyws.dualscreenbrowser.browser.GamepadTargetScreen
import com.yangyws.dualscreenbrowser.browser.HistoryItem
import com.yangyws.dualscreenbrowser.browser.ScreenCaptureHelper
import com.yangyws.dualscreenbrowser.browser.SearchEngine
import com.yangyws.dualscreenbrowser.browser.BottomSettingsBridge
import com.yangyws.dualscreenbrowser.browser.SecondaryBrowserPresentation
import com.yangyws.dualscreenbrowser.browser.SecondaryPresentationConfig
import com.yangyws.dualscreenbrowser.browser.SpanEngine
import com.yangyws.dualscreenbrowser.browser.SpanSource
import com.yangyws.dualscreenbrowser.browser.ThorTheme
import com.yangyws.dualscreenbrowser.browser.UrlResolver
import com.yangyws.dualscreenbrowser.browser.UserScript
import com.yangyws.dualscreenbrowser.browser.UserScriptManager
import com.yangyws.dualscreenbrowser.system.AppLanguage
import com.yangyws.dualscreenbrowser.system.LocaleHelper
import com.yangyws.dualscreenbrowser.ui.CompactMenuItem
import com.yangyws.dualscreenbrowser.ui.CursorOverlayView
import com.yangyws.dualscreenbrowser.ui.EmptyStateView
import com.yangyws.dualscreenbrowser.ui.FloatingMenuButton
import com.yangyws.dualscreenbrowser.ui.HueColorSlider
import com.yangyws.dualscreenbrowser.ui.SidePanelSheet
import com.yangyws.dualscreenbrowser.ui.SpanViewportView
import com.yangyws.dualscreenbrowser.ui.StatusChip
import com.yangyws.dualscreenbrowser.ui.StrongEaseOut
import com.yangyws.dualscreenbrowser.ui.TactileIconButton
import com.yangyws.dualscreenbrowser.ui.ThorHandheldDiagram
import com.yangyws.dualscreenbrowser.ui.ThorTutorialOverlay

private enum class BrowserPanel {
    NONE,
    TABS,
    BOOKMARKS,
    HISTORY,
    USERSCRIPTS,
    GAMEPAD_GUIDE,
    SETTINGS
}

class MainActivity : ComponentActivity() {
    private var launchUrlState by mutableStateOf<String?>(null)
    private var topScreenActiveState by mutableStateOf(true)
    private var gamepadActions: GamepadActions? = null
    private var gamepadEnabledFlag: Boolean = true
    private var isEditingTextFlag: Boolean = false
    private var panelBackHandler: (() -> Boolean)? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.colorMode = android.content.pm.ActivityInfo.COLOR_MODE_DEFAULT
        window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(android.graphics.Color.BLACK))
        launchUrlState = intent?.dataString
        setContent {
            val prefs = remember { BrowserPrefs(this) }
            var currentTheme by remember { mutableStateOf(prefs.thorTheme) }
            var customHue by remember { mutableFloatStateOf(prefs.customThemeHue) }
            val customPrimaryInt = android.graphics.Color.HSVToColor(floatArrayOf(customHue, 0.65f, 0.92f))
            val effectivePrimary = Color(currentTheme.effectivePrimary(customPrimaryInt))
            val isRainbowTheme = currentTheme == ThorTheme.RAINBOW
            val effectiveSecondary = if (isRainbowTheme) Color(ThorTheme.RAINBOW_BLUE) else effectivePrimary
            val effectiveTertiary = if (isRainbowTheme) Color(ThorTheme.RAINBOW_GREEN) else effectivePrimary
            val colorScheme = if (currentTheme.isLight) {
                lightColorScheme(
                    primary = effectivePrimary,
                    secondary = effectiveSecondary,
                    tertiary = effectiveTertiary,
                    background = Color(currentTheme.backgroundColor),
                    surface = Color(currentTheme.surfaceColor),
                    surfaceVariant = Color(currentTheme.surfaceVariantColor),
                    onPrimary = Color.White,
                    onBackground = Color(0xFF111827),
                    onSurface = Color(0xFF111827),
                    onSurfaceVariant = Color(0xFF475569),
                    outline = Color(0x33111827),
                    outlineVariant = Color(0x24111827)
                )
            } else {
                darkColorScheme(
                    primary = effectivePrimary,
                    secondary = effectiveSecondary,
                    tertiary = effectiveTertiary,
                    background = Color(currentTheme.backgroundColor),
                    surface = Color(currentTheme.surfaceColor),
                    surfaceVariant = Color(currentTheme.surfaceVariantColor),
                    onPrimary = Color(0xFF0E1014),
                    onBackground = Color.White,
                    onSurface = Color.White,
                    onSurfaceVariant = Color(0xFF94A3B8),
                    outline = Color(0x33FFFFFF),
                    outlineVariant = Color(0x22FFFFFF)
                )
            }
            MaterialTheme(colorScheme = colorScheme) {
                DualScreenBrowserApp(
                    externalUrl = launchUrlState,
                    topScreenActive = topScreenActiveState,
                    currentTheme = currentTheme,
                    customHue = customHue,
                    customPrimaryInt = customPrimaryInt,
                    onThemeSelected = { selected ->
                        currentTheme = selected
                        prefs.thorTheme = selected
                    },
                    onCustomHueChanged = { hue ->
                        customHue = hue
                        prefs.customThemeHue = hue
                    },
                    onConsumeExternalUrl = { launchUrlState = null },
                    onRegisterGamepad = { actions, enabled, editing ->
                        gamepadActions = actions
                        gamepadEnabledFlag = enabled
                        isEditingTextFlag = editing
                    },
                    onRegisterPanelBack = { handler ->
                        panelBackHandler = handler
                    },
                    onForwardKeyEvent = { ev -> forwardKeyEventFromPresentation(ev) },
                    onForwardMotionEvent = { ev -> forwardMotionEventFromPresentation(ev) }
                )
            }
        }
        window.decorView.post { applyImmersiveFullscreen() }
    }

    override fun onStart() {
        super.onStart()
        topScreenActiveState = true
    }

    override fun onStop() {
        super.onStop()
        topScreenActiveState = false
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) applyImmersiveFullscreen()
    }

    private fun applyImmersiveFullscreen() {
        window.setDecorFitsSystemWindows(false)
        window.insetsController?.let { controller ->
            controller.hide(android.view.WindowInsets.Type.systemBars())
            controller.systemBarsBehavior =
                android.view.WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        intent.dataString?.let { launchUrlState = it }
    }

    private fun forwardKeyEventFromPresentation(event: KeyEvent): Boolean {
        if ((event.keyCode == KeyEvent.KEYCODE_BUTTON_B || event.keyCode == KeyEvent.KEYCODE_BACK) &&
            event.action == KeyEvent.ACTION_DOWN &&
            event.repeatCount == 0 &&
            panelBackHandler?.invoke() == true
        ) {
            return true
        }
        val actions = gamepadActions ?: return false
        if (event.keyCode != KeyEvent.KEYCODE_BUTTON_START &&
            event.keyCode != KeyEvent.KEYCODE_BUTTON_SELECT &&
            actions.dispatchToBottomPopup(event)
        ) {
            return true
        }
        return GamepadController.handleKeyEvent(event, gamepadEnabledFlag, isEditingTextFlag, actions)
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        if ((event.keyCode == KeyEvent.KEYCODE_BUTTON_B || event.keyCode == KeyEvent.KEYCODE_BACK) &&
            event.action == KeyEvent.ACTION_DOWN &&
            event.repeatCount == 0 &&
            panelBackHandler?.invoke() == true
        ) {
            return true
        }
        val actions = gamepadActions
        if (actions != null &&
            event.keyCode != KeyEvent.KEYCODE_BUTTON_START &&
            event.keyCode != KeyEvent.KEYCODE_BUTTON_SELECT &&
            actions.dispatchToBottomPopup(event)
        ) {
            return true
        }
        if (actions != null &&
            GamepadController.handleKeyEvent(event, gamepadEnabledFlag, isEditingTextFlag, actions)
        ) {
            return true
        }
        return super.dispatchKeyEvent(event)
    }

    private fun forwardMotionEventFromPresentation(event: MotionEvent): Boolean {
        val actions = gamepadActions ?: return false
        return GamepadController.handleGenericMotionEvent(event, gamepadEnabledFlag, actions)
    }

    override fun dispatchGenericMotionEvent(event: MotionEvent): Boolean {
        val actions = gamepadActions
        if (actions != null &&
            GamepadController.handleGenericMotionEvent(event, gamepadEnabledFlag, actions)
        ) {
            return true
        }
        return super.dispatchGenericMotionEvent(event)
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun DualScreenBrowserApp(
    externalUrl: String?,
    topScreenActive: Boolean,
    currentTheme: ThorTheme,
    customHue: Float,
    customPrimaryInt: Int,
    onThemeSelected: (ThorTheme) -> Unit,
    onCustomHueChanged: (Float) -> Unit,
    onConsumeExternalUrl: () -> Unit,
    onRegisterGamepad: (GamepadActions, Boolean, Boolean) -> Unit,
    onRegisterPanelBack: ((() -> Boolean)) -> Unit,
    onForwardKeyEvent: (KeyEvent) -> Boolean,
    onForwardMotionEvent: (MotionEvent) -> Boolean
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val prefs = remember { BrowserPrefs(context) }

    var tabs by remember {
        mutableStateOf(listOf(BrowserTab(url = externalUrl ?: BrowserTab.DEFAULT_HOME_URL)))
    }
    var activeTabId by remember { mutableStateOf(tabs.first().id) }
    val activeTab = tabs.firstOrNull { it.id == activeTabId } ?: tabs.first()

    var addressText by remember(activeTab.id) { mutableStateOf(activeTab.url) }
    var loadProgress by remember { mutableFloatStateOf(0f) }
    var canGoBack by remember { mutableStateOf(false) }
    var canGoForward by remember { mutableStateOf(false) }

    var bookmarks by remember { mutableStateOf(prefs.loadBookmarks()) }
    var history by remember { mutableStateOf(prefs.loadHistory()) }
    var searchEngine by remember { mutableStateOf(prefs.searchEngine) }
    var autoDualScreen by remember { mutableStateOf(prefs.autoDualScreen) }
    var jsEnabled by remember { mutableStateOf(prefs.jsEnabled) }
    var adBlockEnabled by remember { mutableStateOf(prefs.adBlockEnabled) }
    var adBlockedCount by remember { mutableIntStateOf(AdBlocker.blockedCount()) }
    var gamepadEnabled by remember { mutableStateOf(prefs.gamepadEnabled) }
    var gamepadTarget by remember { mutableStateOf(GamepadTargetScreen.TOP) }
    var forceDarkWeb by remember { mutableStateOf(prefs.forceDarkWeb) }
    var enableCopyScript by remember { mutableStateOf(prefs.enableCopyScript) }
    var userScripts by remember { mutableStateOf(prefs.loadUserScripts()) }
    var spanMode by remember { mutableStateOf(true) }
    var spanSource by remember { mutableStateOf(prefs.spanSource) }
    var hingeGapDp by remember { mutableIntStateOf(prefs.hingeGapDp) }
    var pendingHingeGapDp by remember { mutableIntStateOf(prefs.hingeGapDp) }
    var topBrightness by remember { mutableIntStateOf(prefs.topBrightness) }
    var topWarmth by remember { mutableIntStateOf(prefs.topWarmth) }
    var bottomBrightness by remember { mutableIntStateOf(prefs.bottomBrightness) }
    var bottomWarmth by remember { mutableIntStateOf(prefs.bottomWarmth) }
    val topColorPaint = remember { android.graphics.Paint() }
    var bottomTouchpad by remember { mutableStateOf(prefs.bottomTouchpad) }
    var clearedHistoryBackup by remember { mutableStateOf<List<HistoryItem>?>(null) }
    val addressFocusRequester = remember { FocusRequester() }
    val spanEngine = remember { SpanEngine() }
    var bottomPanLocked by remember { mutableStateOf(spanEngine.isBottomPanLocked) }
    DisposableEffect(spanEngine) {
        val listener: (Boolean) -> Unit = { locked -> bottomPanLocked = locked }
        spanEngine.addPanLockListener(listener)
        onDispose { spanEngine.removePanLockListener(listener) }
    }
    var topViewportSize by remember { mutableStateOf(IntSize.Zero) }
    var isEditingText by remember { mutableStateOf(false) }
    var findBarVisible by remember { mutableStateOf(false) }
    var findQuery by remember { mutableStateOf("") }
    var findMatchActive by remember { mutableIntStateOf(0) }
    var findMatchTotal by remember { mutableIntStateOf(0) }
    var showTutorial by remember { mutableStateOf(!prefs.tutorialDone) }
    var showGamepadGuidePopup by remember { mutableStateOf(false) }
    var activePanel by remember { mutableStateOf(BrowserPanel.NONE) }
    var topCursorX by remember { mutableFloatStateOf(0f) }
    var topCursorY by remember { mutableFloatStateOf(0f) }
    var topCursorVisible by remember { mutableStateOf(false) }
    var topMenuOpenTrigger by remember { mutableIntStateOf(0) }
    var topMenuToggleTrigger by remember { mutableIntStateOf(0) }
    var topMenuFocusTrigger by remember { mutableIntStateOf(0) }
    var topMenuExpanded by remember { mutableStateOf(false) }

    val webViews = remember { mutableStateMapOf<String, WebView>() }

    // Secondary display state
    val displayManager = remember {
        context.getSystemService(Context.DISPLAY_SERVICE) as DisplayManager
    }
    val hostDisplayId = remember(context) {
        context.display?.displayId ?: Display.DEFAULT_DISPLAY
    }
    var secondaryDisplay by remember {
        mutableStateOf(findSecondaryDisplay(displayManager, hostDisplayId))
    }
    var dualScreenActive by remember {
        mutableStateOf(secondaryDisplay != null)
    }
    var secondaryUrl by remember { mutableStateOf("https://duckduckgo.com") }
    val presentation = DualScreenSession.activePresentation
    val bottomScreenActive = DualScreenSession.bottomScreenActive
    var presentationTrigger by remember { mutableIntStateOf(0) }
    var spanRestartTrigger by remember { mutableIntStateOf(0) }
    var topWebViewTrigger by remember { mutableIntStateOf(0) }

    val latestTabs by rememberUpdatedState(tabs)
    val latestActiveTabId by rememberUpdatedState(activeTabId)
    val latestBookmarks by rememberUpdatedState(bookmarks)
    val latestHistory by rememberUpdatedState(history)
    val latestSecondaryUrl by rememberUpdatedState(secondaryUrl)
    val latestPresentation by rememberUpdatedState(presentation)
    val latestTheme by rememberUpdatedState(currentTheme)
    val latestCustomHue by rememberUpdatedState(customHue)
    val latestSearchEngine by rememberUpdatedState(searchEngine)
    val latestHingeGapDp by rememberUpdatedState(hingeGapDp)
    val latestBottomBrightness by rememberUpdatedState(bottomBrightness)
    val latestBottomWarmth by rememberUpdatedState(bottomWarmth)
    val latestJsEnabled by rememberUpdatedState(jsEnabled)
    val latestAdBlockEnabled by rememberUpdatedState(adBlockEnabled)
    val latestGamepadEnabled by rememberUpdatedState(gamepadEnabled)
    val latestForceDarkWeb by rememberUpdatedState(forceDarkWeb)
    val latestEnableCopyScript by rememberUpdatedState(enableCopyScript)
    val latestGamepadTarget by rememberUpdatedState(gamepadTarget)

    fun performSwapScreens(urlFromBottomOverride: String? = null) {
        val currentPres = latestPresentation ?: return
        val tabId = latestActiveTabId
        val tab = latestTabs.firstOrNull { it.id == tabId } ?: latestTabs.first()
        val topWv = webViews[tabId]
        val topUrl = (topWv?.url?.takeIf { it.isNotBlank() } ?: tab.url)
            .ifBlank { BrowserTab.DEFAULT_HOME_URL }
        val bottomUrl = (urlFromBottomOverride?.takeIf { it.isNotBlank() }
            ?: currentPres.currentUrl().takeIf { it.isNotBlank() }
            ?: latestSecondaryUrl)
            .ifBlank { BrowserTab.DEFAULT_HOME_URL }

        addressText = bottomUrl
        tabs = latestTabs.map { if (it.id == tabId) it.copy(url = bottomUrl) else it }
        topWv?.loadUrl(bottomUrl)

        secondaryUrl = topUrl
        currentPres.loadUrl(topUrl)
        Toast.makeText(context, context.getString(R.string.toast_swapped_screens), Toast.LENGTH_SHORT).show()
    }

    LaunchedEffect(externalUrl) {
        if (!externalUrl.isNullOrBlank()) {
            val newTab = BrowserTab(url = externalUrl)
            tabs = tabs + newTab
            activeTabId = newTab.id
            addressText = externalUrl
            onConsumeExternalUrl()
        }
    }

    // Watch for secondary display plug/unplug
    DisposableEffect(displayManager) {
        val listener = object : DisplayManager.DisplayListener {
            override fun onDisplayAdded(displayId: Int) {
                secondaryDisplay = findSecondaryDisplay(displayManager, hostDisplayId)
                if (secondaryDisplay != null) {
                    dualScreenActive = true
                }
            }

            override fun onDisplayRemoved(displayId: Int) {
                val found = findSecondaryDisplay(displayManager, hostDisplayId)
                secondaryDisplay = found
                if (found == null) dualScreenActive = false
            }

            override fun onDisplayChanged(displayId: Int) = Unit
        }
        displayManager.registerDisplayListener(listener, null)
        onDispose {
            displayManager.unregisterDisplayListener(listener)
        }
    }

    // Manage SecondaryBrowserActivity lifecycle on the secondary display
    DisposableEffect(dualScreenActive, secondaryDisplay, presentationTrigger) {
        val targetDisplay = secondaryDisplay
        if (dualScreenActive && targetDisplay != null) {
            DualScreenSession.config = SecondaryPresentationConfig(
                initialUrl = secondaryUrl,
                jsEnabled = jsEnabled,
                spanEngine = spanEngine,
                searchEngineProvider = { searchEngine },
                adBlockEnabledProvider = { adBlockEnabled },
                userScriptsProvider = { Triple(forceDarkWeb, enableCopyScript, userScripts) },
                spanModeProvider = { spanMode },
                touchpadVisibleProvider = { spanMode && bottomTouchpad },
                themeProvider = { currentTheme },
                customPrimaryProvider = { customPrimaryInt },
                bottomColorProvider = { bottomBrightness to bottomWarmth },
                onAdBlocked = { adBlockedCount = AdBlocker.blockedCount() },
                onSendUrlToPrimary = { urlFromBottom ->
                    val tabId = latestActiveTabId
                    addressText = urlFromBottom
                    tabs = latestTabs.map { if (it.id == tabId) it.copy(url = urlFromBottom) else it }
                    webViews[tabId]?.loadUrl(urlFromBottom)
                    Toast.makeText(context, context.getString(R.string.toast_sent_to_top), Toast.LENGTH_SHORT).show()
                },
                onSwapScreens = { urlFromBottom ->
                    performSwapScreens(urlFromBottom)
                },
                isBookmarkedProvider = { url -> latestBookmarks.any { it.url == url } },
                onToggleBookmark = { url, title ->
                    val currentBookmarks = latestBookmarks
                    val exists = currentBookmarks.any { it.url == url }
                    if (exists) {
                        bookmarks = currentBookmarks.filterNot { it.url == url }
                        prefs.saveBookmarks(bookmarks)
                        Toast.makeText(context, context.getString(R.string.toast_bookmark_removed), Toast.LENGTH_SHORT).show()
                    } else {
                        val entry = BookmarkItem(title = title.ifBlank { url }, url = url)
                        bookmarks = listOf(entry) + currentBookmarks
                        prefs.saveBookmarks(bookmarks)
                        Toast.makeText(context, context.getString(R.string.toast_bookmark_added), Toast.LENGTH_SHORT).show()
                    }
                },
                onReopenTop = {
                    val tabId = latestActiveTabId
                    webViews.remove(tabId)?.destroy()
                    topWebViewTrigger++
                    val reopenIntent = Intent(context, MainActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
                    }
                    context.startActivity(reopenIntent)
                },
                onToggleSpanMode = {
                    spanMode = !spanMode
                    presentation?.updatePresentationMode(spanMode && dualScreenActive && topScreenActive)
                    val msgRes = if (spanMode) R.string.toast_span_on else R.string.toast_span_off
                    Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
                },
                bookmarksProvider = { latestBookmarks },
                historyProvider = { latestHistory },
                onOpenGamepadGuide = { activePanel = BrowserPanel.GAMEPAD_GUIDE },
                settingsBridge = object : BottomSettingsBridge {
                    override fun currentTheme(): ThorTheme = latestTheme
                    override fun customHue(): Float = latestCustomHue
                    override fun onSelectTheme(theme: ThorTheme) = onThemeSelected(theme)
                    override fun onCustomHueChanged(hue: Float) = onCustomHueChanged(hue)
                    override fun currentSearchEngine(): SearchEngine = latestSearchEngine
                    override fun onCycleSearchEngine(): SearchEngine {
                        val engines = SearchEngine.entries
                        val cur = latestSearchEngine
                        val next = engines[(engines.indexOf(cur) + 1) % engines.size]
                        searchEngine = next
                        prefs.searchEngine = next
                        return next
                    }
                    override fun currentHingeGapDp(): Int = latestHingeGapDp
                    override fun onHingeGapChanged(dp: Int) {
                        hingeGapDp = dp
                        pendingHingeGapDp = dp
                        prefs.hingeGapDp = dp
                    }
                    override fun currentBottomBrightness(): Int = latestBottomBrightness
                    override fun onBottomBrightnessChanged(value: Int) {
                        bottomBrightness = value
                        prefs.bottomBrightness = value
                    }
                    override fun currentBottomWarmth(): Int = latestBottomWarmth
                    override fun onBottomWarmthChanged(value: Int) {
                        bottomWarmth = value
                        prefs.bottomWarmth = value
                    }
                    override fun isJsEnabled(): Boolean = latestJsEnabled
                    override fun onJsEnabledChanged(enabled: Boolean) {
                        jsEnabled = enabled
                        prefs.jsEnabled = enabled
                        presentation?.updateJsEnabled(enabled)
                    }
                    override fun isAdBlockEnabled(): Boolean = latestAdBlockEnabled
                    override fun onAdBlockEnabledChanged(enabled: Boolean) {
                        adBlockEnabled = enabled
                        prefs.adBlockEnabled = enabled
                    }
                    override fun isGamepadEnabled(): Boolean = latestGamepadEnabled
                    override fun onGamepadEnabledChanged(enabled: Boolean) {
                        gamepadEnabled = enabled
                        prefs.gamepadEnabled = enabled
                    }
                    override fun isForceDarkWeb(): Boolean = latestForceDarkWeb
                    override fun onForceDarkWebChanged(enabled: Boolean) {
                        forceDarkWeb = enabled
                        prefs.forceDarkWeb = enabled
                        if (spanMode && spanEngine.isRunning()) spanEngine.reload() else webViews[latestActiveTabId]?.reload()
                        presentation?.reloadPage()
                    }
                    override fun isEnableCopyScript(): Boolean = latestEnableCopyScript
                    override fun onEnableCopyScriptChanged(enabled: Boolean) {
                        enableCopyScript = enabled
                        prefs.enableCopyScript = enabled
                    }
                    override fun adBlockedCount(): Int = adBlockedCount
                    override fun userScriptsCount(): Int = userScripts.size
                    override fun onOpenUserScripts() {
                        activePanel = BrowserPanel.USERSCRIPTS
                    }
                },
                onForwardKeyEvent = onForwardKeyEvent,
                onForwardMotionEvent = onForwardMotionEvent,
                onUrlChanged = { url, title ->
                    secondaryUrl = url
                    val entry = HistoryItem(title = title.ifBlank { url }, url = url)
                    history = (listOf(entry) + history.filterNot { it.url == url }).take(100)
                    prefs.saveHistory(history)
                },
                gamepadTargetProvider = { latestGamepadTarget },
                onExitApp = {
                    DualScreenSession.dismissSecondary()
                    spanEngine.stop()
                    (context as? android.app.Activity)?.finishAndRemoveTask()
                },
                onRequestClose = {
                    dualScreenActive = false
                    spanMode = false
                }
            )
            DualScreenSession.launchOrBringToFront(context, targetDisplay.displayId)
        } else {
            DualScreenSession.dismissSecondary()
        }
        onDispose {
            if ((context as? android.app.Activity)?.isFinishing == true) {
                DualScreenSession.dismissSecondary()
            }
        }
    }

    LaunchedEffect(spanMode, dualScreenActive, topScreenActive, bottomScreenActive, presentation, activeTabId) {
        if (spanMode && dualScreenActive && !bottomScreenActive) {
            secondaryDisplay?.let { DualScreenSession.launchOrBringToFront(context, it.displayId) }
        }
        val spanActive = spanMode && dualScreenActive && topScreenActive && bottomScreenActive
        presentation?.updatePresentationMode(spanActive)
        webViews[activeTabId]?.let { wv ->
            if (spanActive) {
                wv.onPause()
            } else {
                wv.onResume()
                wv.resumeTimers()
            }
        }
    }

    LaunchedEffect(bottomBrightness, bottomWarmth, presentation) {
        presentation?.updateBottomColor(bottomBrightness, bottomWarmth)
    }

    LaunchedEffect(topBrightness, topWarmth, activeTabId, topWebViewTrigger) {
        val wv = webViews[activeTabId] ?: return@LaunchedEffect
        if (topBrightness == 0 && topWarmth == 0) {
            topColorPaint.colorFilter = null
            wv.setLayerType(android.view.View.LAYER_TYPE_NONE, null)
        } else {
            val base = 1f + topBrightness * 0.01f
            val r = (base + topWarmth * 0.004f).coerceIn(0.5f, 1.5f)
            val g = base.coerceIn(0.5f, 1.5f)
            val b = (base - topWarmth * 0.005f).coerceIn(0.5f, 1.5f)
            topColorPaint.colorFilter = android.graphics.ColorMatrixColorFilter(
                android.graphics.ColorMatrix().apply { setScale(r, g, b, 1f) }
            )
            wv.setLayerType(android.view.View.LAYER_TYPE_HARDWARE, topColorPaint)
        }
        wv.invalidate()
    }

    LaunchedEffect(spanMode, bottomTouchpad, presentation) {
        presentation?.updateTouchpadVisibility(spanMode && bottomTouchpad)
    }

    LaunchedEffect(currentTheme, customPrimaryInt, presentation) {
        presentation?.updateTheme(currentTheme, customPrimaryInt)
    }

    LaunchedEffect(isEditingText) {
        if (isEditingText) {
            runCatching { addressFocusRequester.requestFocus() }
        }
    }

    LaunchedEffect(hingeGapDp) {
        if (spanEngine.isRunning()) {
            val gapPx = (hingeGapDp * context.resources.displayMetrics.density).toInt()
            spanEngine.updateHingeGapPx(gapPx)
        }
    }

    val viewportReady = topViewportSize.width > 0 && topViewportSize.height > 0

    DisposableEffect(spanMode, dualScreenActive, secondaryDisplay, jsEnabled, viewportReady, spanRestartTrigger) {
        val secDisplay = secondaryDisplay
        if (spanMode && dualScreenActive && secDisplay != null && viewportReady) {
            val topW = topViewportSize.width
            val topH = topViewportSize.height
            val secMetrics = android.util.DisplayMetrics()
            @Suppress("DEPRECATION")
            secDisplay.getRealMetrics(secMetrics)
            val (bottomW, bottomH) = if (secMetrics.widthPixels > 0 && secMetrics.heightPixels > 0) {
                val minDim = minOf(secMetrics.widthPixels, secMetrics.heightPixels)
                val maxDim = maxOf(secMetrics.widthPixels, secMetrics.heightPixels)
                if (topW >= topH) maxDim to minDim else minDim to maxDim
            } else {
                (topW * 0.6458f).toInt().coerceAtLeast(240) to (topW * 0.5625f).toInt().coerceAtLeast(240)
            }
            val dpi = context.resources.displayMetrics.densityDpi
            val gapPx = (hingeGapDp * context.resources.displayMetrics.density).toInt()
            val spanInitialUrl = if (spanSource == SpanSource.BOTTOM) {
                presentation?.currentUrl()?.takeIf { it.isNotBlank() } ?: secondaryUrl
            } else {
                activeTab.url
            }

            spanEngine.start(
                context = context,
                widthPx = topW,
                topHeightPx = topH,
                bottomHeightPx = bottomH,
                bottomWidthPx = bottomW,
                hingeGapPx = gapPx,
                dpi = dpi,
                initialUrl = spanInitialUrl,
                jsEnabled = jsEnabled,
                adBlockEnabledProvider = { adBlockEnabled },
                userScriptsProvider = { Triple(forceDarkWeb, enableCopyScript, userScripts) },
                onAdBlocked = { adBlockedCount = AdBlocker.blockedCount() },
                onPageInfoChanged = { url, title, canBack, canForward ->
                    addressText = url
                    canGoBack = canBack
                    canGoForward = canForward
                    if (spanSource == SpanSource.BOTTOM) {
                        secondaryUrl = url
                    } else {
                        tabs = tabs.map {
                            if (it.id == activeTab.id) it.copy(url = url, title = title) else it
                        }
                    }
                    if (!activeTab.isIncognito) {
                        val entry = HistoryItem(title = title.ifBlank { url }, url = url)
                        history = (listOf(entry) + history.filterNot { it.url == url }).take(100)
                        prefs.saveHistory(history)
                    }
                },
                onProgressChanged = { newProgress ->
                    loadProgress = if (newProgress in 1..99) newProgress / 100f else 0f
                }
            )
        } else {
            val lastSpanUrl = spanEngine.currentUrl()
            spanEngine.stop()
            if (!lastSpanUrl.isNullOrBlank()) {
                if (spanSource == SpanSource.BOTTOM) {
                    secondaryUrl = lastSpanUrl
                    presentation?.loadUrl(lastSpanUrl)
                } else if (lastSpanUrl != webViews[activeTabId]?.url) {
                    webViews[activeTabId]?.loadUrl(lastSpanUrl)
                }
            }
        }
        onDispose {
            spanEngine.stop()
        }
    }

    // Cleanup WebViews when activity disposes
    DisposableEffect(Unit) {
        onDispose {
            spanEngine.stop()
            webViews.values.forEach { it.destroy() }
            webViews.clear()
        }
    }

    LaunchedEffect(Unit) {
        onRegisterPanelBack {
            if (activePanel != BrowserPanel.NONE) {
                activePanel = BrowserPanel.NONE
                topMenuOpenTrigger += 1
                true
            } else {
                false
            }
        }
    }

    fun performGoBackActive() {
        val wentBack = if (spanMode && spanEngine.isRunning()) {
            spanEngine.goBack()
        } else if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
            presentation?.goBackIfPossible() == true
        } else {
            val wv = webViews[activeTabId]
            if (wv != null && wv.canGoBack()) {
                wv.goBack()
                true
            } else {
                false
            }
        }
        if (!wentBack) {
            if (!spanMode && gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                presentation?.showToast(R.string.toast_already_first_page)
            } else {
                Toast.makeText(context, context.getString(R.string.toast_already_first_page), Toast.LENGTH_SHORT).show()
            }
        }
    }

    BackHandler(enabled = true) {
        when {
            activePanel != BrowserPanel.NONE -> {
                activePanel = BrowserPanel.NONE
                topMenuOpenTrigger += 1
            }
            showGamepadGuidePopup -> {
                showGamepadGuidePopup = false
                topMenuOpenTrigger += 1
            }
            findBarVisible -> {
                findBarVisible = false
                findQuery = ""
                findMatchActive = 0
                findMatchTotal = 0
                webViews[activeTabId]?.clearMatches()
                topMenuOpenTrigger += 1
            }
            isEditingText -> {
                focusManager.clearFocus()
            }
            else -> {
                performGoBackActive()
            }
        }
    }

    val isBookmarked = bookmarks.any { it.url == activeTab.url }

    fun navigateActiveTab(rawInput: String) {
        val target = UrlResolver.resolveInput(rawInput, searchEngine)
        addressText = target
        if (spanMode && spanEngine.isRunning()) {
            spanEngine.loadUrl(target)
        } else {
            webViews[activeTabId]?.loadUrl(target)
        }
        focusManager.clearFocus()
    }

    fun openTab(url: String = BrowserTab.DEFAULT_HOME_URL, incognito: Boolean = false) {
        val tab = BrowserTab(url = url, isIncognito = incognito)
        tabs = tabs + tab
        activeTabId = tab.id
        addressText = url
        activePanel = BrowserPanel.NONE
    }

    fun closeTab(tabId: String) {
        val removed = webViews.remove(tabId)
        removed?.destroy()
        val remaining = tabs.filterNot { it.id == tabId }
        if (remaining.isEmpty()) {
            val fresh = BrowserTab()
            tabs = listOf(fresh)
            activeTabId = fresh.id
            addressText = fresh.url
        } else {
            tabs = remaining
            if (activeTabId == tabId) {
                val next = remaining.last()
                activeTabId = next.id
                addressText = next.url
            }
        }
    }

    val gamepadActions = remember(activeTabId, tabs, dualScreenActive, gamepadTarget, spanMode, presentation) {
        object : GamepadActions {
            override fun scrollActive(dx: Int, dy: Int) {
                if (spanMode && spanEngine.isRunning()) {
                    spanEngine.scrollBy(dx, dy)
                } else if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    presentation?.scrollBy(dx, dy)
                } else {
                    webViews[activeTabId]?.scrollBy(dx, dy)
                }
            }

            override fun goBackActive() {
                performGoBackActive()
            }

            override fun goForwardActive() {
                if (spanMode && spanEngine.isRunning()) {
                    spanEngine.goForward()
                } else if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    presentation?.goForwardIfPossible()
                } else {
                    webViews[activeTabId]?.let { if (it.canGoForward()) it.goForward() }
                }
            }

            override fun previousTab() {
                if (tabs.size <= 1) return
                val idx = tabs.indexOfFirst { it.id == activeTabId }.coerceAtLeast(0)
                val prev = tabs[(idx - 1 + tabs.size) % tabs.size]
                activeTabId = prev.id
                addressText = prev.url
            }

            override fun nextTab() {
                if (tabs.size <= 1) return
                val idx = tabs.indexOfFirst { it.id == activeTabId }.coerceAtLeast(0)
                val next = tabs[(idx + 1) % tabs.size]
                activeTabId = next.id
                addressText = next.url
            }

            override fun refreshActive() {
                if (spanMode && spanEngine.isRunning()) {
                    spanEngine.reload()
                } else if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    presentation?.reloadPage()
                } else {
                    webViews[activeTabId]?.reload()
                }
            }

            override fun swapScreens() {
                if (!dualScreenActive || presentation == null) return
                performSwapScreens()
            }

            override fun setTargetScreen(target: GamepadTargetScreen) {
                if (spanMode) return
                if (!dualScreenActive || presentation == null) {
                    gamepadTarget = GamepadTargetScreen.TOP
                    return
                }
                gamepadTarget = target
                val msgRes = if (gamepadTarget == GamepadTargetScreen.TOP) {
                    topMenuFocusTrigger += 1
                    R.string.toast_gamepad_target_top
                } else {
                    presentation?.focusOpenPopup()
                    R.string.toast_gamepad_target_bottom
                }
                Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
            }

            override fun toggleTargetScreen() {
                val next = if (gamepadTarget == GamepadTargetScreen.TOP) {
                    GamepadTargetScreen.BOTTOM
                } else {
                    GamepadTargetScreen.TOP
                }
                setTargetScreen(next)
            }

            override fun toggleSpanMode() {
                if (!dualScreenActive || secondaryDisplay == null) return
                spanMode = !spanMode
                presentation?.updatePresentationMode(spanMode && dualScreenActive)
                val msgRes = if (spanMode) R.string.toast_span_on else R.string.toast_span_off
                Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
            }

            override fun setSpanSource(source: SpanSource) {
                spanSource = source
                prefs.spanSource = source
                val labelRes = if (source == SpanSource.TOP) {
                    R.string.action_span_source_top
                } else {
                    R.string.action_span_source_bottom
                }
                Toast.makeText(context, context.getString(labelRes), Toast.LENGTH_SHORT).show()
                if (spanMode && spanEngine.isRunning()) {
                    val targetUrl = if (source == SpanSource.BOTTOM) secondaryUrl else activeTab.url
                    if (targetUrl.isNotBlank() && targetUrl != spanEngine.currentUrl()) {
                        spanEngine.loadUrl(targetUrl)
                    }
                }
            }

            override fun moveCursor(dx: Float, dy: Float) {
                if (spanMode && spanEngine.isRunning()) {
                    spanEngine.moveCursorBy(dx, dy)
                } else if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    presentation?.moveCursorBy(dx, dy)
                } else {
                    val w = topViewportSize.width.toFloat()
                    val h = topViewportSize.height.toFloat()
                    if (w <= 0f || h <= 0f) return
                    if (!topCursorVisible) {
                        topCursorX = w * 0.5f
                        topCursorY = h * 0.5f
                        topCursorVisible = true
                        GamepadController.clearWebFocus(webViews[latestActiveTabId])
                    }
                    topCursorX = (topCursorX + dx).coerceIn(0f, w - 1f)
                    topCursorY = (topCursorY + dy).coerceIn(0f, h - 1f)
                }
            }

            override fun clickAtCursor(): Boolean {
                if (spanMode && spanEngine.isRunning()) {
                    if (!spanEngine.cursorVisible) return false
                    spanEngine.tapAtCursor()
                    return true
                }
                if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    return presentation?.tapAtCursor() == true
                }
                if (!topCursorVisible) return false
                val wv = webViews[latestActiveTabId] ?: return false
                val now = android.os.SystemClock.uptimeMillis()
                val down = MotionEvent.obtain(now, now, MotionEvent.ACTION_DOWN, topCursorX, topCursorY, 0)
                val up = MotionEvent.obtain(now, now + 40, MotionEvent.ACTION_UP, topCursorX, topCursorY, 0)
                wv.dispatchTouchEvent(down)
                wv.dispatchTouchEvent(up)
                down.recycle()
                up.recycle()
                return true
            }

            override fun moveWebFocus(keyCode: Int): Boolean {
                if (spanMode && spanEngine.isRunning()) {
                    return spanEngine.moveWebFocus(keyCode)
                }
                if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    return presentation?.moveWebFocus(keyCode) == true
                }
                topCursorVisible = false
                return GamepadController.moveWebFocus(webViews[latestActiveTabId], keyCode)
            }

            override fun clickWebFocus(): Boolean {
                if (spanMode && spanEngine.isRunning()) {
                    return spanEngine.clickWebFocus()
                }
                if (gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    return presentation?.clickWebFocus() == true
                }
                return GamepadController.clickWebFocus(webViews[latestActiveTabId])
            }

            override fun openMenu() {
                if (!spanMode && gamepadTarget == GamepadTargetScreen.BOTTOM && dualScreenActive && presentation != null) {
                    presentation?.toggleFloatingMenu()
                } else {
                    topMenuToggleTrigger += 1
                }
            }

            override fun dispatchToBottomPopup(event: KeyEvent): Boolean {
                if (spanMode || gamepadTarget != GamepadTargetScreen.BOTTOM) return false
                val pres = presentation ?: return false
                if (!pres.hasOpenPopup()) return false
                return pres.dispatchKeyToOpenPopup(event)
            }
        }
    }

    LaunchedEffect(gamepadActions, gamepadEnabled, isEditingText, activePanel, findBarVisible, topMenuExpanded) {
        onRegisterGamepad(gamepadActions, gamepadEnabled, isEditingText || activePanel != BrowserPanel.NONE || findBarVisible || topMenuExpanded)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopLoadProgressBar(loadProgressProvider = { loadProgress })

        // Main WebView container (uses full vertical space below top bar)
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .navigationBarsPadding()
                .onGloballyPositioned { topViewportSize = it.size }
        ) {
            androidx.compose.runtime.key(topWebViewTrigger) {
                AndroidView(
                    factory = { ctx ->
                    WebView(ctx).apply {
                        layoutParams = android.view.ViewGroup.LayoutParams(
                            android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                            android.view.ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        settings.javaScriptEnabled = jsEnabled
                        settings.domStorageEnabled = true
                        settings.databaseEnabled = true
                        settings.useWideViewPort = true
                        settings.loadWithOverviewMode = true
                        settings.builtInZoomControls = true
                        settings.displayZoomControls = false
                        settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE
                        UrlResolver.enableWebCompat(this)
                    }
                },
                update = { container ->
                    // Keep active WebView synced
                    if (container.settings.javaScriptEnabled != jsEnabled) {
                        container.settings.javaScriptEnabled = jsEnabled
                    }
                    if (webViews[activeTab.id] !== container) {
                        webViews[activeTab.id] = container
                        container.webViewClient = object : WebViewClient() {
                            override fun shouldInterceptRequest(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): WebResourceResponse? {
                                val reqUrl = request?.url?.toString()
                                if (adBlockEnabled && AdBlocker.shouldBlockUrl(reqUrl)) {
                                    AdBlocker.recordBlocked()
                                    return AdBlocker.emptyResponse()
                                }
                                return super.shouldInterceptRequest(view, request)
                            }

                            override fun shouldOverrideUrlLoading(
                                view: WebView?,
                                request: WebResourceRequest?
                            ): Boolean {
                                val uri = request?.url ?: return false
                                return UrlResolver.handleNonHttpUri(view, uri)
                            }

                            override fun doUpdateVisitedHistory(view: WebView?, url: String?, isReload: Boolean) {
                                super.doUpdateVisitedHistory(view, url, isReload)
                                if (!url.isNullOrBlank()) {
                                    addressText = url
                                    view?.tag = url
                                    tabs = tabs.map {
                                        if (it.id == activeTab.id) it.copy(url = url) else it
                                    }
                                }
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                super.onPageFinished(view, url)
                                adBlockedCount = AdBlocker.blockedCount()
                                canGoBack = view?.canGoBack() == true
                                canGoForward = view?.canGoForward() == true
                                if (!url.isNullOrBlank()) {
                                    val pageTitle = view?.title.orEmpty()
                                    addressText = url
                                    view?.tag = url
                                    tabs = tabs.map {
                                        if (it.id == activeTab.id) it.copy(url = url, title = pageTitle) else it
                                    }
                                    UserScriptManager.injectScripts(
                                        view,
                                        url,
                                        forceDarkWeb,
                                        enableCopyScript,
                                        userScripts
                                    )
                                    if (!activeTab.isIncognito) {
                                        val entry = HistoryItem(title = pageTitle.ifBlank { url }, url = url)
                                        history = (listOf(entry) + history.filterNot { it.url == url }).take(100)
                                        prefs.saveHistory(history)
                                    }
                                }
                            }
                        }
                        container.webChromeClient = object : WebChromeClient() {
                            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                loadProgress = if (newProgress in 1..99) newProgress / 100f else 0f
                            }
                        }
                        if (container.tag != activeTab.url) {
                            container.tag = activeTab.url
                            if (container.url != activeTab.url) {
                                container.loadUrl(activeTab.url)
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
            }

            if (spanMode && dualScreenActive) {
                AndroidView(
                    factory = { ctx -> SpanViewportView(ctx, spanEngine, isBottomViewport = false) },
                    update = { view -> view.setColorCalibration(topBrightness, topWarmth) },
                    modifier = Modifier.fillMaxSize()
                )
            } else if (topCursorVisible) {
                val cursorAccentInt = android.graphics.Color.rgb(
                    (MaterialTheme.colorScheme.primary.red * 255).toInt(),
                    (MaterialTheme.colorScheme.primary.green * 255).toInt(),
                    (MaterialTheme.colorScheme.primary.blue * 255).toInt()
                )
                AndroidView(
                    factory = { ctx -> CursorOverlayView(ctx) },
                    update = { overlay ->
                        overlay.accentColor = cursorAccentInt
                        overlay.updateCursor(topCursorX, topCursorY, topCursorVisible)
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Draggable floating menu button with isolated recompose scope
            FloatingMenuButton(
                isRainbow = currentTheme == ThorTheme.RAINBOW,
                openMenuTrigger = topMenuOpenTrigger,
                toggleMenuTrigger = topMenuToggleTrigger,
                focusTrigger = topMenuFocusTrigger,
                isGamepadTarget = spanMode || gamepadTarget == GamepadTargetScreen.TOP,
                onStartPressed = { gamepadActions.toggleSpanMode() },
                onForwardKeyEvent = onForwardKeyEvent,
                onExpandedChanged = { topMenuExpanded = it },
                extraPopupExpanded = showGamepadGuidePopup || findBarVisible,
                onDismissExtraPopup = {
                    showGamepadGuidePopup = false
                    if (findBarVisible) {
                        findBarVisible = false
                        findQuery = ""
                        findMatchActive = 0
                        findMatchTotal = 0
                        webViews[activeTabId]?.clearMatches()
                    }
                },
                extraPopupContent = {
                    if (findBarVisible) {
                        Row(
                            modifier = Modifier
                                .width(304.dp)
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .border(
                                        1.dp,
                                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.14f),
                                        RoundedCornerShape(8.dp)
                                    )
                                    .padding(horizontal = 8.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                BasicTextField(
                                    value = findQuery,
                                    onValueChange = { q ->
                                        findQuery = q
                                        val wv = webViews[activeTabId]
                                        if (wv != null) {
                                            if (q.isEmpty()) {
                                                wv.clearMatches()
                                                findMatchActive = 0
                                                findMatchTotal = 0
                                            } else {
                                                wv.setFindListener { activeOrdinal, numberOfMatches, _ ->
                                                    findMatchTotal = numberOfMatches
                                                    findMatchActive = if (numberOfMatches > 0) activeOrdinal + 1 else 0
                                                }
                                                wv.findAllAsync(q)
                                            }
                                        }
                                    },
                                    singleLine = true,
                                    textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface, fontSize = 13.sp),
                                    cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                    modifier = Modifier.fillMaxWidth(),
                                    decorationBox = { inner ->
                                        if (findQuery.isEmpty()) {
                                            Text(
                                                text = stringResource(R.string.find_placeholder),
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                fontSize = 13.sp
                                            )
                                        }
                                        inner()
                                    }
                                )
                            }
                            Text(
                                text = "$findMatchActive/$findMatchTotal",
                                fontSize = 12.sp,
                                style = TextStyle(fontFeatureSettings = "tnum"),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 6.dp)
                            )
                            Text(
                                text = "▲",
                                fontSize = 14.sp,
                                color = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_BLUE) else MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .clickable { webViews[activeTabId]?.findNext(false) }
                                    .padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                            Text(
                                text = "▼",
                                fontSize = 14.sp,
                                color = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_GREEN) else MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .clickable { webViews[activeTabId]?.findNext(true) }
                                    .padding(horizontal = 6.dp, vertical = 4.dp)
                            )
                            Text(
                                text = "×",
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .clickable {
                                        findBarVisible = false
                                        findQuery = ""
                                        findMatchActive = 0
                                        findMatchTotal = 0
                                        webViews[activeTabId]?.clearMatches()
                                    }
                                    .padding(start = 6.dp, end = 2.dp, top = 2.dp, bottom = 2.dp)
                            )
                        }
                    } else {
                        val guideGroups = listOf(
                            Triple(
                                R.string.gamepad_group_nav,
                                Color(ThorTheme.RAINBOW_BLUE),
                                listOf(
                                    R.string.gamepad_key_dpad to R.string.gamepad_desc_dpad,
                                    R.string.gamepad_key_lstick to R.string.gamepad_desc_lstick,
                                    R.string.gamepad_key_rstick to R.string.gamepad_desc_rstick,
                                    R.string.gamepad_key_a to R.string.gamepad_desc_a,
                                    R.string.gamepad_key_b to R.string.gamepad_desc_b
                                )
                            ),
                            Triple(
                                R.string.gamepad_group_browser,
                                Color(ThorTheme.RAINBOW_GREEN),
                                listOf(
                                    R.string.gamepad_key_l1r1 to R.string.gamepad_desc_l1r1,
                                    R.string.gamepad_key_l2r2 to R.string.gamepad_desc_l2r2,
                                    R.string.gamepad_key_y to R.string.gamepad_desc_y
                                )
                            ),
                            Triple(
                                R.string.gamepad_group_screen,
                                Color(ThorTheme.RAINBOW_YELLOW),
                                listOf(
                                    R.string.gamepad_key_x to R.string.gamepad_desc_x,
                                    R.string.gamepad_key_select to R.string.gamepad_desc_select,
                                    R.string.gamepad_key_select_right to R.string.gamepad_desc_select_right
                                )
                            ),
                            Triple(
                                R.string.gamepad_group_menu,
                                Color(ThorTheme.RAINBOW_RED),
                                listOf(
                                    R.string.gamepad_key_start to R.string.gamepad_desc_start,
                                    R.string.gamepad_key_start_dpad to R.string.gamepad_desc_start_dpad
                                )
                            )
                        )
                    Column(
                        modifier = Modifier
                            .widthIn(min = 460.dp, max = 560.dp)
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = stringResource(R.string.action_gamepad_guide),
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.action_close),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .size(16.dp)
                                    .clickable { showGamepadGuidePopup = false }
                            )
                        }
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outlineVariant,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                        guideGroups.forEachIndexed { groupIdx, (groupTitleRes, groupColor, items) ->
                            if (groupIdx > 0) {
                                HorizontalDivider(
                                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f),
                                    modifier = Modifier.padding(vertical = 3.dp)
                                )
                            }
                            Text(
                                text = stringResource(groupTitleRes),
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = groupColor
                            )
                            items.forEach { (keyRes, descRes) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 1.dp),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    GamepadGuideKeyChips(keyRes = keyRes, groupColor = groupColor)
                                    Text(
                                        text = stringResource(descRes),
                                        fontSize = 11.5.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                    }
                },
                menuFooter = {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            val isRainbow = currentTheme == ThorTheme.RAINBOW
                            val hints = listOf(
                                Triple("A:", R.string.menu_hint_confirm, if (isRainbow) Color(ThorTheme.RAINBOW_GREEN) else MaterialTheme.colorScheme.primary),
                                Triple("B:", R.string.menu_hint_back, if (isRainbow) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.primary)
                            )
                            hints.forEach { (keyLabel, descRes, keyColor) ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = keyLabel,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = keyColor
                                    )
                                    Text(
                                        text = stringResource(descRes),
                                        fontSize = 11.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(Modifier.weight(1f))
                            var exitFocused by remember { mutableStateOf(false) }
                            val exitColor = Color(0xFFEF4444)
                            val triggerExit = {
                                presentation?.dismiss()
                                spanEngine.stop()
                                (context as? android.app.Activity)?.finishAndRemoveTask()
                                Unit
                            }
                            Text(
                                text = stringResource(R.string.action_exit_app),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = exitColor,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (exitFocused) exitColor.copy(alpha = 0.14f) else Color.Transparent)
                                    .then(
                                        if (exitFocused) {
                                            Modifier.border(1.dp, exitColor.copy(alpha = 0.68f), RoundedCornerShape(6.dp))
                                        } else {
                                            Modifier
                                        }
                                    )
                                    .onFocusChanged { exitFocused = it.isFocused }
                                    .then(Modifier.onKeyEventCompat { keyEvent ->
                                        if (keyEvent.key == Key.ButtonA &&
                                            keyEvent.type == KeyEventType.KeyDown &&
                                            keyEvent.nativeKeyEvent.repeatCount == 0
                                        ) {
                                            triggerExit()
                                            true
                                        } else {
                                            false
                                        }
                                    })
                                    .clickable(onClick = triggerExit)
                                    .padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            ) { dismissMenu ->
                var menuUrlInput by remember(activeTab.url) { mutableStateOf(activeTab.url) }
                Column(
                    modifier = Modifier
                        .widthIn(min = 270.dp, max = 330.dp)
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        TactileIconButton(
                            onClick = {
                                dismissMenu()
                                if (spanMode && spanEngine.isRunning()) {
                                    spanEngine.goBack()
                                } else {
                                    webViews[activeTabId]?.let { if (it.canGoBack()) it.goBack() }
                                }
                            },
                            enabled = canGoBack,
                            size = 34.dp
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.action_back), modifier = Modifier.size(18.dp))
                        }
                        TactileIconButton(
                            onClick = {
                                dismissMenu()
                                if (spanMode && spanEngine.isRunning()) {
                                    spanEngine.goForward()
                                } else {
                                    webViews[activeTabId]?.let { if (it.canGoForward()) it.goForward() }
                                }
                            },
                            enabled = canGoForward,
                            size = 34.dp
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = stringResource(R.string.action_forward), modifier = Modifier.size(18.dp))
                        }
                        TactileIconButton(
                            onClick = {
                                dismissMenu()
                                if (spanMode && spanEngine.isRunning()) {
                                    spanEngine.reload()
                                } else {
                                    val wv = webViews[activeTabId]
                                    if (loadProgress in 0.01f..0.99f) wv?.stopLoading() else wv?.reload()
                                }
                            },
                            size = 34.dp
                        ) {
                            Icon(
                                imageVector = if (loadProgress in 0.01f..0.99f) Icons.Rounded.Close else Icons.Rounded.Refresh,
                                contentDescription = stringResource(R.string.action_refresh),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        if (dualScreenActive && !spanMode) {
                            TactileIconButton(
                                onClick = {
                                    dismissMenu()
                                    secondaryUrl = activeTab.url
                                    presentation?.loadUrl(activeTab.url)
                                    Toast.makeText(
                                        context,
                                        context.getString(R.string.toast_sent_to_bottom),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                size = 34.dp
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_download_bottom),
                                    contentDescription = stringResource(R.string.action_send_to_secondary),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Surface(
                            onClick = {
                                dismissMenu()
                                activePanel = BrowserPanel.TABS
                            },
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(
                                1.dp,
                                if (currentTheme == ThorTheme.RAINBOW) {
                                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
                                } else {
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
                                }
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Rounded.Tab,
                                    contentDescription = stringResource(R.string.action_tabs),
                                    tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(
                                    text = stringResource(R.string.action_tabs_count, tabs.size),
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface,
                                    style = TextStyle(fontFeatureSettings = "tnum")
                                )
                            }
                        }
                        if (spanMode && dualScreenActive) {
                            Surface(
                                onClick = {
                                    spanEngine.toggleBottomPanLock()
                                },
                                shape = RoundedCornerShape(8.dp),
                                color = if (bottomPanLocked) {
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceVariant
                                },
                                border = BorderStroke(
                                    1.dp,
                                    if (bottomPanLocked) {
                                        MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)
                                    } else {
                                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.14f)
                                    }
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        Icons.Rounded.Lock,
                                        contentDescription = stringResource(
                                            if (bottomPanLocked) R.string.action_span_pan_locked else R.string.action_span_pan_unlocked
                                        ),
                                        tint = if (bottomPanLocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(Modifier.width(3.dp))
                                    Text(
                                        text = stringResource(
                                            if (bottomPanLocked) R.string.action_span_pan_locked_short else R.string.action_span_pan_unlocked_short
                                        ),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (bottomPanLocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    var urlEditing by remember { mutableStateOf(false) }
                    var urlRowFocused by remember { mutableStateOf(false) }
                    val urlFocusRequester = remember { FocusRequester() }
                    LaunchedEffect(urlEditing) {
                        if (urlEditing) {
                            urlFocusRequester.requestFocus()
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(9.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .border(
                                width = if (urlRowFocused || urlEditing) 1.5.dp else 1.dp,
                                color = if (urlRowFocused || urlEditing) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.14f)
                                },
                                shape = RoundedCornerShape(9.dp)
                            )
                            .then(
                                if (!urlEditing) {
                                    Modifier
                                        .onFocusChanged { urlRowFocused = it.isFocused }
                                        .focusable()
                                        .clickable { urlEditing = true }
                                        .onPreviewKeyEvent { keyEvent ->
                                            if (keyEvent.type == KeyEventType.KeyDown &&
                                                (keyEvent.key == Key.ButtonA || keyEvent.key == Key.Enter || keyEvent.key == Key.DirectionCenter)
                                            ) {
                                                urlEditing = true
                                                true
                                            } else {
                                                false
                                            }
                                        }
                                } else {
                                    Modifier
                                }
                            )
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val focusManager = LocalFocusManager.current
                        if (!urlEditing) {
                            Text(
                                text = menuUrlInput.ifBlank { stringResource(R.string.url_placeholder) },
                                color = if (menuUrlInput.isBlank()) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                        } else {
                            BasicTextField(
                                value = menuUrlInput,
                                onValueChange = { menuUrlInput = it },
                                singleLine = true,
                                textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface, fontSize = 13.sp),
                                cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Uri,
                                    imeAction = ImeAction.Go
                                ),
                                keyboardActions = KeyboardActions(
                                    onGo = {
                                        dismissMenu()
                                        navigateActiveTab(menuUrlInput)
                                    }
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .focusRequester(urlFocusRequester)
                                    .onPreviewKeyEvent { keyEvent ->
                                        if (keyEvent.type == KeyEventType.KeyDown) {
                                            when (keyEvent.key) {
                                                Key.DirectionDown -> focusManager.moveFocus(FocusDirection.Down)
                                                Key.DirectionUp -> focusManager.moveFocus(FocusDirection.Up)
                                                Key.Escape, Key.Back, Key.ButtonB -> {
                                                    urlEditing = false
                                                    true
                                                }
                                                else -> false
                                            }
                                        } else {
                                            false
                                        }
                                    },
                                decorationBox = { inner ->
                                    if (menuUrlInput.isEmpty()) {
                                        Text(
                                            text = stringResource(R.string.url_placeholder),
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            fontSize = 13.sp
                                        )
                                    }
                                    inner()
                                }
                            )
                        }
                        if (menuUrlInput.isNotEmpty()) {
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.action_close),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier
                                    .size(15.dp)
                                    .clickable { menuUrlInput = "" }
                            )
                        }
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.action_go),
                            color = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable {
                                    dismissMenu()
                                    navigateActiveTab(menuUrlInput)
                                }
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                CompactMenuItem(
                    text = {
                        Text(
                            stringResource(
                                if (isBookmarked) R.string.action_remove_bookmark else R.string.action_add_bookmark
                            )
                        )
                    },
                    leadingIcon = {
                        val rainbowGold = Color(ThorTheme.RAINBOW_YELLOW)
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = null,
                            tint = when {
                                isBookmarked && currentTheme == ThorTheme.RAINBOW -> rainbowGold
                                isBookmarked -> MaterialTheme.colorScheme.primary
                                currentTheme == ThorTheme.RAINBOW -> rainbowGold
                                else -> MaterialTheme.colorScheme.onSurface
                            }
                        )
                    },
                    onClick = {
                        dismissMenu()
                        if (isBookmarked) {
                            bookmarks = bookmarks.filterNot { it.url == activeTab.url }
                            prefs.saveBookmarks(bookmarks)
                            Toast.makeText(context, context.getString(R.string.toast_bookmark_removed), Toast.LENGTH_SHORT).show()
                        } else {
                            val entry = BookmarkItem(
                                title = activeTab.title.ifBlank { activeTab.url },
                                url = activeTab.url
                            )
                            bookmarks = listOf(entry) + bookmarks
                            prefs.saveBookmarks(bookmarks)
                            Toast.makeText(context, context.getString(R.string.toast_bookmark_added), Toast.LENGTH_SHORT).show()
                        }
                    }
                )
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_bookmarks)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.Bookmark,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        activePanel = BrowserPanel.BOOKMARKS
                    }
                )
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_history)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.History,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        activePanel = BrowserPanel.HISTORY
                    }
                )
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_find_in_page)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.Search,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        showGamepadGuidePopup = false
                        findBarVisible = !findBarVisible
                        if (!findBarVisible) {
                            findQuery = ""
                            findMatchActive = 0
                            findMatchTotal = 0
                            webViews[activeTabId]?.clearMatches()
                        }
                    }
                )
                if (spanMode && dualScreenActive) {
                    CompactMenuItem(
                        text = { Text(stringResource(R.string.action_screenshot)) },
                        leadingIcon = {
                            Icon(
                                Icons.Rounded.CameraAlt,
                                contentDescription = null,
                                tint = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = {
                            dismissMenu()
                            val bmp = spanEngine.captureStitchedBitmap()
                            val saved = bmp?.let { b ->
                                ScreenCaptureHelper.saveBitmapToGallery(context, b).also { b.recycle() }
                            } ?: false
                            val msgRes = if (saved) R.string.toast_screenshot_saved else R.string.toast_screenshot_failed
                            Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
                        }
                    )
                } else {
                    CompactMenuItem(
                        text = { Text(stringResource(R.string.action_screenshot_top)) },
                        leadingIcon = {
                            Icon(
                                Icons.Rounded.CameraAlt,
                                contentDescription = null,
                                tint = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = {
                            dismissMenu()
                            val wv = webViews[activeTabId]
                            val bmp = if (wv != null && wv.width > 0 && wv.height > 0) {
                                android.graphics.Bitmap.createBitmap(
                                    wv.width,
                                    wv.height,
                                    android.graphics.Bitmap.Config.ARGB_8888
                                ).also { b -> wv.draw(android.graphics.Canvas(b)) }
                            } else null
                            val saved = bmp?.let { b ->
                                ScreenCaptureHelper.saveBitmapToGallery(context, b).also { b.recycle() }
                            } ?: false
                            val msgRes = if (saved) R.string.toast_screenshot_saved else R.string.toast_screenshot_failed
                            Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
                        }
                    )
                }
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_long_screenshot)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.ViewStream,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        val bmp = if (spanMode && spanEngine.isRunning()) {
                            spanEngine.captureFullPageBitmap()
                        } else {
                            val wv = webViews[activeTabId]
                            if (wv != null && wv.width > 0) {
                                val density = context.resources.displayMetrics.density.coerceAtLeast(1f)
                                val fullH = (wv.contentHeight * density).toInt().coerceIn(wv.height.coerceAtLeast(1), 12000)
                                android.graphics.Bitmap.createBitmap(
                                    wv.width,
                                    fullH,
                                    android.graphics.Bitmap.Config.ARGB_8888
                                ).also { b ->
                                    val prevY = wv.scrollY
                                    wv.scrollTo(0, 0)
                                    wv.draw(android.graphics.Canvas(b))
                                    wv.scrollTo(wv.scrollX, prevY)
                                }
                            } else null
                        }
                        val saved = bmp?.let { b ->
                            ScreenCaptureHelper.saveBitmapToGallery(context, b).also { b.recycle() }
                        } ?: false
                        val msgRes = if (saved) R.string.toast_screenshot_saved else R.string.toast_screenshot_failed
                        Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
                    }
                )
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_desktop_mode)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.Computer,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    trailingIcon = {
                        if (activeTab.desktopMode) {
                            Icon(
                                Icons.Rounded.Check,
                                contentDescription = null,
                                tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    onClick = {
                        dismissMenu()
                        val nextDesktop = !activeTab.desktopMode
                        tabs = tabs.map { if (it.id == activeTab.id) it.copy(desktopMode = nextDesktop) else it }
                        webViews[activeTabId]?.let { wv ->
                            val defaultUa = WebSettings.getDefaultUserAgent(context)
                            wv.settings.userAgentString = if (nextDesktop) {
                                defaultUa.replace("Mobile", "").replace("Android", "X11; Linux x86_64")
                            } else {
                                defaultUa
                            }
                            wv.reload()
                        }
                    }
                )
                if (dualScreenActive && secondaryDisplay != null) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    CompactMenuItem(
                        text = { Text(stringResource(R.string.action_span_mode)) },
                        leadingIcon = {
                            Icon(
                                Icons.Rounded.ViewStream,
                                contentDescription = null,
                                tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurface
                            )
                        },
                        trailingIcon = {
                            if (spanMode) {
                                Icon(Icons.Rounded.Check, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                            }
                        },
                        onClick = {
                            dismissMenu()
                            spanMode = !spanMode
                            presentation?.updatePresentationMode(spanMode && dualScreenActive)
                            val msgRes = if (spanMode) R.string.toast_span_on else R.string.toast_span_off
                            Toast.makeText(context, context.getString(msgRes), Toast.LENGTH_SHORT).show()
                        }
                    )
                    if (spanMode) {
                        CompactMenuItem(
                            text = {
                                Text(
                                    stringResource(
                                        if (spanSource == SpanSource.TOP) {
                                            R.string.action_span_source_top
                                        } else {
                                            R.string.action_span_source_bottom
                                        }
                                    )
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    Icons.Rounded.SwapVert,
                                    contentDescription = null,
                                    tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                                )
                            },
                            onClick = {
                                val next = if (spanSource == SpanSource.TOP) SpanSource.BOTTOM else SpanSource.TOP
                                gamepadActions.setSpanSource(next)
                            }
                        )
                        CompactMenuItem(
                            text = { Text(stringResource(R.string.action_bottom_touchpad)) },
                            leadingIcon = {
                                Icon(
                                    Icons.Rounded.Devices,
                                    contentDescription = null,
                                    tint = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.onSurface
                                )
                            },
                            trailingIcon = {
                                if (bottomTouchpad) {
                                    Icon(Icons.Rounded.Check, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                }
                            },
                            onClick = {
                                bottomTouchpad = !bottomTouchpad
                                prefs.bottomTouchpad = bottomTouchpad
                                presentation?.updateTouchpadVisibility(spanMode && bottomTouchpad)
                            }
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                if (secondaryDisplay == null || !dualScreenActive) {
                    CompactMenuItem(
                        text = { Text(stringResource(R.string.action_reopen_top)) },
                        leadingIcon = {
                            Icon(
                                Icons.Rounded.Refresh,
                                contentDescription = null,
                                tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = {
                            dismissMenu()
                            if (spanMode && dualScreenActive) {
                                spanRestartTrigger++
                            } else {
                                webViews.remove(activeTabId)?.destroy()
                                topWebViewTrigger++
                            }
                        }
                    )
                }
                if (secondaryDisplay != null) {
                    CompactMenuItem(
                        text = { Text(stringResource(R.string.action_reopen_bottom)) },
                        leadingIcon = {
                            Icon(
                                Icons.Rounded.Refresh,
                                contentDescription = null,
                                tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )
                        },
                        onClick = {
                            dismissMenu()
                            dualScreenActive = true
                            presentationTrigger++
                        }
                    )
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_gamepad_guide)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.SportsEsports,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        findBarVisible = false
                        showGamepadGuidePopup = true
                    }
                )
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_tutorial)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.Devices,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        showTutorial = true
                    }
                )
                CompactMenuItem(
                    text = { Text(stringResource(R.string.action_settings)) },
                    leadingIcon = {
                        Icon(
                            Icons.Rounded.Settings,
                            contentDescription = null,
                            tint = if (currentTheme == ThorTheme.RAINBOW) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                        )
                    },
                    onClick = {
                        dismissMenu()
                        activePanel = BrowserPanel.SETTINGS
                    }
                )
            }
        }
    }

    // Docked Right Side Panel Sheet
    var lastRenderedPanel by remember { mutableStateOf(activePanel) }
    if (activePanel != BrowserPanel.NONE) {
        lastRenderedPanel = activePanel
    }
    val displayPanel = if (activePanel != BrowserPanel.NONE) activePanel else lastRenderedPanel
    val panelTitle = when (displayPanel) {
        BrowserPanel.NONE -> ""
        BrowserPanel.TABS -> "${stringResource(R.string.action_tabs)} (${tabs.size})"
        BrowserPanel.BOOKMARKS -> stringResource(R.string.action_bookmarks)
        BrowserPanel.HISTORY -> stringResource(R.string.action_history)
        BrowserPanel.USERSCRIPTS -> stringResource(R.string.userscripts_title)
        BrowserPanel.GAMEPAD_GUIDE -> stringResource(R.string.gamepad_guide_title)
        BrowserPanel.SETTINGS -> stringResource(R.string.settings_title)
    }

    SidePanelSheet(
        visible = activePanel != BrowserPanel.NONE,
        title = panelTitle,
        onDismiss = { activePanel = BrowserPanel.NONE },
        dimBackground = displayPanel != BrowserPanel.SETTINGS && displayPanel != BrowserPanel.TABS,
        compactWidth = displayPanel == BrowserPanel.SETTINGS || displayPanel == BrowserPanel.TABS,
        headerActions = {
            if (displayPanel == BrowserPanel.HISTORY && history.isNotEmpty()) {
                TextButton(onClick = {
                    clearedHistoryBackup = history
                    history = emptyList()
                    prefs.saveHistory(emptyList())
                }) {
                    Text(stringResource(R.string.action_clear_history), fontSize = 12.sp)
                }
            }
        }
    ) {
        when (displayPanel) {
            BrowserPanel.NONE -> Unit

            BrowserPanel.TABS -> {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = { openTab(incognito = false) },
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 7.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("+ ${stringResource(R.string.action_new_tab)}", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    OutlinedButton(
                        onClick = { openTab(incognito = true) },
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 7.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(R.string.action_incognito), fontSize = 12.5.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    gridItems(tabs, key = { it.id }) { tab ->
                        val isCurrent = tab.id == activeTab.id
                        Surface(
                            color = if (isCurrent) {
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                            } else {
                                MaterialTheme.colorScheme.surfaceVariant
                            },
                            border = BorderStroke(
                                if (isCurrent) 1.5.dp else 1.dp,
                                if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                            ),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    activeTabId = tab.id
                                    addressText = tab.url
                                    activePanel = BrowserPanel.NONE
                                }
                        ) {
                            Column(modifier = Modifier.padding(8.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    if (tab.isIncognito) {
                                        StatusChip(
                                            label = stringResource(R.string.action_incognito),
                                            accentColor = Color(0xFFCE93D8)
                                        )
                                    } else {
                                        Text(
                                            text = UrlResolver.displayHost(tab.url).ifBlank { "New" },
                                            fontSize = 11.sp,
                                            color = if (isCurrent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    TactileIconButton(onClick = { closeTab(tab.id) }, size = 24.dp) {
                                        Icon(
                                            Icons.Rounded.Close,
                                            contentDescription = stringResource(R.string.action_close),
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = tab.title.ifBlank { stringResource(R.string.untitled_page) },
                                    fontSize = 13.sp,
                                    fontWeight = if (isCurrent) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = tab.url,
                                    fontSize = 11.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            BrowserPanel.BOOKMARKS -> {
                if (bookmarks.isEmpty()) {
                    EmptyStateView(Icons.Rounded.BookmarkBorder, stringResource(R.string.no_bookmarks))
                } else {
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(bookmarks, key = { it.url }) { item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        navigateActiveTab(item.url)
                                        activePanel = BrowserPanel.NONE
                                    }
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.title, color = MaterialTheme.colorScheme.onSurface, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    Text(item.url, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                                TactileIconButton(
                                    onClick = {
                                        bookmarks = bookmarks.filterNot { it.url == item.url }
                                        prefs.saveBookmarks(bookmarks)
                                    },
                                    size = 32.dp
                                ) {
                                    Icon(Icons.Rounded.Delete, contentDescription = stringResource(R.string.action_remove_bookmark), tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }

            BrowserPanel.HISTORY -> {
                val backup = clearedHistoryBackup
                if (history.isEmpty() && backup != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(stringResource(R.string.history_cleared_prompt), color = MaterialTheme.colorScheme.onSurface, fontSize = 13.sp)
                            TextButton(onClick = {
                                history = backup
                                prefs.saveHistory(backup)
                                clearedHistoryBackup = null
                            }) {
                                Text(stringResource(R.string.action_undo), color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                }
                if (history.isEmpty()) {
                    EmptyStateView(Icons.Rounded.History, stringResource(R.string.no_history))
                } else {
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(history, key = { "${it.url}_${it.visitedAtMs}" }) { item ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        navigateActiveTab(item.url)
                                        activePanel = BrowserPanel.NONE
                                    }
                                    .padding(vertical = 8.dp)
                            ) {
                                Text(item.title, color = MaterialTheme.colorScheme.onSurface, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(item.url, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                    }
                }
            }

            BrowserPanel.USERSCRIPTS -> {
                var newName by remember { mutableStateOf("") }
                var newPattern by remember { mutableStateOf("*") }
                var newCode by remember { mutableStateOf("") }
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { newName = it },
                        label = { Text(stringResource(R.string.userscripts_name_hint)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPattern,
                        onValueChange = { newPattern = it },
                        label = { Text(stringResource(R.string.userscripts_pattern_hint)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newCode,
                        onValueChange = { newCode = it },
                        label = { Text(stringResource(R.string.userscripts_code_hint)) },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (newName.isNotBlank() && newCode.isNotBlank()) {
                                val added = UserScript(
                                    name = newName.trim(),
                                    matchPattern = newPattern.trim().ifEmpty { "*" },
                                    code = newCode
                                )
                                userScripts = listOf(added) + userScripts
                                prefs.saveUserScripts(userScripts)
                                newName = ""
                                newPattern = "*"
                                newCode = ""
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(stringResource(R.string.userscripts_add))
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    if (userScripts.isEmpty()) {
                        EmptyStateView(Icons.Rounded.Code, stringResource(R.string.userscripts_empty))
                    } else {
                        LazyColumn(modifier = Modifier.weight(1f)) {
                            items(userScripts, key = { it.id }) { script ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(script.name, color = MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                        Text(script.matchPattern, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                    }
                                    Switch(
                                        checked = script.enabled,
                                        onCheckedChange = { enabled ->
                                            userScripts = userScripts.map {
                                                if (it.id == script.id) it.copy(enabled = enabled) else it
                                            }
                                            prefs.saveUserScripts(userScripts)
                                        }
                                    )
                                    TactileIconButton(
                                        onClick = {
                                            userScripts = userScripts.filterNot { it.id == script.id }
                                            prefs.saveUserScripts(userScripts)
                                        },
                                        size = 32.dp
                                    ) {
                                        Icon(Icons.Rounded.Delete, contentDescription = stringResource(R.string.action_close), tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(18.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            BrowserPanel.GAMEPAD_GUIDE -> {
                val guideGroups = listOf(
                    Triple(
                        R.string.gamepad_group_nav,
                        Color(ThorTheme.RAINBOW_BLUE),
                        listOf(
                            R.string.gamepad_key_dpad to R.string.gamepad_desc_dpad,
                            R.string.gamepad_key_lstick to R.string.gamepad_desc_lstick,
                            R.string.gamepad_key_rstick to R.string.gamepad_desc_rstick,
                            R.string.gamepad_key_a to R.string.gamepad_desc_a,
                            R.string.gamepad_key_b to R.string.gamepad_desc_b
                        )
                    ),
                    Triple(
                        R.string.gamepad_group_browser,
                        Color(ThorTheme.RAINBOW_GREEN),
                        listOf(
                            R.string.gamepad_key_l1r1 to R.string.gamepad_desc_l1r1,
                            R.string.gamepad_key_l2r2 to R.string.gamepad_desc_l2r2,
                            R.string.gamepad_key_y to R.string.gamepad_desc_y
                        )
                    ),
                    Triple(
                        R.string.gamepad_group_screen,
                        Color(ThorTheme.RAINBOW_YELLOW),
                        listOf(
                            R.string.gamepad_key_x to R.string.gamepad_desc_x,
                            R.string.gamepad_key_select to R.string.gamepad_desc_select,
                            R.string.gamepad_key_select_right to R.string.gamepad_desc_select_right
                        )
                    ),
                    Triple(
                        R.string.gamepad_group_menu,
                        Color(ThorTheme.RAINBOW_RED),
                        listOf(
                            R.string.gamepad_key_start to R.string.gamepad_desc_start,
                            R.string.gamepad_key_start_dpad to R.string.gamepad_desc_start_dpad
                        )
                    )
                )
                Column(
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                ) {
                    guideGroups.forEachIndexed { groupIdx, (groupTitleRes, groupColor, items) ->
                        if (groupIdx > 0) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        }
                        Text(
                            text = stringResource(groupTitleRes),
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = groupColor
                        )
                        items.forEach { (keyRes, descRes) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 3.dp),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                GamepadGuideKeyChips(keyRes = keyRes, groupColor = groupColor)
                                Text(
                                    text = stringResource(descRes),
                                    fontSize = 12.5.sp,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            BrowserPanel.SETTINGS -> {
                val currentLang = remember(context) { LocaleHelper.currentLanguage(context) }
                val langs = AppLanguage.entries
                val engines = SearchEngine.entries
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Console Colorway selector (unified with Palette dialog)
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(stringResource(R.string.settings_theme), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                        Text(stringResource(R.string.settings_theme_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        ThorThemeSelector(
                            currentTheme = currentTheme,
                            customHue = customHue,
                            customPrimaryInt = customPrimaryInt,
                            onThemeSelected = { selected ->
                                onThemeSelected(selected)
                                presentation?.updateTheme(selected, customPrimaryInt)
                            },
                            onCustomHueChanged = { hue ->
                                onCustomHueChanged(hue)
                                val nextCustomInt = android.graphics.Color.HSVToColor(floatArrayOf(hue, 0.65f, 0.92f))
                                presentation?.updateTheme(currentTheme, nextCustomInt)
                            },
                            compact = true
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val next = langs[(langs.indexOf(currentLang) + 1) % langs.size]
                                LocaleHelper.applyLanguage(context, next)
                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_language), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(stringResource(R.string.settings_language_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(stringResource(currentLang.labelRes), color = MaterialTheme.colorScheme.tertiary)
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                val next = engines[(engines.indexOf(searchEngine) + 1) % engines.size]
                                searchEngine = next
                                prefs.searchEngine = next
                            },
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_search_engine), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(stringResource(R.string.settings_search_engine_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(searchEngine.label, color = MaterialTheme.colorScheme.secondary)
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Hinge gap compensation slider
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.settings_hinge_gap), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                        Text(
                            stringResource(R.string.settings_hinge_gap_desc, pendingHingeGapDp),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = TextStyle(fontFeatureSettings = "tnum")
                        )
                        Slider(
                            value = pendingHingeGapDp.toFloat(),
                            onValueChange = { pendingHingeGapDp = it.toInt() },
                            onValueChangeFinished = {
                                hingeGapDp = pendingHingeGapDp
                                prefs.hingeGapDp = pendingHingeGapDp
                            },
                            valueRange = 0f..48f
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    // Top screen brightness & warmth calibration
                    ColorCalibrationSection(
                        brightnessLabelRes = R.string.settings_top_brightness,
                        warmthLabelRes = R.string.settings_top_warmth,
                        brightness = topBrightness,
                        warmth = topWarmth,
                        onBrightnessChange = { v ->
                            topBrightness = v
                            prefs.topBrightness = v
                        },
                        onWarmthChange = { v ->
                            topWarmth = v
                            prefs.topWarmth = v
                        },
                        onReset = {
                            topBrightness = 0
                            topWarmth = 0
                            prefs.topBrightness = 0
                            prefs.topWarmth = 0
                        }
                    )
                    if (spanMode && dualScreenActive) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        // Bottom screen brightness & warmth calibration (synced with independent mode)
                        ColorCalibrationSection(
                            brightnessLabelRes = R.string.settings_bottom_brightness,
                            warmthLabelRes = R.string.settings_bottom_warmth,
                            brightness = bottomBrightness,
                            warmth = bottomWarmth,
                            onBrightnessChange = { v ->
                                bottomBrightness = v
                                prefs.bottomBrightness = v
                            },
                            onWarmthChange = { v ->
                                bottomWarmth = v
                                prefs.bottomWarmth = v
                            },
                            onReset = {
                                bottomBrightness = 0
                                bottomWarmth = 0
                                prefs.bottomBrightness = 0
                                prefs.bottomWarmth = 0
                            }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_javascript), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(stringResource(R.string.settings_javascript_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = jsEnabled,
                            onCheckedChange = {
                                jsEnabled = it
                                prefs.jsEnabled = it
                                presentation?.updateJsEnabled(it)
                            }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_adblock), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(
                                stringResource(R.string.settings_adblock_desc, adBlockedCount),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = TextStyle(fontFeatureSettings = "tnum")
                            )
                        }
                        Switch(
                            checked = adBlockEnabled,
                            onCheckedChange = {
                                adBlockEnabled = it
                                prefs.adBlockEnabled = it
                            }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_gamepad), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(stringResource(R.string.settings_gamepad_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = gamepadEnabled,
                            onCheckedChange = {
                                gamepadEnabled = it
                                prefs.gamepadEnabled = it
                            }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_force_dark_web), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(stringResource(R.string.settings_force_dark_web_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = forceDarkWeb,
                            onCheckedChange = {
                                forceDarkWeb = it
                                prefs.forceDarkWeb = it
                                if (spanMode && spanEngine.isRunning()) spanEngine.reload() else webViews[activeTabId]?.reload()
                                presentation?.reloadPage()
                            }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.settings_enable_copy), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                            Text(stringResource(R.string.settings_enable_copy_desc), fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = enableCopyScript,
                            onCheckedChange = {
                                enableCopyScript = it
                                prefs.enableCopyScript = it
                            }
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activePanel = BrowserPanel.USERSCRIPTS }
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Rounded.Code, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(stringResource(R.string.settings_userscripts), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                        }
                        Text(
                            "${userScripts.size}",
                            color = if (currentTheme == ThorTheme.RAINBOW) Color(ThorTheme.RAINBOW_YELLOW) else MaterialTheme.colorScheme.primary,
                            style = TextStyle(fontFeatureSettings = "tnum")
                        )
                    }
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Text(
                        text = stringResource(R.string.settings_version, BuildConfig.VERSION_NAME),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }

    ThorTutorialOverlay(
        visible = showTutorial,
        theme = currentTheme,
        customPrimaryColor = Color(currentTheme.effectivePrimary(customPrimaryInt)),
        onFinish = {
            showTutorial = false
            prefs.tutorialDone = true
        }
    )
}

@Composable
private fun TopLoadProgressBar(loadProgressProvider: () -> Float) {
    val progress = loadProgressProvider()
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 120, easing = LinearEasing),
        label = "webProgress"
    )
    if (progress in 0.01f..0.99f) {
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
        )
    }
}

@Composable
private fun ThorThemeSelector(
    currentTheme: ThorTheme,
    customHue: Float,
    customPrimaryInt: Int,
    onThemeSelected: (ThorTheme) -> Unit,
    onCustomHueChanged: (Float) -> Unit,
    compact: Boolean
) {
    val themeLabels = mapOf(
        ThorTheme.BLACK to R.string.theme_black,
        ThorTheme.WHITE to R.string.theme_white,
        ThorTheme.RAINBOW to R.string.theme_rainbow,
        ThorTheme.CLEAR_PURPLE to R.string.theme_clear_purple,
        ThorTheme.CUSTOM to R.string.theme_custom
    )
    Column(verticalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 6.dp)
        ) {
            ThorTheme.entries.forEach { t ->
                val selected = t == currentTheme
                val chipPrimary = Color(t.effectivePrimary(customPrimaryInt))
                Surface(
                    onClick = { onThemeSelected(t) },
                    color = if (selected) chipPrimary.copy(alpha = 0.22f) else MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(
                        width = if (selected) 1.5.dp else 1.dp,
                        color = if (selected) chipPrimary else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
                    ),
                    shape = RoundedCornerShape(if (compact) 8.dp else 10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(
                        modifier = Modifier.padding(
                            horizontal = if (compact) 2.dp else 4.dp,
                            vertical = if (compact) 6.dp else 8.dp
                        ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 5.dp)
                    ) {
                        ThorHandheldDiagram(
                            highlightStep = if (selected) 0 else -1,
                            theme = t,
                            accent = chipPrimary,
                            modifier = Modifier.size(
                                width = if (compact) 34.dp else 44.dp,
                                height = if (compact) 38.dp else 50.dp
                            )
                        )
                        Text(
                            text = stringResource(themeLabels[t] ?: R.string.theme_black),
                            fontSize = if (compact) 9.sp else 10.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        if (currentTheme == ThorTheme.CUSTOM) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = stringResource(R.string.settings_custom_hue),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                HueColorSlider(
                    hue = customHue,
                    onHueChange = onCustomHueChanged
                )
            }
        }
    }
}

@Composable
private fun GamepadGuideKeyChips(keyRes: Int, groupColor: Color) {
    fun iconForKey(resId: Int): Int? = when (resId) {
        R.string.gamepad_key_dpad, R.string.gamepad_key_dpad_updown -> R.drawable.ic_btn_dpad
        R.string.gamepad_key_lstick, R.string.gamepad_key_rstick -> R.drawable.ic_btn_stick
        R.string.gamepad_key_a -> R.drawable.ic_btn_a
        R.string.gamepad_key_b -> R.drawable.ic_btn_b
        R.string.gamepad_key_x -> R.drawable.ic_btn_x
        R.string.gamepad_key_y -> R.drawable.ic_btn_y
        R.string.gamepad_key_l1r1 -> R.drawable.ic_btn_bumper
        R.string.gamepad_key_l2r2 -> R.drawable.ic_btn_trigger
        R.string.gamepad_key_select, R.string.gamepad_key_start -> R.drawable.ic_btn_pill
        else -> null
    }
    when (keyRes) {
        R.string.gamepad_key_select_right -> {
            StatusChip(
                label = stringResource(R.string.gamepad_key_select),
                accentColor = groupColor,
                iconRes = R.drawable.ic_btn_pill
            )
            Text("+", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            StatusChip(
                label = stringResource(R.string.gamepad_key_dpad_updown),
                accentColor = Color(ThorTheme.RAINBOW_BLUE),
                iconRes = R.drawable.ic_btn_dpad
            )
        }
        R.string.gamepad_key_start_dpad -> {
            StatusChip(
                label = stringResource(R.string.gamepad_key_start),
                accentColor = groupColor,
                iconRes = R.drawable.ic_btn_pill
            )
            Text("+", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            StatusChip(
                label = stringResource(R.string.gamepad_key_dpad_updown),
                accentColor = Color(ThorTheme.RAINBOW_BLUE),
                iconRes = R.drawable.ic_btn_dpad
            )
        }
        else -> {
            StatusChip(
                label = stringResource(keyRes),
                accentColor = groupColor,
                iconRes = iconForKey(keyRes)
            )
        }
    }
}

@Composable
private fun ColorCalibrationSection(
    brightnessLabelRes: Int,
    warmthLabelRes: Int,
    brightness: Int,
    warmth: Int,
    onBrightnessChange: (Int) -> Unit,
    onWarmthChange: (Int) -> Unit,
    onReset: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(stringResource(brightnessLabelRes), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
                Text(
                    stringResource(R.string.settings_bottom_brightness_desc, brightness),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = TextStyle(fontFeatureSettings = "tnum")
                )
            }
            if (brightness != 0 || warmth != 0) {
                TextButton(onClick = onReset) {
                    Text(stringResource(R.string.action_reset), fontSize = 12.sp)
                }
            }
        }
        Slider(
            value = brightness.toFloat(),
            onValueChange = { onBrightnessChange(it.toInt()) },
            valueRange = -30f..30f
        )
        Text(stringResource(warmthLabelRes), fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.onSurface)
        Text(
            stringResource(R.string.settings_bottom_warmth_desc, warmth),
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = TextStyle(fontFeatureSettings = "tnum")
        )
        Slider(
            value = warmth.toFloat(),
            onValueChange = { onWarmthChange(it.toInt()) },
            valueRange = -30f..30f
        )
    }
}

private fun findSecondaryDisplay(
    dm: DisplayManager,
    currentDisplayId: Int = Display.DEFAULT_DISPLAY
): Display? =
    dm.getDisplays(DisplayManager.DISPLAY_CATEGORY_PRESENTATION)
        .firstOrNull { it.displayId != currentDisplayId }
        ?: dm.displays.firstOrNull {
            it.displayId != currentDisplayId && (it.flags and Display.FLAG_PRIVATE) == 0
        }
