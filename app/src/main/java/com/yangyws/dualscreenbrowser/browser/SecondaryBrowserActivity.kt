package com.yangyws.dualscreenbrowser.browser

import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback

class SecondaryBrowserActivity : ComponentActivity() {
    private var controller: SecondaryBrowserPresentation? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val cfg = DualScreenSession.config
        if (cfg == null) {
            finishAndRemoveTask()
            return
        }
        val pres = SecondaryBrowserPresentation(this, cfg)
        controller = pres
        pres.createContent(savedInstanceState)

        DualScreenSession.activeActivity = this
        DualScreenSession.activePresentation = pres

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                controller?.handleBackPressed()
            }
        })
    }

    override fun onStart() {
        super.onStart()
        DualScreenSession.bottomScreenActive = true
    }

    override fun onStop() {
        super.onStop()
        DualScreenSession.bottomScreenActive = false
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            controller?.applySystemBars()
        }
    }

    override fun dispatchKeyEvent(event: KeyEvent): Boolean {
        val handled = controller?.handleDispatchKeyEvent(event)
        if (handled != null) return handled
        return super.dispatchKeyEvent(event)
    }

    override fun dispatchGenericMotionEvent(event: MotionEvent): Boolean {
        val handled = controller?.handleDispatchGenericMotionEvent(event)
        if (handled != null) return handled
        return super.dispatchGenericMotionEvent(event)
    }

    override fun onDestroy() {
        controller?.destroy()
        if (DualScreenSession.activeActivity === this) {
            DualScreenSession.activeActivity = null
            DualScreenSession.activePresentation = null
            DualScreenSession.bottomScreenActive = false
        }
        controller = null
        super.onDestroy()
    }
}
