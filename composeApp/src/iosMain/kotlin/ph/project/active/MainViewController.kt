package ph.project.active

import kotlin.experimental.ExperimentalNativeApi
import kotlin.native.Platform
import ph.project.active.di.initKoin
import platform.UIKit.UIViewController

@OptIn(ExperimentalNativeApi::class)
fun MainViewController(): UIViewController {
    initKoin()
    if (Platform.isDebugBinary) installDebugSeed()
    return TrxRootController()
}
