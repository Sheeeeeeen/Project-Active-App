package ph.project.active

import androidx.compose.ui.window.ComposeUIViewController
import kotlinx.cinterop.ExperimentalForeignApi
import ph.project.active.ui.TrxApp
import ph.project.active.ui.platform.scannerWantsLightStatusBar
import platform.UIKit.UIStatusBarStyle
import platform.UIKit.UIStatusBarStyleDefault
import platform.UIKit.UIStatusBarStyleLightContent
import platform.UIKit.UIViewAutoresizingFlexibleHeight
import platform.UIKit.UIViewAutoresizingFlexibleWidth
import platform.UIKit.UIViewController
import platform.UIKit.addChildViewController
import platform.UIKit.didMoveToParentViewController

/**
 * Hosts the Compose controller and owns the status-bar style.
 * Compose's own controller cannot be subclassed; this parent is what UIKit asks.
 */
@OptIn(ExperimentalForeignApi::class)
class TrxRootController : UIViewController(nibName = null, bundle = null) {
    private val composeController = ComposeUIViewController { TrxApp() }

    override fun viewDidLoad() {
        super.viewDidLoad()
        addChildViewController(composeController)
        composeController.view.setFrame(view.bounds)
        composeController.view.autoresizingMask =
            UIViewAutoresizingFlexibleWidth or UIViewAutoresizingFlexibleHeight
        view.addSubview(composeController.view)
        composeController.didMoveToParentViewController(this)
    }

    override fun viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews()
        composeController.view.setFrame(view.bounds)
    }

    override fun preferredStatusBarStyle(): UIStatusBarStyle =
        if (scannerWantsLightStatusBar) UIStatusBarStyleLightContent else UIStatusBarStyleDefault
}
