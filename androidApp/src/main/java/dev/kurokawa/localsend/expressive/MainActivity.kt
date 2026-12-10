package dev.kurokawa.localsend.expressive

import android.content.Intent
import android.os.Bundle
import android.view.Choreographer
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import dev.kurokawa.localsend.expressive.platform.AppContextHolder
import dev.kurokawa.localsend.expressive.platform.PermissionGate
import dev.kurokawa.localsend.expressive.ui.AppRoot

class MainActivity : ComponentActivity() {
    private val notificationPermission =
        registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.RequestPermission()) {}

    // Shared-module platform code (hotspot / Wi-Fi Direct toggles) asks for
    // runtime permissions through this bridge.
    private val multiplePermissions =
        registerForActivityResult(
            androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions(),
        ) { grants -> PermissionGate.onResult(grants) }

    override fun onCreate(savedInstanceState: Bundle?) {
        // v0.13.2/0.13.3: the splash is a PLAIN theme-coloured window — no
        // artwork, no animation (see themes.xml: the icon slot carries an
        // empty drawable) — and it is not held back to wait for the engine:
        // the system dismisses it as soon as the first real frame is drawn.
        // `view.remove()` inside the exit listener also kills the system's
        // own exit transition, so the app appears in one cut.
        val splash = installSplashScreen()
        splash.setOnExitAnimationListener { view -> view.remove() }
        super.onCreate(savedInstanceState)
        // Edge-to-edge: the floating nav pill floats over the content;
        // nothing paints a strip behind it. No scrims (see
        // enableLsexEdgeToEdge) — the app's own surface shows through,
        // and the theme owns the glyph colour.
        enableLsexEdgeToEdge()
        // androidMain platform code (multicast lock, storage, SAF) needs a Context.
        AppContextHolder.appContext = applicationContext
        PermissionGate.launcher = { permissions -> multiplePermissions.launch(permissions) }
        // Share intents live in ShareActivity since v0.10.0.
        // Persistent receive service + notification + wakelock (the
        // official app runs the same way; v0.3.0 had none of this).
        val service = Engine.service
        handleOpenTransfers(intent)
        // The notification's Stop action lands here: shut the transfer
        // engine down together with the foreground service.
        LsexForegroundService.onStopRequested = { service.stop() }
        setContent {
            AppRoot(service)
        }
        // Everything below runs AFTER the first frame is on screen, so none
        // of it can delay the launch: the foreground service costs a
        // notification build + a startForeground() binder round trip, and
        // the POST_NOTIFICATIONS prompt used to pop up over the splash.
        Choreographer.getInstance().postFrameCallback {
            LsexForegroundService.start(applicationContext)
            requestNotificationPermission()
        }
    }

    private fun requestNotificationPermission() {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU &&
            checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS) !=
            android.content.pm.PackageManager.PERMISSION_GRANTED
        ) {
            notificationPermission.launch(android.Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleOpenTransfers(intent)
    }

    /**
     * A tap on the transfer Live Update lands here (v0.12.4): open the
     * whole app and raise the transfers sheet inside it, instead of
     * showing the sheet alone in its own activity.
     */
    private fun handleOpenTransfers(intent: Intent?) {
        if (intent?.getBooleanExtra(EXTRA_OPEN_TRANSFERS, false) == true) {
            Engine.service.requestOpenTransfers()
        }
    }

    companion object {
        const val EXTRA_OPEN_TRANSFERS = "lsex_open_transfers"
    }
}
