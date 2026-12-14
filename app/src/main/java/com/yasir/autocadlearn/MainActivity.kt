package com.yasir.autocadlearn

import android.content.pm.ActivityInfo
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler

class MainActivity : ComponentActivity() {
    private lateinit var webView: WebView

    inner class AndroidBridge {
        @JavascriptInterface
        fun setLandscape() {
            runOnUiThread { requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE }
        }
        @JavascriptInterface
        fun setPortrait() {
            runOnUiThread { requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(8, 11, 16)
        window.navigationBarColor = android.graphics.Color.BLACK
        webView = WebView(this).apply {
            setBackgroundColor(android.graphics.Color.rgb(16, 18, 22))
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = true
            settings.cacheMode = WebSettings.LOAD_CACHE_ELSE_NETWORK
            settings.javaScriptCanOpenWindowsAutomatically = false
            settings.setSupportMultipleWindows(false)
            webViewClient = WebViewClient()
            webChromeClient = WebChromeClient()
            addJavascriptInterface(AndroidBridge(), "AndroidBridge")
            loadUrl("file:///android_asset/index.html")
        }
        setContentView(webView)
    }

    override fun onBackPressed() {
        if (::webView.isInitialized) {
            webView.evaluateJavascript(
                "if(document.getElementById('workspace').classList.contains('open')){closeWorkspace();'closed'}else{'home'}"
            ) { result ->
                if (result == "\"home\"") {
                    webView.evaluateJavascript("showPage('home')", null)
                }
            }
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (::webView.isInitialized) {
            webView.removeJavascriptInterface("AndroidBridge")
            webView.destroy()
        }
        super.onDestroy()
    }
}
