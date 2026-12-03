package ph.project.active.ui.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.uikit.LocalUIViewController

/** Read by [ph.project.active.TrxRootController] when UIKit asks for the status-bar style. */
internal var scannerWantsLightStatusBar: Boolean = false

@Composable
actual fun ScannerStatusBarEffect() {
    val controller = LocalUIViewController.current
    DisposableEffect(controller) {
        scannerWantsLightStatusBar = true
        val host = controller.parentViewController ?: controller
        host.setNeedsStatusBarAppearanceUpdate()
        onDispose {
            scannerWantsLightStatusBar = false
            host.setNeedsStatusBarAppearanceUpdate()
        }
    }
}
