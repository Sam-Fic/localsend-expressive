package dev.kurokawa.localsend.expressive.ui
import com.composables.icons.materialsymbols.MaterialSymbols
import com.composables.icons.materialsymbols.outlined.*
import com.composables.icons.materialsymbols.outlinedfilled.*

import androidx.compose.ui.draw.alpha
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.border
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.animateTo
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.layout.Box
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.VerticalFloatingToolbar
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.PullToRefreshDefaults
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.TextButton
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.isCtrlPressed
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.toShape
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import dev.kurokawa.localsend.expressive.LocalDevice
import dev.kurokawa.localsend.expressive.app.AppSettings
import dev.kurokawa.localsend.expressive.app.FavoriteDevice
import dev.kurokawa.localsend.expressive.app.FileProgress
import dev.kurokawa.localsend.expressive.app.HistoryEntry
import dev.kurokawa.localsend.expressive.app.IncomingOffer
import dev.kurokawa.localsend.expressive.app.InputSendOutcome
import dev.kurokawa.localsend.expressive.app.InputServerState
import dev.kurokawa.localsend.expressive.app.LocalSendController
import dev.kurokawa.localsend.expressive.app.parseInputServer
import dev.kurokawa.localsend.expressive.app.OutboxFile
import dev.kurokawa.localsend.expressive.app.OutboxJob
import dev.kurokawa.localsend.expressive.app.TransferStatus
import dev.kurokawa.localsend.expressive.discovery.DiscoveredDevice
import dev.kurokawa.localsend.expressive.platform.AppIcon
import dev.kurokawa.localsend.expressive.platform.LsexNavigationEventHost
import dev.kurokawa.localsend.expressive.platform.ConnectivityController
import dev.kurokawa.localsend.expressive.platform.InstalledApp
import dev.kurokawa.localsend.expressive.platform.PickedFile
import dev.kurokawa.localsend.expressive.platform.QrScannerView
import dev.kurokawa.localsend.expressive.platform.installPackage
import dev.kurokawa.localsend.expressive.platform.stageAppBundle
import dev.kurokawa.localsend.expressive.platform.installerSupported
import dev.kurokawa.localsend.expressive.platform.SyncSystemBars
import dev.kurokawa.localsend.expressive.platform.SyncSystemBarsAppearance
import dev.kurokawa.localsend.expressive.platform.fullScreenDialogProperties
import dev.kurokawa.localsend.expressive.platform.isInstallablePackage
import dev.kurokawa.localsend.expressive.platform.joinWifiNetwork
import dev.kurokawa.localsend.expressive.platform.supportsWifiNetworkList
import dev.kurokawa.localsend.expressive.platform.WifiNetwork
import dev.kurokawa.localsend.expressive.platform.loadInstalledApps
import dev.kurokawa.localsend.expressive.platform.deleteReceivedFile
import dev.kurokawa.localsend.expressive.platform.openReceivedFile
import dev.kurokawa.localsend.expressive.platform.openUrl
import dev.kurokawa.localsend.expressive.platform.shareText
import dev.kurokawa.localsend.expressive.platform.clipboardFilePaths
import dev.kurokawa.localsend.expressive.platform.clipboardTextOrNull
import dev.kurokawa.localsend.expressive.platform.fileDropTarget
import dev.kurokawa.localsend.expressive.platform.pathIsDirectory
import dev.kurokawa.localsend.expressive.platform.pickedFileFromPath
import dev.kurokawa.localsend.expressive.platform.parseWifiQr
import dev.kurokawa.localsend.expressive.platform.clearQuickShareRequest
import dev.kurokawa.localsend.expressive.platform.clearSharedFiles
import dev.kurokawa.localsend.expressive.platform.platformDeviceType
import dev.kurokawa.localsend.expressive.platform.quickShareRequests
import dev.kurokawa.localsend.expressive.platform.rememberClipboardText
import dev.kurokawa.localsend.expressive.platform.rememberDestinationPickerLauncher
import dev.kurokawa.localsend.expressive.platform.rustCoreActive
import dev.kurokawa.localsend.expressive.platform.usesSafDestination
import dev.kurokawa.localsend.expressive.platform.wifiQrPayload
import dev.kurokawa.localsend.expressive.platform.rememberFilePickerLauncher
import dev.kurokawa.localsend.expressive.platform.rememberFolderPickerLauncher
import dev.kurokawa.localsend.expressive.platform.rememberMediaPickerLauncher
import dev.kurokawa.localsend.expressive.platform.sharedFilesFlow
import dev.kurokawa.localsend.expressive.platform.supportsQuickShareTile
import dev.kurokawa.localsend.expressive.platform.systemLanguageCode
import dev.kurokawa.localsend.expressive.protocol.DeviceType
import dev.kurokawa.localsend.expressive.protocol.InputRemoteSettings
import dev.kurokawa.localsend.expressive.protocol.ProtocolConstants
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.graphics.shapes.Morph
import dev.kurokawa.localsend.expressive.platform.hotspotConfigEditable
import dev.kurokawa.localsend.expressive.theme.DarkScheme
import dev.kurokawa.localsend.expressive.theme.LsexCornerCard
import dev.kurokawa.localsend.expressive.theme.LsexCornerSeam
import dev.kurokawa.localsend.expressive.theme.lsexInnerCorner
import dev.kurokawa.localsend.expressive.theme.LightScheme
import dev.kurokawa.localsend.expressive.theme.MinusColorSchemeIds
import dev.kurokawa.localsend.expressive.theme.MonoDarkScheme
import dev.kurokawa.localsend.expressive.theme.MonoLightScheme
import dev.kurokawa.localsend.expressive.theme.minusColorScheme
import dev.kurokawa.localsend.expressive.theme.LocalSendExpressiveTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.gestures.AnchoredDraggableState
import androidx.compose.foundation.gestures.DraggableAnchors
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.anchoredDraggable
import androidx.compose.foundation.gestures.snapTo
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import dev.kurokawa.localsend.expressive.platform.BrowserItem
import dev.kurokawa.localsend.expressive.platform.BrowserThumbnail
import dev.kurokawa.localsend.expressive.platform.MediaKind
import dev.kurokawa.localsend.expressive.platform.expandBrowserFolder
import dev.kurokawa.localsend.expressive.platform.listBrowserFolder
import dev.kurokawa.localsend.expressive.platform.updateBrowserPrefs
import dev.kurokawa.localsend.expressive.platform.loadMediaItems
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.backhandler.PredictiveBackHandler
import androidx.compose.ui.draw.scale
import dev.kurokawa.localsend.expressive.platform.platformHasSystemSplash
import dev.kurokawa.localsend.expressive.platform.prefersSwipeActions
import dev.kurokawa.localsend.expressive.platform.rememberStorageAccess
import dev.kurokawa.localsend.expressive.platform.storageRoots
import kotlin.math.PI
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.window.Dialog
import top.yukonga.miuix.kmp.nav.core.NavBackStack
import top.yukonga.miuix.kmp.nav.core.NavDisplay
import top.yukonga.miuix.kmp.nav.core.NavDisplayEffects
import top.yukonga.miuix.kmp.nav.core.rememberNavBackStack
import top.yukonga.miuix.kmp.nav.gesture.PredictiveBackHandler as NavPredictiveBackHandler
import top.yukonga.miuix.kmp.nav.transition.NavSwipeDirection
import androidx.compose.ui.window.DialogProperties
import dev.kurokawa.localsend.expressive.platform.ConnectivityPrefs
import dev.kurokawa.localsend.expressive.platform.updateConnectivityPrefs
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.material3.Tab
import androidx.compose.runtime.produceState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import dev.kurokawa.localsend.expressive.platform.platformDeviceModel
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.round

internal enum class MainTab { Home, Share, Input, Settings }

// ── UI strings (language setting: system / English / Español) ──────────────

// ── Root ───────────────────────────────────────────────────────────────────

@Composable
fun AppRoot(controller: LocalSendController) {
    // v0.8.0 REGRESSION FIX: the v0.6.0 rewrite of this root dropped the
    // start() call entirely — nothing ever started the receive server,
    // multicast discovery or the multicast lock, so the app discovered
    // nobody and nobody discovered it, on Android and desktop alike.
    // start() is idempotent; the engine lives for the app's lifetime.
    //
    // v0.13.2 STARTUP PASS: start() runs OFF the main thread. It touches
    // disk (settings / outbox), opens the TLS identity (an RSA keypair on
    // first launch) and binds the receive socket — doing that inside a
    // composition effect blocked the FIRST FRAME on Android, which kept
    // the splash on screen for as long as the engine took to come up.
    LaunchedEffect(controller) {
        withContext(Dispatchers.Default) { controller.start() }
    }
    val settings by controller.settings.collectAsState()
    // The back-event source has to sit ABOVE every NavDisplay: MiUIX looks
    // its dispatcher up in the composition, and without one the back handler
    // is never registered (system back then closes the app from any subpage).
    LsexNavigationEventHost {
        LocalSendExpressiveTheme(settings) {
            CompositionLocalProvider(LocalStrings provides stringsFor(settings.language)) {
                // The startup tab is read ONCE from the persisted setting.
                // `initialTab` seeds a rememberSaveable in AppScaffold, so a
                // rotation / process restore keeps wherever the user was —
                // this only decides a genuinely fresh launch.
                val startupTab = when (settings.startupPage) {
                    "send" -> MainTab.Share
                    "input" -> MainTab.Input
                    else -> MainTab.Home
                }
                // NO in-app splash (v0.13.2, user request): the animated
                // overlay — previously desktop-only — is gone everywhere,
                // together with the Android system splash animation. The
                // app shows its first real frame immediately.
                AppScaffold(controller, settings, initialTab = startupTab)
            }
        }
    }
}
/** The wordmark from Ernest's mockups: "LocalSend" + italic "Ex", in primary. */
@Composable
internal fun LsexWordmark(modifier: Modifier = Modifier) {
    val scheme = MaterialTheme.colorScheme
    Text(
        buildAnnotatedString {
            withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = scheme.primary)) {
                append("LocalSend")
            }
            withStyle(
                SpanStyle(
                    // The wide display cut (the one every page title uses),
                    // slanted for the "Ex" — the condensed wordmark cut is
                    // gone (Ernest, 2026-12-02: the title must match the
                    // flat/wide type used in the content below).
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.SemiBold,
                    color = scheme.primary,
                ),
            ) { append("Ex") }
        },
        // headlineSmall, the same style [LsexPageTitle] uses: the wordmark is
        // the title of the two main pages, and it used to sit one step larger
        // than every other page's title, so the header changed height as you
        // moved between tabs.
        style = MaterialTheme.typography.headlineSmall,
        modifier = modifier,
    )
}

/** MD3's emphasized easing, cubic-bezier(0.2, 0, 0, 1). */
private val LsexEmphasizedEasing = CubicBezierEasing(0.2f, 0f, 0f, 1f)

/**
 * The colour of the surface a tab's content is drawn on.
 *
 * Phones draw content edge-to-edge on the app background; the wide
 * layout puts it on a 28dp sheet (`surfaceContainerLowest`). A page that
 * has to paint ITSELF — every page of the Settings navigation stack,
 * because MiUIX slides the incoming page over the outgoing one and needs
 * something opaque to slide — reads this instead of hardcoding
 * `colorScheme.background`, which would turn the Settings tab into a
 * differently coloured sheet on tablets.
 */
internal val LocalPageBackground = staticCompositionLocalOf<Color> { Color.Unspecified }

/** [LocalPageBackground] with a sane fallback for hosts that do not provide it. */
@Composable
private fun pageBackground(): Color {
    val declared = LocalPageBackground.current
    return if (declared.isSpecified) declared else MaterialTheme.colorScheme.background
}

@Composable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
internal fun AppScaffold(
    controller: LocalSendController,
    settings: AppSettings,
    initialTab: MainTab = MainTab.Home,
) {
    val strings = LocalStrings.current
    var tab by rememberSaveable { mutableStateOf(initialTab) }
    val local by controller.localDevice.collectAsState()
    val localIp by controller.localIpAddress.collectAsState()
    val offer by controller.incomingOffer.collectAsState()
    // One connectivity controller for the whole shell, so every surface
    // observes the same hotspot / Wi-Fi Direct state.
    val connectivity = remember { ConnectivityController() }
    // The user's hotspot / Wi-Fi Direct preferences (Settings) reach the
    // platform radios through this holder.
    LaunchedEffect(settings.showHiddenFiles) {
        updateBrowserPrefs(settings.showHiddenFiles)
    }
    LaunchedEffect(
        settings.hotspotSsid, settings.hotspotPassword, settings.hotspotBand,
        settings.p2pName, settings.p2pPassword, settings.p2pBand,
    ) {
        updateConnectivityPrefs(
            ConnectivityPrefs(
                hotspotSsid = settings.hotspotSsid,
                hotspotPassword = settings.hotspotPassword,
                hotspotBand = settings.hotspotBand,
                p2pName = settings.p2pName,
                p2pPassword = settings.p2pPassword,
                p2pBand = settings.p2pBand,
            ),
        )
    }

    // Staging + device selection are hoisted: the picker, the Share page
    // and share-via-link all work on the same selection.
    var staged by remember { mutableStateOf<List<StagedItem>>(emptyList()) }
    var selectedFingerprints by rememberSaveable { mutableStateOf<Set<String>>(emptySet()) }
    var showIpDialog by remember { mutableStateOf(false) }
    // Pages that cover the tabbed root are ROUTES, not booleans: MiUIX's
    // NavDisplay drives their transition and the system back button pops
    // them (see AppRoute). Pushing the same route twice is rejected by the
    // runtime (duplicate contentKey), so the add is guarded.
    val rootStack = rememberNavBackStack<AppRoute>(AppRoute.Root)
    fun openRoute(route: AppRoute) {
        if (rootStack.lastOrNull() != route) rootStack.add(route)
    }
    // Settings' own stack is hoisted here (not owned by SettingsScreen) so the
    // root can tell a Settings DETAIL page from the Settings tab itself and
    // hide the shared bottom bar while a detail page is open. Keeping it here
    // also survives tab switches, the multiple-back-stack convention: leaving
    // the Settings tab and coming back restores the page you were on.
    val settingsStack = rememberNavBackStack<SettingsRoute>(SettingsRoute.Root)
    /** Which tab the content picker opens on; null while it is closed. */
    var pickerTab by remember { mutableStateOf<ContentTab?>(null) }
    var showTransfers by remember { mutableStateOf(false) }
    /** Per-device transfer sheet target (identityKey to alias); null = unified. */
    var sheetDevice by remember { mutableStateOf<Pair<String, String>?>(null) }
    // Notification / Live Update tap (v0.12.4): open the WHOLE app
    // with the unified sheet on top, not a blank sheet activity.
    val openTransfersSignal by controller.openTransfersSignal.collectAsState()
    LaunchedEffect(openTransfersSignal) {
        if (openTransfersSignal > 0) {
            sheetDevice = null
            showTransfers = true
        }
    }

    // The global transfer pill lives in GlobalTransferPillHost below:
    // it collects the progress flows ITSELF (v0.9.0 perf pass). When the
    // scaffold collected them, every progress tick — several per second
    // during a transfer — recomposed the whole screen tree, which was
    // the "scrolling doesn't feel smooth" jank Ernest reported.

    // Share sheet: files handed to us by other apps join the staging area.
    val sharedFiles by sharedFilesFlow().collectAsState()
    LaunchedEffect(sharedFiles) {
        if (sharedFiles.isNotEmpty()) {
            staged = staged + sharedFiles.map { StagedItem.FileItem(it) }
            clearSharedFiles()
            tab = MainTab.Share
        }
    }
    // Quick Settings tile: land on Share (the picker lives there now).
    val quickShareCount by quickShareRequests().collectAsState()
    LaunchedEffect(quickShareCount) {
        if (quickShareCount > 0) {
            tab = MainTab.Share
            clearQuickShareRequest()
        }
    }

    // The pages switch discretely (Ernest, 2026-11-21: the pager "felt
    // weird" switching tabs). The official bottom-navigation pattern is
    // a plain selected-destination swap — tap a destination, that pane
    // shows — not a swipeable pager. The old HorizontalPager dragged in
    // three problems to get right what the bar never needed: a back-gesture
    // arbitration (`userScrollEnabled` yielding to MiUIX's edge swipe), a
    // multi-page scroll that had to be walked one page at a time, and a
    // `pendingTab` ownership marker so the pager's own settle steps could
    // not rewrite `tab` mid-flight. Dropping the pager drops all three.
    // `tab` is the single source of truth; the floating bar and the content
    // both read it.
    //
    // State retention follows Android's multiple-back-stack model: switching
    // tabs composes the destination out, but its saveable state (scroll
    // position, expanded sections, …) is kept by the holder and restored on
    // return. List states are hoisted explicitly as well so re-tapping the
    // current tab can scroll it back to the top.
    val saveableStateHolder = rememberSaveableStateHolder()
    val homeListState = rememberLazyListState()
    val shareListState = rememberLazyListState()
    val settingsListState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    /**
     * Standard bottom-navigation select behaviour: a different destination
     * swaps the content; the already-selected one scrolls its list to the top.
     */
    fun selectTab(next: MainTab) {
        if (next != tab) {
            tab = next
            return
        }
        scope.launch {
            when (next) {
                MainTab.Home -> homeListState.animateScrollToItem(0)
                MainTab.Share -> shareListState.animateScrollToItem(0)
                MainTab.Input -> Unit
                MainTab.Settings -> settingsListState.animateScrollToItem(0)
            }
        }
    }

    // One menu scrim for the whole app: menus are popup windows with no
    // scrim of their own, so the root paints the dim and the popup window
    // still draws above it (see LsexMenuScrimState in Expressive.kt).
    val menuScrim = remember { LsexMenuScrimState() }

    // A root Surface, not just a background paint: the Surface is what
    // provides LocalContentColor (onBackground) to bare Texts. Without
    // it, headings outside cards fell back to the composition default —
    // BLACK — and vanished on the dark background (Ernest's monochrome
    // screenshots: "Your device" / "Setup your connection" invisible).
    Surface(
        color = MaterialTheme.colorScheme.background,
        modifier = Modifier.fillMaxSize(),
    ) {
    // The page background of the OUTER stack. A wide window paints its tab
    // sheet `surfaceContainerLowest` INSIDE the root page; the pages that
    // cover it (link sharing, the picker) are full-screen and sit on the
    // plain background, so this is the value the covering routes inherit.
    CompositionLocalProvider(
        LocalPageBackground provides MaterialTheme.colorScheme.background,
        LocalLsexMenuScrim provides menuScrim,
    ) {
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val wide = maxWidth >= 840.dp
        // One stack for the tabbed root and every page that covers it, so
        // they all share ONE transition, one back handler and one edge
        // swipe. The Settings stack is a separate NavDisplay nested inside
        // the root page: MiUIX scopes back handlers per entry, so the two
        // stacks arbitrate correctly (the inner one wins while it is open,
        // the outer one takes over once it is back at its root).
        val rootBackground = pageBackground()
        val rootCornerRadius = rememberNavSystemCornerRadius()
        val rootEffects = remember(rootCornerRadius, rootBackground) {
            NavDisplayEffects(
                cornerClipRadius = rootCornerRadius,
                backdropColor = rootBackground,
            )
        }
        NavDisplay(
            backStack = rootStack,
            modifier = Modifier.fillMaxSize(),
            effects = rootEffects,
        ) {
        entry<AppRoute.Root>(swipeDismiss = NavSwipeDirection.None) {
        // Android bottom-navigation convention: back from a non-start tab
        // returns to the start destination (Home); only back on Home leaves
        // the app. Registered on the shared navigation-event dispatcher
        // BEFORE the tab content, so a detail page inside Settings (composed
        // later, hence higher priority) still handles back itself first.
        NavPredictiveBackHandler(
            enabled = tab != MainTab.Home,
            onProgress = { events -> events.collect { } },
            onCommit = { tab = MainTab.Home },
            onCancel = {},
        )
        val content: @Composable () -> Unit = {
            // Discrete destination swap (the official bottom-navigation
            // pattern): the selected pane is composed, the others are not.
            // Material 3's fade-through motion: the outgoing pane fades out
            // while the incoming one fades and scales in. Each pane's
            // saveable state is kept across the switch by the holder above.
            AnimatedContent(
                targetState = tab,
                transitionSpec = {
                    (
                        fadeIn(tween(210, delayMillis = 90)) +
                            scaleIn(
                                animationSpec = tween(210, delayMillis = 90),
                                initialScale = 0.92f,
                            )
                    ) togetherWith fadeOut(tween(90))
                },
                label = "mainTabContent",
            ) { current ->
              saveableStateHolder.SaveableStateProvider(current.name) {
                when (current) {
                MainTab.Home -> HomeScreen(
                    controller = controller,
                    settings = settings,
                    local = local,
                    connectivity = connectivity,
                    listState = homeListState,
                    onReceiveViaLink = { openRoute(AppRoute.LinkShare) },
                    onGoToShare = { tab = MainTab.Share },
                )
                MainTab.Share -> ShareScreen(
                    controller = controller,
                    settings = settings,
                    listState = shareListState,
                    staged = staged,
                    onStagedChange = { staged = it },
                    selectedFingerprints = selectedFingerprints,
                    onSelectedChange = { selectedFingerprints = it },
                    onAddByIp = { showIpDialog = true },
                    onShowTransfers = {
                        sheetDevice = null
                        showTransfers = true
                    },
                    onShowDeviceTransfers = { device ->
                        sheetDevice = device.identityKey to device.info.alias
                        showTransfers = true
                    },
                    onShareViaLink = {
                        controller.setWebShareFiles(stagedFiles(staged))
                        if (!settings.downloadApi) {
                            controller.updateSettings(settings.copy(downloadApi = true))
                        }
                        openRoute(AppRoute.LinkShare)
                    },
                    onOpenPicker = { initial ->
                        pickerTab = initial
                        openRoute(AppRoute.Picker)
                    },
                )
                MainTab.Input -> InputPage(
                    controller = controller,
                    reserveBottomBar = !wide,
                )
                MainTab.Settings -> SettingsScreen(
                    controller = controller,
                    settings = settings,
                    listState = settingsListState,
                    backStack = settingsStack,
                )
                }
              }
            }
        }
        if (wide) {
            // Desktop (GooglebookOS direction): the improvised
            // navbar floats on the plain background (Ernest,
            // 2026-11-15: the rectangle behind the bar is
            // transparent now), the content as one large rounded
            // sheet, the transfer pill inside the sheet's
            // bottom-end corner.
            // The whole wide layout clears the top inset as one block: the
            // rail and the sheet are siblings here, and neither of them used
            // to be inset at all, so on a tablet the sheet slid under the
            // clock and the rail under the status bar.
            Row(
                Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(
                        WindowInsets.safeDrawing.only(WindowInsetsSides.Top),
                    ),
            ) {
                Column(
                    Modifier
                        .width(96.dp)
                        .fillMaxHeight()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(vertical = 20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    AppLogo(Modifier.size(44.dp))
                    // The improvised navbar stood upright (Ernest,
                    // 2026-11-15, UDYAT's design): the official
                    // VerticalFloatingToolbar, icons only, the
                    // selected icon in a circle — centred on the rail.
                    Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                        LsexSideNavBar(
                            tab = tab,
                            onSelect = { selectTab(it) },
                        )
                    }
                }
                Box(Modifier.weight(1f).fillMaxHeight().padding(16.dp)) {
                    Surface(
                        shape = RoundedCornerShape(LsexCornerCard),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        CompositionLocalProvider(
                            LocalPageBackground provides
                                MaterialTheme.colorScheme.surfaceContainerLowest,
                        ) {
                            content()
                        }
                    }
                    GlobalTransferPillHost(
                        controller = controller,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(20.dp)
                            .widthIn(max = 440.dp),
                        onClick = {
                            sheetDevice = null
                            showTransfers = true
                        },
                        onResumeDevice = { identity, alias ->
                            sheetDevice = identity to alias
                            showTransfers = true
                        },
                    )
                }
            }
        } else {
            // Phones: content edge-to-edge, all the way to y = 0.
            //
            // The top inset is NOT applied here any more — each page's
            // pinned band takes it (LsexPinnedTopBar). Reserving it at the
            // root meant the strip above the title was painted by the page
            // underneath, so as soon as the band tinted itself for the
            // scrolled state the status bar area kept the plain page colour
            // and a hard seam ran across it, under the clock. The band
            // painting its own strip is what makes the bar read as one
            // surface with the system bar. Every screen in this pager
            // starts with a pinned band, so nothing is left uncovered.
            // One persistent bar for the three top-level destinations. It is
            // hidden (with the standard hide animation) only while a DETAIL
            // page of the Settings stack is open, where the bar would be
            // covered anyway. This mirrors Material's Scaffold pattern:
            // bottom navigation is top-level chrome, not something each page
            // composes for itself.
            val showBottomBar = tab != MainTab.Settings || settingsStack.size <= 1
            Box(Modifier.fillMaxSize()) {
                CompositionLocalProvider(
                    LocalPageBackground provides MaterialTheme.colorScheme.background,
                ) {
                    content()
                }
                AnimatedVisibility(
                    visible = showBottomBar,
                    enter = fadeIn(tween(180)) +
                        slideInVertically(tween(220)) { it / 2 },
                    exit = fadeOut(tween(120)) +
                        slideOutVertically(tween(160)) { it / 2 },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth(),
                ) {
                    Column(
                        Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        // The transfer pill sits above the bar, inset from
                        // the screen edges like the page content.
                        GlobalTransferPillHost(
                            controller = controller,
                            modifier = Modifier
                                .padding(horizontal = 16.dp),
                            onClick = {
                                sheetDevice = null
                                showTransfers = true
                            },
                            onResumeDevice = { identity, alias ->
                                sheetDevice = identity to alias
                                showTransfers = true
                            },
                        )
                        // The stock MD3 Expressive navbar: full width,
                        // docked to the bottom edge, its own container
                        // colour, indicator, item colours and insets.
                        LsexNavBar(
                            tab = tab,
                            homeLabel = strings.home,
                            sendLabel = strings.send,
                            inputLabel = strings.inputTab,
                            settingsLabel = strings.settings,
                            onSelect = { selectTab(it) },
                        )
                    }
                }
            }
        }
        }

        // ── Pages that cover the root ────────────────────────────────
        //
        // Both are full pages of the same stack now, so they slide in with
        // the navigation runtime's transition and the system back button
        // pops them. They used to be dialogs with hand-written slide
        // animations, which is why their motion never matched Settings and
        // why their back handling was whatever each dialog wired up.
        entry<AppRoute.LinkShare> {
            LinkPage(
                controller = controller,
                settings = settings,
                local = local,
                localIp = localIp,
                onBack = { rootStack.removeLastOrNull() },
            )
        }
        entry<AppRoute.Picker> {
            PickerScreen(
                initialTab = pickerTab ?: ContentTab.Files,
                controller = controller,
                settings = settings,
                stagedIds = staged.stagedIds(),
                onToggleFile = { staged = staged.togglingFile(it) },
                onToggleFolder = { staged = staged.togglingFolder(it) },
                onStageFile = { staged = staged.togglingFile(it) },
                stagedCount = staged.size,
                onDismiss = {
                    pickerTab = null
                    rootStack.removeLastOrNull()
                },
            )
        }
    }
    }
        // Above every page, the bottom bar and the transfer pill; the
        // menu's popup window still draws on top of it.
        LsexMenuScrimLayer(menuScrim)
    }

    }
    offer?.let { IncomingOfferDialog(controller, it) }
    val webDownloadRequests by controller.webDownloadRequests.collectAsState()
    webDownloadRequests.firstOrNull()?.let { request ->
        AlertDialog(
            onDismissRequest = { controller.answerWebDownload(request.id, false) },
            icon = {
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                    Icon(
                        MaterialSymbols.Outlined.Language,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            },
            title = { Text(strings.browserDownloadRequest) },
            text = {
                Text(
                    strings.wantsToDownloadFiles.fill(request.deviceInfo, request.ip),
                )
            },
            confirmButton = {
                LsexButton(onClick = { controller.answerWebDownload(request.id, true) }) {
                    Text(strings.accept)
                }
            },
            dismissButton = {
                TextButton(onClick = { controller.answerWebDownload(request.id, false) }) {
                    Text(strings.decline)
                }
            },
        )
    }
    val incomingText by controller.incomingText.collectAsState()
    incomingText?.let { message ->
        val textClipboard = LocalClipboardManager.current
        AlertDialog(
            onDismissRequest = { controller.dismissIncomingText() },
            icon = {
                Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                    Icon(
                        MaterialSymbols.Outlined.Chat,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            },
            title = { Text(strings.messageFrom.fill(message.peerAlias)) },
            text = {
                SelectionContainer {
                    Text(message.text)
                }
            },
            confirmButton = {
                LsexButton(
                    onClick = {
                        textClipboard.setText(AnnotatedString(message.text))
                        controller.dismissIncomingText()
                    },
                ) {
                    Icon(MaterialSymbols.Outlined.Content_copy, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(strings.copy)
                }
            },
            dismissButton = {
                TextButton(onClick = { controller.dismissIncomingText() }) {
                    Text(strings.close)
                }
            },
        )
    }
    if (showIpDialog) {
        IpAddressDialog(
            onDismiss = { showIpDialog = false },
            onProbe = { address ->
                showIpDialog = false
                controller.probeDevice(address)
                tab = MainTab.Share
            },
        )
    }
    if (showTransfers) {
        TransferSheet(
            controller = controller,
            settings = settings,
            onDismiss = {
                showTransfers = false
                sheetDevice = null
            },
            onGoToShare = {
                showTransfers = false
                sheetDevice = null
                tab = MainTab.Share
            },
            deviceIdentity = sheetDevice?.first,
            deviceLabel = sheetDevice?.second,
        )
    }
}

/** The PickedFiles inside the staging list (folders expanded at send time). */
private fun stagedFiles(staged: List<StagedItem>): List<PickedFile> =
    staged.mapNotNull { (it as? StagedItem.FileItem)?.file }

/**
 * The identity of every staged item, so the picker can show what is already
 * in the tray. Files are keyed by their platform handle, folders by browser
 * id, text carries no identity.
 */
private fun List<StagedItem>.stagedIds(): Set<String> = mapNotNull { item ->
    when (item) {
        is StagedItem.FileItem -> "file:${item.file.handle}"
        is StagedItem.FolderItem -> item.folder.id
        is StagedItem.TextItem -> null
    }
}.toSet()

/**
 * Add / remove one file. Pure so the Share page and the picker page — which
 * live in different compositions now — apply the SAME rule to the same list.
 */
private fun List<StagedItem>.togglingFile(file: PickedFile): List<StagedItem> {
    val id = "file:${file.handle}"
    return if (id in stagedIds()) {
        filterNot { it is StagedItem.FileItem && "file:${it.file.handle}" == id }
    } else {
        this + StagedItem.FileItem(file)
    }
}

/** Add / remove one folder. See [togglingFile]. */
private fun List<StagedItem>.togglingFolder(folder: BrowserItem): List<StagedItem> =
    if (folder.id in stagedIds()) {
        filterNot { it is StagedItem.FolderItem && it.folder.id == folder.id }
    } else {
        this + StagedItem.FolderItem(folder)
    }

/**
 * The navbar, portrait: the OFFICIAL MD3 Expressive
 * [ShortNavigationBar] from the Material 3 samples
 * (NavigationBarSamples.kt), left on the component's own defaults —
 * no shape clip, no container/indicator colours, no per-item colours,
 * no inset overrides.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LsexNavBar(
    tab: MainTab,
    homeLabel: String,
    sendLabel: String,
    inputLabel: String,
    settingsLabel: String,
    onSelect: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    ShortNavigationBar(modifier = modifier) {
        ShortNavigationBarItem(
            selected = tab == MainTab.Home,
            onClick = { onSelect(MainTab.Home) },
            icon = {
                Icon(
                    if (tab == MainTab.Home) {
                        MaterialSymbols.OutlinedFilled.Home
                    } else {
                        MaterialSymbols.Outlined.Home
                    },
                    contentDescription = null,
                )
            },
            label = { Text(homeLabel) },
        )
        ShortNavigationBarItem(
            selected = tab == MainTab.Share,
            onClick = { onSelect(MainTab.Share) },
            icon = {
                Icon(
                    if (tab == MainTab.Share) {
                        MaterialSymbols.OutlinedFilled.Compare_arrows
                    } else {
                        MaterialSymbols.Outlined.Compare_arrows
                    },
                    contentDescription = null,
                )
            },
            label = { Text(sendLabel) },
        )
        ShortNavigationBarItem(
            selected = tab == MainTab.Input,
            onClick = { onSelect(MainTab.Input) },
            icon = {
                Icon(
                    if (tab == MainTab.Input) {
                        MaterialSymbols.OutlinedFilled.Keyboard
                    } else {
                        MaterialSymbols.Outlined.Keyboard
                    },
                    contentDescription = null,
                )
            },
            label = { Text(inputLabel) },
        )
        ShortNavigationBarItem(
            selected = tab == MainTab.Settings,
            onClick = { onSelect(MainTab.Settings) },
            icon = {
                Icon(
                    if (tab == MainTab.Settings) {
                        MaterialSymbols.OutlinedFilled.Settings
                    } else {
                        MaterialSymbols.Outlined.Settings
                    },
                    contentDescription = null,
                )
            },
            label = { Text(settingsLabel) },
        )
    }
}

/**
 * The improvised navbar, landscape / wide windows (Ernest,
 * 2026-11-15 — UDYAT's design): the same floating toolbar stood
 * upright (VerticalFloatingToolbar), but ICONS ONLY — no labels, so
 * the rail stays slim — and the selected icon sits in a CIRCLE of
 * tertiaryContainer instead of a pill segment.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LsexSideNavBar(
    tab: MainTab,
    onSelect: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    VerticalFloatingToolbar(
        expanded = true,
        colors = FloatingToolbarDefaults.standardFloatingToolbarColors(),
        modifier = modifier,
    ) {
        val items = listOf(
            Triple(
                MainTab.Home,
                MaterialSymbols.Outlined.Home,
                MaterialSymbols.OutlinedFilled.Home,
            ),
            Triple(
                MainTab.Share,
                MaterialSymbols.Outlined.Compare_arrows,
                MaterialSymbols.OutlinedFilled.Compare_arrows,
            ),
            Triple(
                MainTab.Input,
                MaterialSymbols.Outlined.Keyboard,
                MaterialSymbols.OutlinedFilled.Keyboard,
            ),
            Triple(
                MainTab.Settings,
                MaterialSymbols.Outlined.Settings,
                MaterialSymbols.OutlinedFilled.Settings,
            ),
        )
        for ((target, icon, selectedIcon) in items) {
            val selected = tab == target
            val selection by animateFloatAsState(
                targetValue = if (selected) 1f else 0f,
                animationSpec = tween(250),
                label = "sideNavCircle",
            )
            val circle = lerp(
                Color.Transparent,
                MaterialTheme.colorScheme.tertiaryContainer,
                selection,
            )
            Box(
                Modifier.size(48.dp)
                    .background(circle, CircleShape)
                    .clip(CircleShape)
                    .clickable { onSelect(target) },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    if (selected) selectedIcon else icon,
                    contentDescription = null,
                    tint = if (selected) {
                        MaterialTheme.colorScheme.onTertiaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
}

internal sealed interface StagedItem {
    data class FileItem(val file: PickedFile) : StagedItem
    data class FolderItem(val folder: BrowserItem) : StagedItem
    data class TextItem(val text: String) : StagedItem
}

internal enum class ContentTab { Apps, Photos, Videos, Audio, Files, Text, Web }

/**
 * The expressive connected button group (the segmented button's official
 * successor): equal widths, 2dp gaps, pill outer ends, inner corners that
 * tighten on press, the checked item filled with primary — the Quick
 * Save-style control Ernest asked for, matching his mockups.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ConnectedChoiceGroup(
    options: List<Pair<ImageVector, String>>,
    selectedIndex: Int,
    modifier: Modifier = Modifier,
    // With many options (the 5 browse sections), unchecked buttons
    // show only their icon — icon+label in every segment overflows a
    // phone's width and the labels clip (v0.10.0 render catch).
    compactLabels: Boolean = false,
    // The segment fill is context-dependent: on the page (background
    // behind) surfaceContainerHigh reads fine, but inside a dialog the
    // container IS surfaceContainerHigh, so unchecked segments melt
    // into it and look flat. Callers sitting on other surfaces pass a
    // color one step away from that surface instead.
    uncheckedContainerColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    onSelect: (Int) -> Unit,
) {
    // Material 3 1.13 turned ButtonGroup into a declarative scope
    // (`toggleableItem`/`customItem`) that no longer accepts arbitrary
    // children — and with them the per-segment colors this row needs to
    // stay readable. The group is therefore assembled by hand, exactly
    // like QuickSaveConnectedGroup in Expressive.kt: same connected
    // shapes, same ConnectedSpaceBetween seam, same weights.
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(
        ButtonGroupDefaults.ConnectedSpaceBetween,
    )) {
        options.forEachIndexed { index, (icon, label) ->
            ToggleButton(
                checked = selectedIndex == index,
                onCheckedChange = { onSelect(index) },
                shapes = when (index) {
                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                    options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                },
                colors = ToggleButtonDefaults.colors(
                    checkedContainerColor = MaterialTheme.colorScheme.tertiary,
                    checkedContentColor = MaterialTheme.colorScheme.onTertiary,
                    containerColor = uncheckedContainerColor,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                ),
                modifier = Modifier.weight(
                    if (compactLabels && index != selectedIndex) 1f
                    else if (compactLabels) 2.2f
                    else 1f,
                ),
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
                if (!compactLabels || index == selectedIndex) {
                    Spacer(Modifier.width(6.dp))
                    LsexMarqueeText(label)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun HomeScreen(
    controller: LocalSendController,
    settings: AppSettings,
    local: LocalDevice,
    connectivity: ConnectivityController,
    onReceiveViaLink: () -> Unit,
    onGoToShare: () -> Unit,
    listState: LazyListState = rememberLazyListState(),
) {
    val strings = LocalStrings.current
    val connState by connectivity.state.collectAsState()
    val localIp by controller.localIpAddress.collectAsState()
    val history by controller.history.collectAsState()
    val devices by controller.devices.collectAsState()
    val outbox by controller.outbox.collectAsState()
    val historyExpanded = settings.historyExpanded
    var confirmClearHistory by remember { mutableStateOf(false) }
    var connSettingsKind by remember { mutableStateOf<String?>(null) }
    var showScanner by remember { mutableStateOf(false) }
    var joinTarget by remember { mutableStateOf<WifiNetwork?>(null) }
    var joinNote by remember { mutableStateOf<String?>(null) }
    var homeNote by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) { connectivity.refresh() }

    // The connection mode follows reality: if our hotspot or P2P group is
    // up, that mode is the selected one.
    var mode by rememberSaveable { mutableStateOf(0) }
    // Scan for the WiFi section's network list whenever it is shown.
    LaunchedEffect(mode) {
        if (mode == 0 && supportsWifiNetworkList()) connectivity.scanWifiNetworks()
    }
    LaunchedEffect(connState.hotspot, connState.wifiDirect) {
        mode = when {
            connState.hotspot != null -> 1
            connState.wifiDirect != null -> 2
            else -> mode
        }
    }

    // The wordmark is this page's title band: pinned above the list
    // rather than riding in it, so it holds its place while the page
    // scrolls and only raises a hairline once content moves under it.
    Column(Modifier.fillMaxSize()) {
        LsexPageHeader(
            scrolled = listState.canScrollBackward,
            containerColor = pageBackground(),
        ) { LsexWordmark() }
        LazyColumn(
            Modifier.fillMaxWidth().weight(1f),
            state = listState,
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 12.dp, bottom = 140.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {

        // ── Your device ──
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(strings.yourDevice,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f),
                )
                LsexOutlinedButton(onClick = onReceiveViaLink) {
                    Icon(MaterialSymbols.Outlined.Link, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(strings.receiveViaLink)
                }
            }
        }
        item {
            Surface(
                // A capsule: the row is exactly 72dp tall (56dp avatar +
                // 8dp padding top/bottom) and the 36dp token corner is
                // half the height — so the ends are true semicircles, and
                // the 8dp leading inset puts the avatar's center on the
                // end-cap's center (the same concentric rule as the rows).
                shape = RoundedCornerShape(LsexCornerCard),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                // The card holds ONLY the avatar + device name. No offset
                // hack: content is centred in the capsule, so there is no
                // dead band under the name.
                Row(
                    modifier = Modifier.padding(
                        start = DeviceCardAvatarInset,
                        end = 20.dp,
                        top = DeviceCardAvatarInset,
                        bottom = DeviceCardAvatarInset,
                    ),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(56.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                avatarIcon(settings.avatar)
                                    ?: deviceIcon(local.deviceType),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(28.dp),
                            )
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Text(
                        settings.alias.ifEmpty { local.alias },
                        style = MaterialTheme.typography.titleLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
        item {
            // Ernest (2026-11-13): the chips read (IP) (Port) (Protocol) —
            // the current IP replaces the HTTPS chip in this view. They live
            // OUTSIDE the card, on their own row beneath it (2026-11-21).
            // Each chip sits in an equal third, so the row is centred and
            // every chip lines up with the segmented button beneath it: the
            // 16dp inset mirrors the setup card's inner padding, which is
            // the only way the thirds land on the buttons' own thirds.
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    InfoChip(localIp ?: strings.noIp)
                }
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    InfoChip(strings.portChip.fill(local.port))
                }
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                    InfoChip(strings.protocolChip.fill("2.2"))
                }
            }
        }

        // ── Setup your connection ──
        item {
            Text(strings.setupConnection, style = MaterialTheme.typography.titleLarge)
        }
        item {
            Surface(
                shape = RoundedCornerShape(LsexCornerCard),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                // Buttons and toggle segments keep a 48dp touch target and
                // centre their 40dp container in it, so the visible shape
                // sits 4dp further from the edge than the layout does. With
                // 16dp horizontally and 12dp vertically the *visible* inset
                // is 16dp on every side, which lets the group's 20dp corner
                // share its center with the card's 36dp corner (16 + 20 =
                // 36) — radii and heights stay untouched.
                Column(
                    Modifier.animateContentSize(bouncySizeSpring())
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    ConnectedChoiceGroup(
                        options = listOf(
                            MaterialSymbols.Outlined.Wifi to "WiFi",
                            MaterialSymbols.Outlined.Wifi_tethering to "Hotspot",
                            MaterialSymbols.Outlined.Router to "WDirect",
                        ),
                        selectedIndex = mode,
                        modifier = Modifier.fillMaxWidth(),
                        // The setup card behind is surfaceContainer — take
                        // two steps so the unchecked pills actually show.
                        uncheckedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    ) { index ->
                        mode = index
                        connectivity.clearMessage()
                    }
                    when (mode) {
                        0 -> {
                            if (supportsWifiNetworkList()) {
                            Text(strings.networks, style = MaterialTheme.typography.titleSmall)
    // Ernest's point 21 (v0.10.0): with Location off, Android
    // returns an empty scan list — say so, with the way out.
    if (connState.locationOff) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                MaterialSymbols.Outlined.Location_off,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                strings.locationOffNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = { connectivity.openLocationSettings() }) {
                Text(strings.turnOn)
            }
        }
    }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                    modifier = Modifier.size(40.dp),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            MaterialSymbols.Outlined.Wifi,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                        )
                                    }
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    when (connState.wifiEnabled) {
                                        true -> "Wi-Fi is on"
                                        false -> "Wi-Fi is off"
                                        null -> "Wi-Fi"
                                    },
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.weight(1f),
                                )
                                LsexButton(onClick = { connectivity.toggleWifi() }) {
                                    Text(if (connState.wifiEnabled == true) "Settings" else "Turn on")
                                }
                            }
                            } else {
                                // Android (Ernest, v0.12.0): no network
                                // listing — the whole status area is one
                                // full-width Wi-Fi button; the QR scanner
                                // below stays.
                                LsexButton(
                                    onClick = { connectivity.toggleWifi() },
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text(if (connState.wifiEnabled == true) "Settings" else "Turn on")
                                }
                            }
                            LsexOutlinedButton(
                                onClick = { showScanner = true },
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Icon(MaterialSymbols.Outlined.Qr_code_scanner, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(strings.scanCodeToJoin)
                            }
                            if (supportsWifiNetworkList() && connState.wifiNetworks.isEmpty()) {
                                // Never leave this section silently empty
                                // (v0.10.0 verdict): say WHY there is no
                                // list and offer the one tap that fixes it.
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        when {
                                            connState.wifiPermissionMissing ->
                                                "Listing networks needs the nearby-devices permission."
                                            connState.scanningNetworks ->
                                                "Scanning for networks\u2026"
                                            else ->
                                                "No networks listed yet."
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.weight(1f),
                                    )
                                    if (connState.wifiPermissionMissing) {
                                        LsexButton(onClick = { connectivity.scanWifiNetworks() }) {
                                            Text(strings.grant)
                                        }
                                    } else {
                                        LsexIconButton(onClick = { connectivity.scanWifiNetworks() }) {
                                            Icon(
                                                MaterialSymbols.Outlined.Refresh,
                                                contentDescription = strings.scanForNetworks,
                                            )
                                        }
                                    }
                                }
                            }
                            if (supportsWifiNetworkList() && connState.wifiNetworks.isNotEmpty()) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(strings.nearbyNetworks,
                                        style = MaterialTheme.typography.titleSmall,
                                        modifier = Modifier.weight(1f),
                                    )
                                    LsexIconButton(onClick = { connectivity.scanWifiNetworks() }) {
                                        Icon(
                                            MaterialSymbols.Outlined.Refresh,
                                            contentDescription = strings.scanAgain,
                                        )
                                    }
                                }
                                connState.wifiNetworks.take(8).forEach { network ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        // Mockup anatomy: the signal glyph sits
                                        // in a filled circle, Connect is a
                                        // filled pill button.
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.surfaceContainerHighest,
                                            modifier = Modifier.size(40.dp),
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    when {
                                                        network.level >= -55 ->
                                                            MaterialSymbols.Outlined.Signal_wifi_4_bar
                                                        network.level >= -70 ->
                                                            MaterialSymbols.Outlined.Wifi_2_bar
                                                        else -> MaterialSymbols.Outlined.Wifi_1_bar
                                                    },
                                                    contentDescription = null,
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(20.dp),
                                                )
                                            }
                                        }
                                        Spacer(Modifier.width(12.dp))
                                        Text(
                                            network.ssid,
                                            style = MaterialTheme.typography.bodyLarge,
                                            modifier = Modifier.weight(1f),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        if (network.secured) {
                                            Icon(
                                                MaterialSymbols.Outlined.Lock,
                                                contentDescription = strings.secured,
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(16.dp),
                                            )
                                            Spacer(Modifier.width(6.dp))
                                        }
                                        if (network.connected) {
                                            Text(strings.connected,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = MaterialTheme.colorScheme.tertiary,
                                            )
                                        } else {
                                            LsexButton(onClick = {
                                                if (network.secured) {
                                                    joinTarget = network
                                                } else {
                                                    joinNote = joinWifiNetwork(
                                                        network.ssid, null, null,
                                                    )
                                                }
                                            }) { Text(strings.connectLabel) }
                                        }
                                    }
                                }
                            }
                            if (joinNote != null) {
                                Text(
                                    joinNote!!,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                        1 -> {
                            val hotspot = connState.hotspot
                            if (hotspot == null) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    LsexButton(
                                        onClick = { connectivity.toggleHotspot() },
                                        modifier = Modifier.weight(1f),
                                    ) { Text(strings.startHotspot) }
                                    LsexOutlinedButton(onClick = { connSettingsKind = "hotspot" }) {
                                        Icon(MaterialSymbols.Outlined.Settings, contentDescription = strings.hotspotSettings)
                                    }
                                }
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(strings.hotspotIsOn,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier.weight(1f),
                                    )
                                    LsexIconButton(onClick = { connSettingsKind = "hotspot" }) {
                                        Icon(MaterialSymbols.Outlined.Settings, contentDescription = strings.hotspotSettings)
                                    }
                                }
                                // Centred on the QR code's axis: the name,
                                // password and code below share one centre.
                                Text(
                                    strings.networkName.fill(hotspot.ssid),
                                    style = MaterialTheme.typography.bodyLarge,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                if (hotspot.password.isNotEmpty()) {
                                    Text(
                                        strings.passwordValue.fill(hotspot.password),
                                        style = MaterialTheme.typography.bodyLarge,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                    QrCode(wifiQrPayload(hotspot.ssid, hotspot.password))
                                }
                                LsexOutlinedButton(
                                    onClick = { connectivity.toggleHotspot() },
                                    modifier = Modifier.fillMaxWidth(),
                                ) { Text(strings.stopHotspot) }
                            }
                        }
                        else -> {
                            val direct = connState.wifiDirect
                            if (direct == null) {
    // Ernest's point 21 (v0.10.0): with Location off, Android
    // returns an empty scan list — say so, with the way out.
    if (connState.locationOff) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                MaterialSymbols.Outlined.Location_off,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                strings.locationOffNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f),
            )
            TextButton(onClick = { connectivity.openLocationSettings() }) {
                Text(strings.turnOn)
            }
        }
    }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    LsexButton(
                                        onClick = { connectivity.toggleWifiDirect() },
                                        modifier = Modifier.weight(1f),
                                    ) { Text(strings.startWifiDirect) }
                                    LsexOutlinedButton(onClick = { connSettingsKind = "p2p" }) {
                                        Icon(MaterialSymbols.Outlined.Settings, contentDescription = strings.wifiDirectSettings)
                                    }
                                }
                            } else {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(strings.wifiDirectGroupOn,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier.weight(1f),
                                    )
                                    LsexIconButton(onClick = { connSettingsKind = "p2p" }) {
                                        Icon(MaterialSymbols.Outlined.Settings, contentDescription = strings.wifiDirectSettings)
                                    }
                                }
                                Text(
                                    strings.networkName.fill(direct.ssid),
                                    style = MaterialTheme.typography.bodyLarge,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                if (direct.password.isNotEmpty()) {
                                    Text(
                                        strings.passwordValue.fill(direct.password),
                                        style = MaterialTheme.typography.bodyLarge,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth(),
                                    )
                                }
                                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                    QrCode(wifiQrPayload(direct.ssid, direct.password))
                                }
                                LsexOutlinedButton(
                                    onClick = { connectivity.toggleWifiDirect() },
                                    modifier = Modifier.fillMaxWidth(),
                                ) { Text(strings.stopWifiDirect) }
                            }
                        }
                    }
                    connState.message?.let { message ->
                        Text(
                            message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                    if (connState.busy) {
                        ContainedLoadingIndicator()
                    }
                }
            }
        }

        // ── History ──
        // The list pattern UDYAT nailed and Ernest pointed at
        // (v0.10.0): ONE segmented Minus-style group directly on the
        // page background — header is the group's first tile, the
        // expand chevron rides in the vertical pill, rows are the
        // remaining tiles with 2dp seams. (Earlier sin: the whole
        // group nested inside an extra card, which flattened it.)
        item {
            // No `animateContentSize` here: the rows live inside
            // [LsexExpandableSection], which already animates the height
            // on its own spec. A second content-size animation on the
            // parent chased a child that was itself changing every
            // frame, so the section opened with a lagging, doubled
            // spring and the seams around the hidden rows breathed on
            // the way in.
            Column(
                verticalArrangement =
                    Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
            ) {
                LsexSegmentedItem(
                    index = 0,
                    count = if (historyExpanded && history.isNotEmpty()) {
                        minOf(history.size, 30) + 1
                    } else {
                        1
                    },
                    onClick = {
                        controller.updateSettings(
                            settings.copy(historyExpanded = !historyExpanded),
                        )
                    },
                    leading = {
                        // Settings-page treatment: the row's icon rides on a
                        // circular chip, concentric with the row's leading
                        // corner (LsexSegmentedItem applies the chip inset).
                        MinusLeadingIcon(
                            MaterialSymbols.Outlined.History,
                            active = false,
                        )
                    },
                    trailing = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            if (history.isNotEmpty()) {
                                TextButton(
                                    onClick = { confirmClearHistory = true },
                                ) {
                                    Text(strings.clear)
                                }
                            }
                            PillChevron(
                                icon = if (historyExpanded) {
                                    MaterialSymbols.Outlined.Expand_less
                                } else {
                                    MaterialSymbols.Outlined.Expand_more
                                },
                            )
                        }
                    },
                ) {
                    Text(strings.historyLabel)
                }
                // The section animates open and shut: the earlier
                // plain `if (historyExpanded)` snapped the rows in
                // and out with no transition at all.
                LsexExpandableSection(expanded = historyExpanded) {
                    if (history.isEmpty()) {
                        if (!settings.tourSeen) {
                            // First-run tour placeholder (v0.12.4): a
                            // fake row that peeks its swipe actions;
                            // double-tap dismisses the tour for good.
                            Column(
                                verticalArrangement =
                                    Arrangement.spacedBy(
                                        ListItemDefaults.SegmentedGap,
                                    ),
                            ) {
                                Box(
                                    Modifier.pointerInput(Unit) {
                                        detectTapGestures(
                                            onDoubleTap = {
                                                controller.updateSettings(
                                                    settings.copy(tourSeen = true),
                                                )
                                            },
                                        )
                                    },
                                ) {
                                    HistoryRow(
                                        entry = HistoryEntry(
                                            timeMillis = 0,
                                            peerAlias = "Pixel 9",
                                            fileName = "IMG_2041.jpg",
                                            size = 2_400_000,
                                            incoming = true,
                                            success = true,
                                        ),
                                        index = 1,
                                        count = 2,
                                        onRemove = {},
                                        hintSwipe = true,
                                    )
                                }
                                Text(
                                    strings.tourHint,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme
                                        .onSurfaceVariant,
                                    // No horizontal padding: the list already
                                    // carries the page's 16dp, so extra inset
                                    // left this text hanging off the card edge.
                                    modifier = Modifier.padding(
                                        vertical = 4.dp,
                                    ),
                                )
                            }
                        } else {
                            Text(strings.nothingYetFinished,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    } else {
                        val clipboard = LocalClipboardManager.current
                        val shown = history.take(30)
                        Column(
                            verticalArrangement =
                                Arrangement.spacedBy(
                                    ListItemDefaults.SegmentedGap,
                                ),
                        ) {
                            shown.forEachIndexed { index, entry ->
                                HistoryRow(
                                    entry = entry,
                                    index = index + 1,
                                    count = shown.size + 1,
                                    onOpen = entry.uri.takeIf { it.isNotEmpty() }
                                        ?.let { uri -> { openReceivedFile(uri, entry.fileName) } },
                                    onInstall = if (
                                        !entry.incoming && entry.uri.isEmpty()
                                    ) {
                                        null
                                    } else if (isInstallablePackage(entry.fileName) && installerSupported()) {
                                        entry.uri.takeIf { it.isNotEmpty() }
                                            ?.let { uri -> { installPackage(uri, entry.fileName) } }
                                    } else {
                                        null
                                    },
                                    onResend = if (!entry.incoming && !entry.success && entry.handle.isNotEmpty()) {
                                        {
                                            // Resume a failed send (Ernest's rule): if its
                                            // outbox job is still around, retry it; else
                                            // re-send to the device if it is nearby now.
                                            val job = outbox.firstOrNull {
                                                it.targetAlias == entry.peerAlias && it.hasFailures
                                            }
                                            val device = devices.firstOrNull {
                                                it.info.alias == entry.peerAlias
                                            }
                                            when {
                                                job != null -> controller.retryOutboxJob(job.id)
                                                device != null -> controller.sendFiles(
                                                    device,
                                                    listOf(PickedFile(entry.handle, entry.fileName, entry.size)),
                                                )
                                                else -> homeNote = "${entry.peerAlias} isn't nearby right now"
                                            }
                                            if (job != null || device != null) onGoToShare()
                                        }
                                    } else {
                                        null
                                    },
                                    onCopy = (
                                        entry.preview
                                            ?: if (entry.uri.isEmpty() && entry.handle.isEmpty()) {
                                                // Pre-v0.12.0 text entries kept the
                                                // (truncated) text in fileName.
                                                entry.fileName
                                            } else {
                                                null
                                            }
                                        )?.let { text ->
                                        { clipboard.setText(AnnotatedString(text)) }
                                    },
                                    onRemove = { controller.removeHistoryEntry(entry) },
                                    onDeleteFile = if (entry.incoming && entry.uri.isNotEmpty()) {
                                        {
                                            deleteReceivedFile(entry.uri)
                                            controller.removeHistoryEntry(entry)
                                        }
                                    } else {
                                        null
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
        homeNote?.let { note ->
            item {
                Text(
                    note,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
            }
        }
    }
    }

    connSettingsKind?.let { kind ->
        ConnectionSettingsDialog(
            controller = controller,
            settings = settings,
            kind = kind,
            onDismiss = { connSettingsKind = null },
        )
    }
    if (showScanner) {
        AlertDialog(
            onDismissRequest = { showScanner = false },
            title = { Text(strings.scanCode) },
            text = {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .height(320.dp)
                        // QR plate corner: 36dp dialog − 16dp inset = 20dp
                        // (concentric rule, same as QrCode()).
                        .clip(RoundedCornerShape(lsexInnerCorner(LsexCornerCard, 16.dp))),
                ) {
                    QrScannerView(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(
                                RoundedCornerShape(
                                    lsexInnerCorner(LsexCornerCard, 16.dp),
                                ),
                            ),
                        onCode = { code ->
                            showScanner = false
                            val wifi = parseWifiQr(code)
                            when {
                                wifi != null -> scope.launch {
                                    homeNote = withContext(Dispatchers.IO) {
                                        joinWifiNetwork(wifi.first, wifi.second, wifi.third)
                                    }
                                }
                                code.startsWith("http://") || code.startsWith("https://") ->
                                    openUrl(code)
                                else -> homeNote = strings.scannerInvalidCode
                            }
                        },
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showScanner = false }) { Text(strings.close) }
            },
        )
    }
    val joining = joinTarget
    if (joining != null) {
        var password by remember(joining.ssid) { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { joinTarget = null },
            title = { Text(strings.joinNetwork.fill(joining.ssid)) },
            text = {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(strings.password) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    joinTarget = null
                    scope.launch {
                        joinNote = withContext(Dispatchers.IO) {
                            joinWifiNetwork(joining.ssid, password, "WPA")
                        }
                    }
                }) { Text(strings.connectLabel) }
            },
            dismissButton = {
                TextButton(onClick = { joinTarget = null }) { Text(strings.cancel) }
            },
        )
    }
    if (confirmClearHistory) {
        LsexConfirmDialog(
            title = strings.clearHistoryTitle,
            text = strings.clearHistoryText,
            confirmLabel = strings.clear,
            onConfirm = {
                confirmClearHistory = false
                controller.clearHistory()
            },
            onDismiss = { confirmClearHistory = false },
        )
    }
}

/** Hotspot / Wi-Fi Direct preferences (also under Settings → Connection). */
@Composable
private fun ConnectionSettingsDialog(
    controller: LocalSendController,
    settings: AppSettings,
    kind: String,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    val isHotspot = kind == "hotspot"
    var name by remember(settings) {
        mutableStateOf(if (isHotspot) settings.hotspotSsid else settings.p2pName)
    }
    var password by remember(settings) {
        mutableStateOf(if (isHotspot) settings.hotspotPassword else settings.p2pPassword)
    }
    var band by remember(settings) {
        mutableStateOf(if (isHotspot) settings.hotspotBand else settings.p2pBand)
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isHotspot) strings.hotspotSettings else strings.wifiDirectSettings) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                if (isHotspot && !hotspotConfigEditable()) {
                    // Android reserves hotspot credentials to system
                    // apps: the system assigns them, and the running
                    // hotspot card shows what took effect.
                    Text(
                        strings.hotspotAssignedNote,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                } else {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(if (isHotspot) "Network name (SSID)" else "Group name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(strings.passwordHint) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(strings.band, style = MaterialTheme.typography.titleSmall)
                ConnectedChoiceGroup(
                    options = listOf(
                        MaterialSymbols.Outlined.Wifi to "Auto",
                        MaterialSymbols.Outlined.Wifi_1_bar to "2.4 GHz",
                        MaterialSymbols.Outlined.Signal_wifi_4_bar to "5 GHz",
                    ),
                    selectedIndex = when (band) {
                        "2.4" -> 1
                        "5" -> 2
                        else -> 0
                    },
                    onSelect = { index ->
                        band = listOf("auto", "2.4", "5")[index]
                    },
                    modifier = Modifier.fillMaxWidth(),
                    // Dialog surface is surfaceContainerHigh — keep the
                    // unchecked segments a step lighter so they stay pills.
                    uncheckedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                )
                Text(
                    if (isHotspot) {
                        "Applied when the hotspot starts."
                    } else {
                        "Wi-Fi Direct uses your name, password and band when the group is created (Android 10+)."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                }
            }
        },
        confirmButton = {
            if (isHotspot && !hotspotConfigEditable()) {
                TextButton(onClick = onDismiss) { Text(strings.ok) }
            } else {
                TextButton(onClick = {
                    controller.updateSettings(
                        if (isHotspot) {
                            settings.copy(hotspotSsid = name, hotspotPassword = password, hotspotBand = band)
                        } else {
                            settings.copy(p2pName = name, p2pPassword = password, p2pBand = band)
                        },
                    )
                    onDismiss()
                }) { Text(strings.save) }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}

private fun formatDate(millis: Long): String {
    if (millis <= 0) return ""
    val z = millis / 86_400_000 + 719_468
    val era = if (z >= 0) z / 146_097 else (z - 146_096) / 146_097
    val doe = z - era * 146_097
    val yoe = (doe - doe / 1460 + doe / 36_524 - doe / 146_096) / 365
    val y = yoe + era * 400
    val doy = doe - (365 * yoe + yoe / 4 - yoe / 100)
    val mp = (5 * doy + 2) / 153
    val d = doy - (153 * mp + 2) / 5 + 1
    val m = if (mp < 10) mp + 3 else mp - 9
    val year = if (m <= 2) y + 1 else y
    fun p2(v: Long): String = v.toString().padStart(2, '0')
    return "$year-${p2(m)}-${p2(d)}"
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun AppsBrowser(
    settings: AppSettings,
    onToggleHideSystem: () -> Unit,
    stagedIds: Set<String>,
    onToggleApp: (InstalledApp) -> Unit,
) {
    val strings = LocalStrings.current
    val apps by produceState<List<InstalledApp>>(emptyList()) {
        value = withContext(Dispatchers.IO) { loadInstalledApps() }
    }
    var query by remember { mutableStateOf("") }
    // Split apps (v0.10.0): tapping one first zips base + splits into
    // a .apks (IO), then stages THAT — sending the base alone shipped
    // a broken app. Prepared bundles are remembered per package so
    // un-staging uses the same handle.
    val scope = rememberCoroutineScope()
    var bundles by remember { mutableStateOf<Map<String, PickedFile>>(emptyMap()) }
    // Per-package preparing set (Ernest, v0.12.2 verdict #6): the
    // old single-slot guard silently DROPPED taps on every other
    // split app while one was bundling, and leaving the tab
    // cancelled the composition scope mid-bundle, losing the
    // selection altogether.
    var preparing by remember { mutableStateOf<Set<String>>(emptySet()) }
    fun toggleApp(app: InstalledApp) {
        if (app.splitHandles.isEmpty()) {
            onToggleApp(app)
            return
        }
        val prepared = bundles[app.packageName]
        if (prepared != null) {
            onToggleApp(
                app.copy(apkHandle = prepared.handle, apkSize = prepared.size),
            )
            return
        }
        if (app.packageName in preparing) return
        preparing = preparing + app.packageName
        scope.launch {
            // NonCancellable: the bundle is a cache file the parent
            // still stages even if this browser leaves composition
            // (tab switch) while it is being written.
            val bundle = withContext(Dispatchers.IO + NonCancellable) {
                stageAppBundle(app)
            }
            preparing = preparing - app.packageName
            if (bundle != null) {
                bundles = bundles + (app.packageName to bundle)
                onToggleApp(
                    app.copy(apkHandle = bundle.handle, apkSize = bundle.size),
                )
            }
        }
    }
    val visible = apps.filter { app ->
        (!settings.hideSystemApps || !app.isSystem) &&
            (query.isBlank() || app.label.contains(query, ignoreCase = true) ||
                app.packageName.contains(query, ignoreCase = true))
    }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // The official MD3 search box (Ernest's rule: the SearchBar
        // component, not a plain text field). Used collapsed — the
        // results are the list right below it.
        SearchBar(
            inputField = {
                SearchBarDefaults.InputField(
                    query = query,
                    onQueryChange = { query = it },
                    onSearch = {},
                    expanded = false,
                    onExpandedChange = {},
                    placeholder = { Text(strings.searchApps) },
                    leadingIcon = {
                        Icon(MaterialSymbols.Outlined.Search, contentDescription = null)
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            LsexIconButton(onClick = { query = "" }) {
                                Icon(MaterialSymbols.Outlined.Close, contentDescription = strings.clear)
                            }
                        }
                    },
                )
            },
            expanded = false,
            onExpandedChange = {},
            // The page header already consumes the status-bar inset; the
            // SearchBar's own default would add it a second time as a blank
            // band above the field.
            windowInsets = WindowInsets(0, 0, 0, 0),
            modifier = Modifier.fillMaxWidth(),
        ) {}
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                strings.myAppsCount.fill(visible.size),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            Text(strings.hideSystem, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.width(8.dp))
            Switch(checked = settings.hideSystemApps, onCheckedChange = { onToggleHideSystem() })
        }
        if (apps.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                ContainedLoadingIndicator()
            }
        } else {
            LazyColumn(
                verticalArrangement =
                    Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
            ) {
                itemsIndexed(
                    visible,
                    key = { _, app -> app.packageName },
                ) { index, app ->
                    val effectiveHandle =
                        bundles[app.packageName]?.handle ?: app.apkHandle
                    val checked = "file:$effectiveHandle" in stagedIds ||
                        "file:${app.apkHandle}" in stagedIds
                    // Checked rows round out to a standalone 36dp tile,
                    // same as the other picker tabs.
                    val resting = if (checked) {
                        RoundedCornerShape(LsexCornerCard)
                    } else {
                        historyTileShape(index, visible.size)
                    }
                    LsexSegmentedItem(
                        index = index,
                        count = visible.size,
                        selected = checked,
                        shapesOverride = minusRowShapes(resting = resting),
                        onClick = { toggleApp(app) },
                        leading = {
                            AppIcon(app.packageName, Modifier.size(42.dp))
                        },
                        supporting = { Text(formatSize(app.apkSize)) },
                        trailing = {
                            LsexCheckbox(
                                checked = checked,
                                onCheckedChange = { toggleApp(app) },
                                modifier = Modifier.offset(x = LsexCheckboxEndShift),
                            )
                        },
                    ) {
                        Text(app.label)
                    }
                }
            }
        }
    }
}

private enum class BrowseSort { Name, Size, Date, Type }

/**
 * Explorer sort state (Ernest, v0.12.2 verdict #3 + #7): a criterion
 * AND a direction — tapping the active criterion again (or the
 * menu's Reverse-order checkbox) flips it. The state is SAVEABLE:
 * it persists in AppSettings as a global default, with optional
 * per-folder overrides ("Only for this folder").
 */
private data class SortState(val mode: BrowseSort, val ascending: Boolean) {
    fun encode(): String = "${mode.name}:${if (ascending) "1" else "0"}"

    companion object {
        fun decode(raw: String?): SortState? {
            if (raw == null) return null
            val mode = BrowseSort.entries
                .firstOrNull { it.name == raw.substringBefore(':') } ?: return null
            return SortState(mode, raw.substringAfter(':', "1") != "0")
        }
    }
}

/** Each criterion's natural direction (what "not reversed" means). */
private val BrowseSort.defaultAscending: Boolean
    get() = when (this) {
        BrowseSort.Name, BrowseSort.Type -> true
        BrowseSort.Size, BrowseSort.Date -> false
    }

private fun AppSettings.globalSortState(): SortState = SortState(
    BrowseSort.entries.firstOrNull { it.name == browseSortMode } ?: BrowseSort.Name,
    browseSortAscending,
)

/** File-browser filters (Ernest, v0.11.0: "we need filter options"). */
private enum class FileFilter { All, Folders, Images, Videos, Audio, Documents, Apks, Archives }

private fun FileFilter.matches(item: BrowserItem): Boolean {
    if (this == FileFilter.All) return true
    if (this == FileFilter.Folders) return item.isFolder
    if (item.isFolder) return false
    val ext = item.name.substringAfterLast('.', "").lowercase()
    val mime = item.mimeType.lowercase()
    return when (this) {
        FileFilter.Images -> mime.startsWith("image/") ||
            ext in setOf("jpg", "jpeg", "png", "gif", "webp", "bmp", "svg", "heic")
        FileFilter.Videos -> mime.startsWith("video/") ||
            ext in setOf("mp4", "mkv", "webm", "avi", "mov", "3gp")
        FileFilter.Audio -> mime.startsWith("audio/") ||
            ext in setOf("mp3", "flac", "ogg", "opus", "wav", "m4a", "aac")
        FileFilter.Documents -> mime.startsWith("text/") ||
            mime == "application/pdf" ||
            ext in setOf("pdf", "doc", "docx", "txt", "md", "odt", "xls", "xlsx", "ppt", "pptx", "csv", "json", "xml")
        FileFilter.Apks -> ext in setOf("apk", "apks", "xapk", "apkm", "aab")
        FileFilter.Archives -> ext in setOf("zip", "tar", "gz", "xz", "7z", "rar", "zst", "bz2")
        else -> true
    }
}

/** Music filters: by format family (the metadata the browser has). */
private enum class AudioFilter { All, Mp3, Flac, Other }

private fun AudioFilter.matches(item: BrowserItem): Boolean {
    if (this == AudioFilter.All) return true
    val ext = item.name.substringAfterLast('.', "").lowercase()
    val mime = item.mimeType.lowercase()
    return when (this) {
        AudioFilter.Mp3 -> ext == "mp3" || mime == "audio/mpeg"
        AudioFilter.Flac -> ext == "flac" || mime == "audio/flac"
        AudioFilter.Other -> ext !in setOf("mp3", "flac") &&
            mime !in setOf("audio/mpeg", "audio/flac")
        else -> true
    }
}

/** Filter control mirroring [SortMenuButton], shared by Files + Music. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun FilterMenuButton(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
) {
    val strings = LocalStrings.current
    var open by remember { mutableStateOf(false) }
    // The trigger's box is the popup's anchor: the bubble hangs under the
    // button, end-aligned to it (see LsexMenuPositionProvider).
    Box {
        LsexIconButton(onClick = { open = true }) {
            Icon(MaterialSymbols.Outlined.Filter_alt, contentDescription = strings.filter)
        }
        // The official MD3 Expressive popup: a rounded group bubble whose
        // items carry the library's own corner geometry, so the press
        // morphs the item's corners instead of just rippling.
        LsexMenuPopup(
            expanded = open,
            onDismissRequest = { open = false },
        ) {
            LsexMenuGroup {
                options.forEachIndexed { index, label ->
                    LsexMenuItem(
                        text = label,
                        onClick = { onSelect(index); open = false },
                        index = index,
                        count = options.size,
                        // Selectable row: the active option takes the app's
                        // tertiaryContainer pill / onTertiaryContainer content
                        // (library SelectableDropdownMenuItem defaults), the
                        // same selected look as the rest of the app.
                        selected = selectedIndex == index,
                        trailingIcon = {
                            if (selectedIndex == index) {
                                Icon(MaterialSymbols.Outlined.Check, contentDescription = null)
                            }
                        },
                    )
                }
            }
        }
    }
}

/**
 * Sort control shared by the Files and Music browsers (v0.10.0;
 * v0.12.2 verdict #3/#7: reversible + saveable). Tapping the active
 * criterion flips its direction; the menu also carries Ernest's two
 * checkboxes — Reverse order, and (Files only) Only for this
 * folder. Checkbox rows keep the menu open.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SortMenuButton(
    state: SortState,
    onState: (SortState) -> Unit,
    onlyThisFolder: Boolean? = null,
    onOnlyThisFolder: ((Boolean) -> Unit)? = null,
) {
    val strings = LocalStrings.current
    var open by remember { mutableStateOf(false) }
    val hasFolderToggle = onlyThisFolder != null && onOnlyThisFolder != null
    // One flat list of entries so the library can hand out the right
    // corner geometry to each row (leading / middle / trailing).
    val entryCount = BrowseSort.entries.size + 1 + (if (hasFolderToggle) 1 else 0)
    // The trigger's box is the popup's anchor: the bubble hangs under the
    // button, end-aligned to it (see LsexMenuPositionProvider).
    Box {
        LsexIconButton(onClick = { open = true }) {
            Icon(MaterialSymbols.Outlined.Sort, contentDescription = strings.sort)
        }
        LsexMenuPopup(
            expanded = open,
            onDismissRequest = { open = false },
        ) {
            LsexMenuGroup {
                BrowseSort.entries.forEachIndexed { index, mode ->
                    LsexMenuItem(
                        text = mode.name,
                        onClick = {
                            onState(
                                if (mode == state.mode) {
                                    state.copy(ascending = !state.ascending)
                                } else {
                                    SortState(mode, mode.defaultAscending)
                                },
                            )
                            open = false
                        },
                        index = index,
                        count = entryCount,
                        leadingIcon = {
                            if (state.mode == mode) {
                                Icon(
                                    if (state.ascending) {
                                        MaterialSymbols.Outlined.Arrow_upward
                                    } else {
                                        MaterialSymbols.Outlined.Arrow_downward
                                    },
                                    contentDescription = null,
                                )
                            }
                        },
                        trailingIcon = {
                            if (state.mode == mode) {
                                Icon(MaterialSymbols.Outlined.Check, contentDescription = null)
                            }
                        },
                    )
                }
                LsexMenuDivider()
                LsexMenuItem(
                    text = strings.reverseOrder,
                    onClick = { onState(state.copy(ascending = !state.ascending)) },
                    index = BrowseSort.entries.size,
                    count = entryCount,
                    trailingIcon = {
                        Checkbox(
                            checked = state.ascending != state.mode.defaultAscending,
                            onCheckedChange = null,
                        )
                    },
                )
                if (hasFolderToggle) {
                    LsexMenuItem(
                        text = strings.onlyForThisFolder,
                        onClick = { onOnlyThisFolder(!onlyThisFolder) },
                        index = BrowseSort.entries.size + 1,
                        count = entryCount,
                        trailingIcon = {
                            Checkbox(checked = onlyThisFolder, onCheckedChange = null)
                        },
                    )
                }
            }
        }
    }
}

private fun List<BrowserItem>.sortedForBrowse(state: SortState): List<BrowserItem> {
    val comparator: Comparator<BrowserItem> = when (state.mode) {
        BrowseSort.Name -> compareBy { it.name.lowercase() }
        BrowseSort.Size -> compareBy { it.size }
        BrowseSort.Date -> compareBy { it.dateMillis }
        BrowseSort.Type -> compareBy<BrowserItem> {
            it.name.substringAfterLast('.', "").lowercase()
        }.thenBy { it.name.lowercase() }
    }
    return sortedWith(if (state.ascending) comparator else comparator.reversed())
}

/**
 * Music browser (v0.10.0): Ernest asked for search + filter + sort in
 * the explorer and the music view. Rows are the rounded
 * surfaceContainer tiles used across the redesigned browse.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun AudioList(
    items: List<BrowserItem>,
    stagedIds: Set<String>,
    onToggleItem: (BrowserItem) -> Unit,
    settings: AppSettings,
    onUpdateSettings: (AppSettings) -> Unit,
) {
    val strings = LocalStrings.current
    var query by remember { mutableStateOf("") }
    // Saveable sort (v0.12.2 verdict #7): Music uses the shared
    // global sort state from settings — no per-folder overrides.
    val sortState = settings.globalSortState()
    var filter by remember { mutableStateOf(AudioFilter.All) }
    val visible = items
        .filter { query.isBlank() || it.name.contains(query, ignoreCase = true) }
        .filter { filter.matches(it) }
        .sortedForBrowse(sortState)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SearchBar(
            inputField = {
                SearchBarDefaults.InputField(
                    query = query,
                    onQueryChange = { query = it },
                    onSearch = {},
                    expanded = false,
                    onExpandedChange = {},
                    placeholder = { Text(strings.searchMusic) },
                    leadingIcon = {
                        Icon(MaterialSymbols.Outlined.Search, contentDescription = null)
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            LsexIconButton(onClick = { query = "" }) {
                                Icon(
                                    MaterialSymbols.Outlined.Close,
                                    contentDescription = strings.clear,
                                )
                            }
                        }
                    },
                )
            },
            expanded = false,
            onExpandedChange = {},
            // Header owns the status-bar inset already (see AppsBrowser).
            windowInsets = WindowInsets(0, 0, 0, 0),
            modifier = Modifier.fillMaxWidth(),
        ) {}
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                strings.musicCount.fill(visible.size),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f),
            )
            FilterMenuButton(
                options = AudioFilter.entries.map { it.name },
                selectedIndex = AudioFilter.entries.indexOf(filter),
            ) { filter = AudioFilter.entries[it] }
            SortMenuButton(
                state = sortState,
                onState = { new ->
                    onUpdateSettings(
                        settings.copy(
                            browseSortMode = new.mode.name,
                            browseSortAscending = new.ascending,
                        ),
                    )
                },
            )
        }
        LazyColumn(
            verticalArrangement =
                Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            itemsIndexed(visible, key = { _, item -> item.id }) { index, item ->
                val checked = "file:${item.handle}" in stagedIds
                // A checked row offers itself as a standalone tile: all four
                // corners round to 36dp (same as a settings row in its ON
                // state) instead of keeping the group's 4dp seam corners.
                val resting = if (checked) {
                    RoundedCornerShape(LsexCornerCard)
                } else {
                    historyTileShape(index, visible.size)
                }
                LsexSegmentedItem(
                    index = index,
                    count = visible.size,
                    selected = checked,
                    shapesOverride = minusRowShapes(resting = resting),
                    onClick = { onToggleItem(item) },
                    leading = {
                        BrowserThumbnail(
                            item,
                            Modifier.size(MinusLeadingChipDiameter)
                                .clip(RoundedCornerShape(ThumbnailCorner)),
                        )
                    },
                    supporting = { Text(formatSize(item.size)) },
                    trailing = {
                        LsexCheckbox(
                            checked = checked,
                            onCheckedChange = { onToggleItem(item) },
                            modifier = Modifier.offset(x = LsexCheckboxEndShift),
                        )
                    },
                ) {
                    Text(
                        item.name,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MediaBrowser(
    kind: MediaKind,
    stagedIds: Set<String>,
    onToggleItem: (BrowserItem) -> Unit,
    settings: AppSettings,
    onUpdateSettings: (AppSettings) -> Unit,
) {
    val strings = LocalStrings.current
    val access = rememberStorageAccess()
    if (!access.mediaGranted) {
        GrantAccessCard(
            icon = MaterialSymbols.Outlined.Photo_library,
            title = strings.mediaAccessNeeded,
            body = "To browse your photos, videos and music here, LSEx needs " +
                "permission to read the media library.",
            actionLabel = "Grant access",
            onAction = access.requestMedia,
            onRecheck = access.recheck,
        )
        return
    }
    var items by remember(kind) { mutableStateOf<List<BrowserItem>?>(null) }
    LaunchedEffect(kind) { items = loadMediaItems(kind) }
    // Ernest (v0.10.0): Photos/Videos get a long-press preview
    // (desktop shows an expand icon on every tile instead).
    // v0.11.0: the preview is a true FULLSCREEN viewer, and the
    // Photos/Videos tabs can switch between grid and list.
    var preview by remember { mutableStateOf<BrowserItem?>(null) }
    var listView by remember(kind) { mutableStateOf(false) }
    val loaded = items
    when {
        loaded == null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            ContainedLoadingIndicator()
        }
        loaded.isEmpty() -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(strings.nothingHereYet,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        kind == MediaKind.AUDIO -> AudioList(
            items = loaded,
            stagedIds = stagedIds,
            onToggleItem = onToggleItem,
            settings = settings,
            onUpdateSettings = onUpdateSettings,
        )
        else -> Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    strings.itemsCount.fill(loaded.size),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f),
                )
                LsexIconButton(onClick = { listView = !listView }) {
                    Icon(
                        if (listView) {
                            MaterialSymbols.Outlined.Grid_view
                        } else {
                            MaterialSymbols.Outlined.View_list
                        },
                        contentDescription = if (listView) "Grid view" else "List view",
                    )
                }
            }
            if (listView) {
                LazyColumn(
                    verticalArrangement =
                        Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    itemsIndexed(loaded, key = { _, item -> item.id }) { index, item ->
                        val checked = "file:${item.handle}" in stagedIds
                        // Same as the audio list: a checked row rounds out
                        // to 36dp on all four corners like a settings row.
                        val resting = if (checked) {
                            RoundedCornerShape(LsexCornerCard)
                        } else {
                            historyTileShape(index, loaded.size)
                        }
                        LsexSegmentedItem(
                            index = index,
                            count = loaded.size,
                            selected = checked,
                            shapesOverride = minusRowShapes(resting = resting),
                            onClick = { onToggleItem(item) },
                            leading = {
                                BrowserThumbnail(
                                    item,
                                    Modifier.size(MinusLeadingChipDiameter)
                                        .clip(RoundedCornerShape(ThumbnailCorner)),
                                )
                            },
                            supporting = {
                                Text(
                                    listOf(
                                        formatSize(item.size),
                                        formatDate(item.dateMillis),
                                    ).filter { it.isNotEmpty() }.joinToString(" · "),
                                )
                            },
                            trailing = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    LsexIconButton(onClick = { preview = item }) {
                                        Icon(
                                            MaterialSymbols.Outlined.Open_in_full,
                                            contentDescription = strings.preview,
                                        )
                                    }
                                    LsexCheckbox(
                                        checked = checked,
                                        onCheckedChange = { onToggleItem(item) },
                                        modifier = Modifier.offset(x = LsexCheckboxEndShift),
                                    )
                                }
                            },
                        ) {
                            Text(
                                item.name,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = 100.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    items(loaded, key = { it.id }) { item ->
                        val checked = "file:${item.handle}" in stagedIds
                        val corner by animateDpAsState(
                            targetValue = if (checked) {
                                MediaTileSelectedCorner
                            } else {
                                LsexCornerCard
                            },
                            animationSpec = bouncyDpSpring(),
                            label = "mediaTileCorner",
                        )
                        Box(
                            Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(corner))
                                .combinedClickable(
                                    onClick = { onToggleItem(item) },
                                    onLongClick = { preview = item },
                                ),
                        ) {
                            BrowserThumbnail(item, Modifier.fillMaxSize())
                            if (!platformHasSystemSplash()) {
                                // Desktop has no long-press: an expand icon in
                                // the corner opens the same preview.
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(6.dp)
                                        .size(26.dp),
                                ) {
                                    LsexIconButton(onClick = { preview = item }) {
                                        Icon(
                                            MaterialSymbols.Outlined.Open_in_full,
                                            contentDescription = strings.preview,
                                            modifier = Modifier.size(15.dp),
                                        )
                                    }
                                }
                            }
                            if (checked) {
                                Box(
                                    Modifier
                                        .fillMaxSize()
                                        .background(
                                            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f),
                                        ),
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(MediaTileBadgeInset)
                                        .size(MediaTileBadgeSize),
                                ) {
                                    Icon(
                                        MaterialSymbols.Outlined.Check,
                                        contentDescription = strings.selected,
                                        tint = MaterialTheme.colorScheme.onTertiary,
                                        modifier = Modifier.padding(3.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    preview?.let { item ->
        FullscreenMediaPreview(
            item = item,
            checked = "file:${item.handle}" in stagedIds,
            onToggle = { onToggleItem(item) },
            onDismiss = { preview = null },
        )
    }
}

/**
 * Fullscreen media preview (Ernest, v0.11.0: "an actual fullscreen
 * preview, not what you implemented"). The media fills the screen on
 * black; videos show their poster frame with a play button that hands
 * off to the system player. Back is PREDICTIVE: the view shrinks with
 * the gesture and springs back if cancelled.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalComposeUiApi::class)
@Composable
private fun FullscreenMediaPreview(
    item: BrowserItem,
    checked: Boolean,
    onToggle: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    var scale by remember { mutableFloatStateOf(1f) }
    // Animated opening/closing (Ernest, 2026-11-15): the preview
    // fades/scales in, and dismissals play the exit before the
    // dialog actually closes — the predictive-back scale below
    // still rides on top during a back gesture.
    val transition = remember {
        MutableTransitionState(false).apply { targetState = true }
    }
    val dismiss: () -> Unit = { transition.targetState = false }
    LaunchedEffect(transition.currentState, transition.targetState) {
        if (!transition.currentState && !transition.targetState) {
            onDismiss()
        }
    }
    PredictiveBackHandler { progress ->
        try {
            progress.collect { event ->
                scale = 1f - event.progress * 0.12f
            }
            dismiss()
        } catch (e: kotlinx.coroutines.CancellationException) {
            scale = 1f
            throw e
        }
    }
    val isVideo = item.mimeType.startsWith("video/") ||
        item.name.substringAfterLast('.', "").lowercase() in
            setOf("mp4", "mkv", "webm", "avi", "mov", "3gp")
    androidx.compose.ui.window.Dialog(
        onDismissRequest = dismiss,
        properties = fullScreenDialogProperties(),
    ) {
        // This is a window of its own — the theme's own call does not reach
        // it. The viewer is always black, so force light glyphs.
        SyncSystemBarsAppearance(dark = true)
        AnimatedVisibility(
            visibleState = transition,
            enter = fadeIn(tween(200)) +
                scaleIn(
                    animationSpec = tween(260, easing = LsexEmphasizedEasing),
                    initialScale = 0.96f,
                ),
            exit = fadeOut(tween(160)) +
                scaleOut(
                    animationSpec = tween(200, easing = LsexEmphasizedEasing),
                    targetScale = 0.96f,
                ),
        ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Black)
                .scale(scale),
        ) {
            BrowserThumbnail(item, Modifier.fillMaxSize())
            if (isVideo) {
                Surface(
                    shape = CircleShape,
                    color = Color.Black.copy(alpha = 0.55f),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .size(72.dp),
                ) {
                    LsexIconButton(
                        onClick = { openReceivedFile(item.handle, item.name) },
                        modifier = Modifier.fillMaxSize(),
                    ) {
                        Icon(
                            MaterialSymbols.Outlined.Play_arrow,
                            contentDescription = strings.playInSystemPlayer,
                            tint = Color.White,
                            modifier = Modifier.size(40.dp),
                        )
                    }
                }
            }
            // Top bar: close + name, over a scrim.
            Row(
                Modifier
                    .align(Alignment.TopStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                LsexIconButton(onClick = dismiss) {
                    Icon(
                        MaterialSymbols.Outlined.Close,
                        contentDescription = strings.close,
                        tint = Color.White,
                    )
                }
                Text(
                    item.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            // Bottom bar: metadata + actions.
            Row(
                Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    listOf(formatSize(item.size), formatDate(item.dateMillis))
                        .filter { it.isNotEmpty() }
                        .joinToString(" · "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White,
                    modifier = Modifier.weight(1f),
                )
                TextButton(onClick = { openReceivedFile(item.handle, item.name) }) {
                    Text(strings.open, color = Color.White)
                }
                Spacer(Modifier.width(8.dp))
                LsexButton(onClick = { onToggle(); dismiss() }) {
                    Text(if (checked) "Remove" else "Select")
                }
            }
        }
        }
    }
}

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class,
    ExperimentalComposeUiApi::class,
)
@Composable
private fun FileBrowser(
    stagedIds: Set<String>,
    onToggleFile: (BrowserItem) -> Unit,
    onToggleFolder: (BrowserItem) -> Unit,
    onStageFile: (PickedFile) -> Unit,
    settings: AppSettings,
    onUpdateSettings: (AppSettings) -> Unit,
) {
    val strings = LocalStrings.current
    val access = rememberStorageAccess()
    val pickFiles = rememberFilePickerLauncher { picked ->
        picked.forEach { onStageFile(it) }
    }
    if (!access.fullAccess) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            GrantAccessCard(
                icon = MaterialSymbols.Outlined.Folder,
                title = strings.browseStorage,
                body = "With All files access, this tab becomes a file manager: " +
                    "drill into folders and pick anything, like Zapya. Without it, " +
                    "use the system picker.",
                actionLabel = "Grant all-files access",
                onAction = access.requestFullAccess,
                onRecheck = access.recheck,
            )
            LsexOutlinedButton(
                onClick = pickFiles,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Icon(MaterialSymbols.Outlined.Attach_file, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(strings.pickFilesSystemPicker)
            }
        }
        return
    }
    var pathStack by rememberSaveable { mutableStateOf<List<String>>(emptyList()) }
    val currentPath = pathStack.lastOrNull()
    var entries by remember { mutableStateOf<List<BrowserItem>?>(null) }
    // Ernest (v0.10.0): the explorer gets search + sort, like Music.
    var query by remember { mutableStateOf("") }
    // Saveable sort (v0.12.2 verdict #7): the effective state is the
    // per-folder override when one exists, else the global default.
    // Changing the sort edits whichever of the two is in force;
    // "Only for this folder" creates/removes the override.
    val folderOverride = currentPath?.let { SortState.decode(settings.folderSorts[it]) }
    val sortState = folderOverride ?: settings.globalSortState()
    val onlyThisFolder = folderOverride != null
    fun applySort(new: SortState) {
        if (onlyThisFolder && currentPath != null) {
            onUpdateSettings(
                settings.copy(folderSorts = settings.folderSorts + (currentPath to new.encode())),
            )
        } else {
            onUpdateSettings(
                settings.copy(
                    browseSortMode = new.mode.name,
                    browseSortAscending = new.ascending,
                ),
            )
        }
    }
    var fileFilter by remember { mutableStateOf(FileFilter.All) }
    // Predictive back (v0.12.2 verdict #2): inside a folder, the
    // back gesture pops one level (with the gesture's scale on the
    // page) instead of leaving the picker entirely. At the root the
    // handler disables and the picker's own page handler takes over.
    var backScale by remember { mutableFloatStateOf(1f) }
    PredictiveBackHandler(enabled = pathStack.isNotEmpty()) { progress ->
        try {
            progress.collect { event -> backScale = 1f - event.progress * 0.08f }
            pathStack = pathStack.dropLast(1)
            backScale = 1f
        } catch (e: kotlinx.coroutines.CancellationException) {
            backScale = 1f
            throw e
        }
    }
    LaunchedEffect(currentPath) {
        query = ""
        entries = if (currentPath == null) {
            storageRoots()
        } else {
            listBrowserFolder(currentPath)
        }
    }
    Column(
        modifier = Modifier.scale(backScale),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // Breadcrumb path bar: tap a crumb to jump back up.
        Row(
            Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TextButton(onClick = { pathStack = emptyList() }) {
                Text(strings.storage)
            }
            pathStack.forEachIndexed { index, path ->
                Text("/", color = MaterialTheme.colorScheme.onSurfaceVariant)
                TextButton(onClick = { pathStack = pathStack.take(index + 1) }) {
                    Text(path.substringAfterLast('/').ifEmpty { path })
                }
            }
        }
        Row(verticalAlignment = Alignment.Bottom) {
            SearchBar(
                inputField = {
                    SearchBarDefaults.InputField(
                        query = query,
                        onQueryChange = { query = it },
                        onSearch = {},
                        expanded = false,
                        onExpandedChange = {},
                        placeholder = { Text(strings.searchThisFolder) },
                        leadingIcon = {
                            Icon(
                                MaterialSymbols.Outlined.Search,
                                contentDescription = null,
                            )
                        },
                        trailingIcon = {
                            if (query.isNotEmpty()) {
                                LsexIconButton(onClick = { query = "" }) {
                                    Icon(
                                        MaterialSymbols.Outlined.Close,
                                        contentDescription = strings.clear,
                                    )
                                }
                            }
                        },
                    )
                },
                expanded = false,
                onExpandedChange = {},
                // Header owns the status-bar inset already (see AppsBrowser).
                windowInsets = WindowInsets(0, 0, 0, 0),
                modifier = Modifier.weight(1f),
            ) {}
            // The collapsed SearchBar's layout box is taller than its visible
            // pill: the library reserves 8dp above the 56dp field, so centring
            // against the box floats the buttons 4dp high. The pill sits flush
            // with the box bottom, so align a field-height container to the
            // bottom and centre the buttons inside it instead.
            Row(
                modifier = Modifier.height(SearchBarDefaults.InputFieldHeight),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FilterMenuButton(
                    options = FileFilter.entries.map { it.name },
                    selectedIndex = FileFilter.entries.indexOf(fileFilter),
                ) { fileFilter = FileFilter.entries[it] }
                SortMenuButton(
                    state = sortState,
                    onState = ::applySort,
                    onlyThisFolder = if (currentPath != null) onlyThisFolder else null,
                    onOnlyThisFolder = if (currentPath != null) {
                        { checked ->
                            if (currentPath != null) {
                                onUpdateSettings(
                                    if (checked) {
                                        settings.copy(
                                            folderSorts = settings.folderSorts +
                                                (currentPath to sortState.encode()),
                                        )
                                    } else {
                                        settings.copy(
                                            folderSorts = settings.folderSorts - currentPath,
                                        )
                                    },
                                )
                            }
                        }
                    } else {
                        null
                    },
                )
            }
        }
        val loaded = entries
        when {
            loaded == null -> Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                ContainedLoadingIndicator()
            }
            loaded.isEmpty() -> Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(strings.folderEmpty,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            else -> {
                val visible = loaded
                    .filter {
                        (query.isBlank() ||
                            it.name.contains(query, ignoreCase = true)) &&
                            fileFilter.matches(it)
                    }
                    .let { filtered ->
                        filtered.filter { it.isFolder }.sortedForBrowse(sortState) +
                            filtered.filter { !it.isFolder }.sortedForBrowse(sortState)
                    }
                LazyColumn(
                    verticalArrangement =
                        Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    itemsIndexed(
                        visible,
                        key = { _, item -> item.id },
                    ) { index, item ->
                        val fileChecked = "file:${item.handle}" in stagedIds
                        val folderChecked = item.id in stagedIds
                        val checked = if (item.isFolder) folderChecked else fileChecked
                        // Same as the media lists: a checked row rounds out
                        // to a standalone 36dp tile instead of keeping the
                        // group's seam corners.
                        val resting = if (checked) {
                            RoundedCornerShape(LsexCornerCard)
                        } else {
                            historyTileShape(index, visible.size)
                        }
                        val supporting = if (item.isFolder) {
                            // itemCount is -1 when unknown (storage
                            // roots) — v0.6.0 printed it literally.
                            if (item.itemCount >= 0) {
                                strings.itemsCount.fill(item.itemCount)
                            } else {
                                "Folder"
                            }
                        } else {
                            listOf(
                                formatSize(item.size),
                                formatDate(item.dateMillis),
                            ).filter { it.isNotEmpty() }.joinToString(" · ")
                        }
                        LsexListTile(
                            headline = item.name,
                            supporting = supporting,
                            index = index,
                            count = visible.size,
                            selected = checked,
                            shapesOverride = minusRowShapes(resting = resting),
                            leading = {
                                // Selected rows paint tertiaryContainer, so the
                                // glyph switches to its content colour instead
                                // of keeping the accent tint (DESIGN_SPEC §2.4).
                                val leadingTint = if (checked) {
                                    MaterialTheme.colorScheme.onTertiaryContainer
                                } else {
                                    MaterialTheme.colorScheme.tertiary
                                }
                                if (item.isFolder) {
                                    Icon(
                                        MaterialSymbols.Outlined.Folder,
                                        contentDescription = null,
                                        tint = leadingTint,
                                        modifier = Modifier.size(40.dp).padding(6.dp),
                                    )
                                } else if (
                                    item.name.endsWith(".apk", ignoreCase = true)
                                ) {
                                    // Ernest (point 12): APK files carry
                                    // the apk_document glyph.
                                    Icon(
                                        MaterialSymbols.Outlined.Apk_document,
                                        contentDescription = null,
                                        tint = leadingTint,
                                        modifier = Modifier.size(40.dp).padding(6.dp),
                                    )
                                } else {
                                    BrowserThumbnail(
                                        item,
                                        Modifier.size(40.dp)
                                            .clip(RoundedCornerShape(ThumbnailCorner)),
                                    )
                                }
                            },
                            trailing = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    if (currentPath != null || !item.isFolder) {
                                        LsexCheckbox(
                                            checked = checked,
                                            onCheckedChange = {
                                                if (item.isFolder) {
                                                    onToggleFolder(item)
                                                } else {
                                                    onToggleFile(item)
                                                }
                                            },
                                            // Only a file's checkbox ends
                                            // the row; a nested folder has
                                            // the chevron after it, so it
                                            // keeps the standard slot.
                                            modifier = if (item.isFolder) {
                                                Modifier
                                            } else {
                                                Modifier.offset(x = LsexCheckboxEndShift)
                                            },
                                        )
                                    }
                                    if (item.isFolder) {
                                        Icon(
                                            MaterialSymbols.Outlined.Chevron_right,
                                            contentDescription = null,
                                            tint = if (checked) {
                                                MaterialTheme.colorScheme.onTertiaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                        )
                                    }
                                }
                            },
                            onClick = {
                                if (item.isFolder && currentPath == null) {
                                    pathStack = listOf(item.handle)
                                } else if (item.isFolder) {
                                    pathStack = pathStack + item.handle
                                } else {
                                    onToggleFile(item)
                                }
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GrantAccessCard(
    icon: ImageVector,
    title: String,
    body: String,
    actionLabel: String,
    onAction: () -> Unit,
    onRecheck: () -> Unit,
) {
    val strings = LocalStrings.current
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.size(44.dp),
        )
        Spacer(Modifier.height(12.dp))
        Text(title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(6.dp))
        Text(
            body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(14.dp))
        LsexButton(onClick = onAction) { Text(actionLabel) }
        TextButton(onClick = onRecheck) { Text(strings.recheck) }
    }
}

@Composable
private fun TextComposer(onStageText: (String) -> Unit) {
    val strings = LocalStrings.current
    var text by remember { mutableStateOf("") }
    val clipboard = rememberClipboardText()
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text(strings.writeMessage) },
            minLines = 4,
            modifier = Modifier.fillMaxWidth(),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            LsexOutlinedButton(
                onClick = { clipboard()?.let { text = it } },
                modifier = Modifier.weight(1f),
            ) {
                Icon(MaterialSymbols.Outlined.Content_paste, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(strings.paste)
            }
            LsexButton(
                onClick = {
                    onStageText(text)
                    text = ""
                },
                enabled = text.isNotBlank(),
                modifier = Modifier.weight(1f),
            ) {
                Icon(MaterialSymbols.Outlined.Add, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(strings.addText)
            }
        }
    }
}

// ── Staged item cards: swipe-to-reveal actions (official list guidance) ────

@OptIn(
    androidx.compose.foundation.ExperimentalFoundationApi::class,
    ExperimentalMaterial3ExpressiveApi::class,
)
@Composable
private fun StagedItemCard(
    item: StagedItem,
    index: Int,
    count: Int,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDiscard: () -> Unit,
    hintSwipe: Boolean = false,
) {
    if (!prefersSwipeActions()) {
        // Desktop (pointer): actions stay visible.
        StagedItemRow(
            item = item,
            index = index,
            count = count,
            onEdit = onEdit,
            onDiscard = onDiscard,
            showActions = true,
        )
        return
    }
    // Touch: Edit / Discard hide behind a left swipe and stay revealed
    // (MD3 list guidance: primary action at the very end, and a second
    // access path — a long press opens the editor directly).
    //
    // v0.8.0 crash fix: v0.6.0 created the state WITHOUT anchors and set
    // them later in a LaunchedEffect, then read requireOffset() during
    // the first layout — which throws before anchors exist, i.e. the
    // app crashed the moment the first file was selected. Anchors are
    // now supplied in the constructor and the offset read is NaN-safe.
    val density = LocalDensity.current
    val actionCount = if (item is StagedItem.FolderItem) 1 else 3
    // Same measured geometry as HistoryRow (UDYAT's list fix).
    var itemHeightPx by remember { mutableStateOf(0) }
    var revealWidthPx by remember { mutableStateOf(0f) }
    val revealPx = with(density) { (actionCount * 50).dp.toPx() }
    val state = remember {
        AnchoredDraggableState(
            initialValue = 0,
            anchors = DraggableAnchors {
                0 at 0f
                1 at -revealPx
            },
        )
    }
    LaunchedEffect(revealWidthPx) {
        if (revealWidthPx > 0f) {
            state.updateAnchors(DraggableAnchors {
                0 at 0f
                1 at -(revealWidthPx + with(density) { 2.dp.toPx() })
            })
        }
    }
    if (hintSwipe) {
        // First-run tour: the row peeks its actions open and shut
        // until the user double-taps the placeholder away.
        LaunchedEffect(Unit) {
            while (true) {
                delay(900)
                state.animateTo(1, tween(550))
                delay(1200)
                state.animateTo(0, tween(550))
                delay(600)
            }
        }
    }
    val scope = rememberCoroutineScope()
    Box(
        Modifier
            .fillMaxWidth()
            .clip(lsexSegmentedShapes(index, count).shape),
    ) {
        Box(Modifier.matchParentSize(), contentAlignment = Alignment.CenterEnd) {
            Row(
                Modifier
                    .then(
                        if (itemHeightPx > 0) {
                            Modifier.height(with(density) { itemHeightPx.toDp() })
                        } else {
                            Modifier
                        },
                    )
                    .onSizeChanged { revealWidthPx = it.width.toFloat() },
                horizontalArrangement = Arrangement.spacedBy(3.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
            if (item !is StagedItem.FolderItem) {
                // Open — the door glyph from the mockup (v0.11.0: this
                // is its own action again, distinct from Edit).
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.tertiaryContainer,
                    content = MaterialTheme.colorScheme.onTertiaryContainer,
                    icon = MaterialSymbols.Outlined.Logout,
                    description = "Open",
                ) {
                    scope.launch { state.snapTo(0) }
                    onOpen()
                }
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.tertiaryContainer,
                    content = MaterialTheme.colorScheme.onTertiaryContainer,
                    icon = MaterialSymbols.Outlined.Edit,
                    description = "Rename / edit",
                ) {
                    scope.launch { state.snapTo(0) }
                    onEdit()
                }
            }
            SwipeActionButton(
                container = MaterialTheme.colorScheme.error,
                content = MaterialTheme.colorScheme.onError,
                icon = MaterialSymbols.Outlined.Close,
                description = "Discard",
            ) { onDiscard() }
            }
        }
        StagedItemRow(
            item = item,
            index = index,
            count = count,
            onEdit = onEdit,
            onDiscard = onDiscard,
            showActions = false,
            modifier = Modifier
                .fillMaxWidth()
                .onSizeChanged { itemHeightPx = it.height }
                .offset {
                    val off = state.offset
                    IntOffset(if (off.isNaN()) 0 else off.roundToInt(), 0)
                }
                .anchoredDraggable(state, Orientation.Horizontal),
            onClick = {
                if (state.currentValue == 1) {
                    scope.launch { state.snapTo(0) }
                }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun StagedItemRow(
    item: StagedItem,
    index: Int,
    count: Int,
    onEdit: () -> Unit,
    onDiscard: () -> Unit,
    showActions: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val strings = LocalStrings.current
    LsexSegmentedItem(
        index = index,
        count = count,
        modifier = modifier,
        onClick = onClick,
        leading = {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        when (item) {
                            is StagedItem.FileItem ->
                                if (item.file.name.endsWith(".apk", ignoreCase = true)) {
                                    MaterialSymbols.Outlined.Apk_document
                                } else {
                                    MaterialSymbols.Outlined.Attach_file
                                }
                            is StagedItem.FolderItem -> MaterialSymbols.Outlined.Folder
                            is StagedItem.TextItem -> MaterialSymbols.Outlined.Chat
                        },
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        },
        supporting = {
            Text(
                when (item) {
                    is StagedItem.FileItem -> formatSize(item.file.size)
                    is StagedItem.FolderItem ->
                        if (item.folder.itemCount >= 0) {
                            strings.folderItems.fill(item.folder.itemCount)
                        } else {
                            "Folder"
                        }
                    is StagedItem.TextItem ->
                        "Text · ${formatSize(item.text.encodeToByteArray().size.toLong())}"
                },
            )
        },
        trailing = if (showActions) {
            {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (item !is StagedItem.FolderItem) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        ) {
                            LsexIconButton(
                                onClick = onEdit,
                                modifier = Modifier.size(38.dp),
                            ) {
                                Icon(
                                    MaterialSymbols.Outlined.Edit,
                                    contentDescription = strings.renameEdit,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                        Spacer(Modifier.width(6.dp))
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    ) {
                        LsexIconButton(
                            onClick = onDiscard,
                            modifier = Modifier.size(38.dp),
                        ) {
                            Icon(
                                MaterialSymbols.Outlined.Close,
                                contentDescription = strings.discard,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }
            }
        } else {
            null
        },
    ) {
        Text(
            when (item) {
                is StagedItem.FileItem -> item.file.displayPath ?: item.file.name
                is StagedItem.FolderItem -> item.folder.name
                is StagedItem.TextItem -> item.text
            },
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun StagedEditDialog(
    title: String,
    initial: String,
    multiline: Boolean = false,
    onDismiss: () -> Unit,
    onSave: (String) -> Unit,
) {
    val strings = LocalStrings.current
    var text by remember { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                singleLine = !multiline,
                minLines = if (multiline) 3 else 1,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        confirmButton = {
            LsexButton(
                onClick = { onSave(text) },
                enabled = text.isNotBlank(),
            ) { Text(strings.save) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}
/**
 * Where a device card sits in the Nearby-devices list. A device card is
 * NEVER fully pill-shaped — it is a multi-line card (avatar row + chips),
 * so a pill radius would be twice the height it needs and read as a
 * runaway corner (Ernest, 2026-12-02: "选中态圆角过大了"). Selection is
 * therefore a COLOR change on every position, and the card keeps the
 * app's one surface corner [LsexCornerCard] — the Group* positions are
 * segments of the JOINED multi-device group (Ernest, 2026-11-19: same
 * 2dp-seam grouping as the Settings lists), so they use the seam
 * geometry instead.
 */
private enum class DeviceGroupPosition {
    Standalone,
    GroupFirst,
    GroupMiddle,
    GroupLast,
}

/**
 * Device row, Ernest's mockup anatomy: unselected = pale card with a
 * primary avatar circle; selected = the whole card turns saturated
 * (background color AND content color change — no check icon, no shape
 * morph: the card keeps the 36dp surface corner), with a plain
 * platform / IP / port info line and info / favorite actions.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun DeviceCard(
    device: DiscoveredDevice,
    isSelected: Boolean,
    isFavorite: Boolean,
    position: DeviceGroupPosition,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    onInfo: () -> Unit,
    /** Live transfer progress with this device (0..1), null when idle. */
    transferFraction: Float? = null,
) {
    val strings = LocalStrings.current
    val scheme = MaterialTheme.colorScheme
    // ONE 0..1 progress drives EVERY selected-state color — container,
    // content, subdued, chips and the avatar — so no property can end up
    // on the wrong side of the transition. The previous per-property
    // `animateValueAsState` (compose 1.13.0-alpha01) never updates after
    // its first composition: the card's container froze on the unselected
    // color while the content snapped to the selected palette — onTertiary
    // on surfaceContainer, i.e. the "selected but unselected colors" mess.
    // Shape is not animated: the card always keeps its resting corner.
    val selectedProgress by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0f,
        animationSpec = tween(250),
        label = "deviceSelect",
    )
    val shape = when (position) {
        // The card's corner never changes on selection: it is a single-line
        // capsule at 36dp (half its 72dp height), and the app has exactly
        // ONE surface corner. Selection is carried by the color lerp below.
        // (The old 36 → 50dp "pill" morph made the selected card visibly
        // rounder than the unselected ones beside it — Ernest,
        // 2026-12-02.)
        DeviceGroupPosition.Standalone -> RoundedCornerShape(LsexCornerCard)
        DeviceGroupPosition.GroupFirst -> minusSegmentShape(first = true, last = false)
        DeviceGroupPosition.GroupMiddle -> minusSegmentShape(first = false, last = false)
        DeviceGroupPosition.GroupLast -> minusSegmentShape(first = false, last = true)
    }
    val container = lerp(scheme.surfaceContainer, scheme.tertiary, selectedProgress)
    val content = lerp(scheme.onSurface, scheme.onTertiary, selectedProgress)
    val subdued = lerp(
        scheme.onSurfaceVariant,
        scheme.onTertiary,
        selectedProgress,
    )
    // Ernest's mockup, measured from his Share design (2026-11-13):
    // NO progress fill inside the card. The solid bar floats a few
    // px BEHIND/BELOW the card — not stuck to it (a real gap) — and
    // its ends line up with the END OF THE CARD'S BOTTOM CURVE on
    // each side: inset = the card's corner radius.
    Column(Modifier.fillMaxWidth()) {
        Card(
            onClick = onClick,
            colors = CardDefaults.cardColors(containerColor = container, contentColor = content),
            shape = shape,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column {
        Row(
            // The avatar is 56dp and the card's big corner is 36dp, so the
            // concentric inset is `corner − diameter/2 = 36 − 28 = 8dp`
            // (the SAME rule the Settings rows use: MinusLeadingChipInset
            // = 36 − 40/2). With that inset on BOTH axes the avatar's
            // circle shares the corner arc's center exactly (36, 36 from
            // the card's top-left). The row measures 56 + 8 + 8 = 72dp,
            // exactly 2 × the 36dp corner, so a standalone row's ends are
            // true capsule caps.
            Modifier.padding(
                start = DeviceCardAvatarInset,
                end = 12.dp,
                top = DeviceCardAvatarInset,
                bottom = DeviceCardAvatarInset,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = CircleShape,
                color = lerp(scheme.tertiary, scheme.onTertiary, selectedProgress),
                modifier = Modifier.size(56.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        // A peer's custom avatar (LSEx-only field) wins
                        // over the generic type glyph.
                        avatarIcon(device.avatar)
                            ?: deviceIcon(device.info.deviceType),
                        contentDescription = null,
                        tint = lerp(scheme.onTertiary, scheme.tertiary, selectedProgress),
                        modifier = Modifier.size(28.dp),
                    )
                }
            }
            Spacer(Modifier.width(DeviceCardAvatarGap))
            Column(Modifier.weight(1f)) {
                Text(
                    device.info.alias,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                // Model, IP and port as one plain supporting line, like the
                // Settings device card. The chips added a second text line
                // plus a row of pill outlines, which made the card taller
                // than the capsule it is supposed to be.
                Text(
                    buildList {
                        add(
                            device.info.deviceModel
                                ?: deviceTypeLabel(device.info.deviceType, strings)
                                ?: strings.deviceFallback,
                        )
                        add(device.ip)
                        add(strings.portChip.fill(device.info.port))
                    }.joinToString(" · "),
                    style = MaterialTheme.typography.bodySmall,
                    color = subdued,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            LsexIconButton(onClick = onInfo) {
                Icon(
                    MaterialSymbols.Outlined.Info,
                    contentDescription = strings.deviceInfo,
                    tint = subdued,
                )
            }
            LsexIconButton(onClick = onToggleFavorite) {
                Icon(
                    if (isFavorite) MaterialSymbols.OutlinedFilled.Star else MaterialSymbols.Outlined.Star,
                    contentDescription = strings.favorite,
                    tint = if (isFavorite) {
                        lerp(scheme.tertiary, scheme.onTertiary, selectedProgress)
                    } else {
                        subdued
                    },
                )
            }
        }
            }
        }
        if (transferFraction != null) {
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { transferFraction.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        // The bar's ends follow the row's own bottom curve
                        // (36dp everywhere; a group row's seam corners, 4dp,
                        // are too small to line a floating bar up with).
                        horizontal = MinusGroupOuterCorner,
                    ),
                color = scheme.primary,
                trackColor = scheme.surfaceContainerHighest,
            )
        }
    }
}
/** Share-via-link panel (the "Web" content tab): URL, QR, file choice. */
@Composable
private fun WebSharePanel(
    controller: LocalSendController,
    settings: AppSettings,
    local: LocalDevice,
    localIp: String?,
) {
    val strings = LocalStrings.current
    val webShareFiles by controller.webShareFiles.collectAsState()
    val webSharePicker = rememberFilePickerLauncher { controller.setWebShareFiles(it) }
    var confirmClearWebShare by remember { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                MaterialSymbols.Outlined.Link,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
            )
            Spacer(Modifier.width(8.dp))
            Text(strings.shareViaLink, style = MaterialTheme.typography.titleSmall)
        }
        if (!settings.downloadApi) {
            Text(
                strings.serveFilesNote,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            LsexButton(
                onClick = { controller.updateSettings(settings.copy(downloadApi = true)) },
                modifier = Modifier.fillMaxWidth(),
            ) { Text(strings.turnOnWebSharing) }
        } else {
            val scheme = if (settings.https) "https" else "http"
            val url = "$scheme://${localIp ?: "this-device"}:${local.port}/"
            Text(strings.browsersCanOpen,
                style = MaterialTheme.typography.bodyMedium,
            )
            // The URL is the value of this panel — centre it on the QR
            // code's axis instead of leaving it flush to the card edge.
            Text(
                url,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                QrCode(url)
            }
            if (webShareFiles.isEmpty()) {
                Text(strings.noFilesSharedYet,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                webShareFiles.forEach { file ->
                    Text(
                        "• ${file.displayPath ?: file.name} · ${formatSize(file.size)}",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                LsexButton(onClick = { webSharePicker() }) { Text(strings.chooseFiles) }
                if (webShareFiles.isNotEmpty()) {
                    LsexOutlinedButton(
                        onClick = { confirmClearWebShare = true },
                    ) { Text(strings.clear) }
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(strings.autoAcceptWebUploads, style = MaterialTheme.typography.bodyLarge)
                    Text(strings.skipPromptWebUploads,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                Switch(
                    checked = settings.shareViaLinkAutoAccept,
                    onCheckedChange = {
                        controller.updateSettings(settings.copy(shareViaLinkAutoAccept = it))
                    },
                )
            }
            LsexOutlinedButton(
                onClick = { controller.updateSettings(settings.copy(downloadApi = false)) },
                modifier = Modifier.fillMaxWidth(),
            ) { Text(strings.turnWebSharingOff) }
        }
    }
    if (confirmClearWebShare) {
        LsexConfirmDialog(
            title = strings.clearWebShareTitle,
            text = strings.clearWebShareText,
            confirmLabel = strings.clear,
            onConfirm = {
                confirmClearWebShare = false
                controller.setWebShareFiles(emptyList())
            },
            onDismiss = { confirmClearWebShare = false },
        )
    }
}

// ── Settings (Android-Settings style, v0.5.0) ──────────────────────────────
// Grouped cards with slightly rounded corners, a colored-circle icon for
// every setting, dividers in the background color, generous spacing.
// Performance: this screen is a LazyColumn of independent items and does
// NOT collect the devices/outbox flows, so background transfer activity
// no longer recomposes it (the v0.4.0 "Skipped 52 frames" lag).

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SectionTitle(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelLargeEmphasized,
        color = MaterialTheme.colorScheme.tertiary,
    )
}

// ── Settings: Minus-faithful segmented lists ──────────────────────────────
//
// Copied from Minus's settings (Ernest's main MD3E reference): a group is
// a column of individual surfaceContainer tiles separated by 2dp gaps,
// position corners 36dp outer / 4dp inner, group headers in the
// emphasized label style in tertiary, a 40dp icon circle per row
// (surfaceContainerHighest + tertiary glyph; active swaps to
// onTertiaryContainer + tertiaryContainer), whole-row switch targets
// with a divider and a decorative switch, and selectable rows that light
// up in tertiaryContainer. Everything is scheme tokens, so monochrome
// stays legible by construction — no fixed hues anywhere.

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusGroupHeader(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelLargeEmphasized,
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(start = 4.dp, bottom = 10.dp),
    )
}

/**
 * One settings group: optional header + tiles spaced 2dp. Each row
 * receives its index, the row count, and its position shape.
 */
@Composable
private fun MinusGroup(
    title: String?,
    rows: List<@Composable (Int, Int, RoundedCornerShape) -> Unit>,
) {
    Column {
        if (title != null) MinusGroupHeader(title)
        Column(verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)) {
            rows.forEachIndexed { index, row ->
                row(index, rows.size, historyTileShape(index, rows.size))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusLeadingIcon(icon: ImageVector, active: Boolean) {
    val scheme = MaterialTheme.colorScheme
    // Float progress + lerp, not `animateValueAsState`: that API
    // (compose 1.13.0-alpha01) never leaves its first composition
    // value, which left settings icons stuck in whichever active
    // color they first rendered with.
    val activeProgress by animateFloatAsState(
        targetValue = if (active) 1f else 0f,
        animationSpec = tween(250),
        label = "minusIconActive",
    )
    val bg = lerp(scheme.surfaceContainerHighest, scheme.onTertiaryContainer, activeProgress)
    val fg = lerp(scheme.tertiary, scheme.tertiaryContainer, activeProgress)
    Surface(
        shape = CircleShape,
        color = bg,
        modifier = Modifier.size(MinusLeadingChipDiameter),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                icon,
                contentDescription = null,
                tint = fg,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

/**
 * The gap after the last row of a group.
 *
 * The upstream `minusGroupItems` rode the Settings list's 22dp group
 * gap as the last row's bottom padding (the list itself is
 * `spacedBy(0)`), so the same number closes every group here.
 */
private val MinusGroupGap = 22.dp

/**
 * The corner of a group's outer edge (first row's top, last row's bottom).
 *
 * [LsexCornerCard] = 36dp — the app's big corner. A group's end row is
 * 72dp tall (see [LsexRowMinHeight] = `2 × LsexCornerCard`), so 36dp is
 * exactly half the row height: the end rows read as CAPSULES, the two
 * rounded ends closing the row like a pill (Ernest, 2026-12-02: "两端正好
 * 是这个胶囊的形状"). The same number the standalone cards use, so a
 * group's outer edge and the card beside it are one scale.
 *
 * The seam INSIDE the group stays [MinusGroupInnerCorner] (4dp) — only the
 * outer ends are capsules.
 */
private val MinusGroupOuterCorner = LsexCornerCard

/** The corner where two segments of one group meet. */
private val MinusGroupInnerCorner = LsexCornerSeam

/** The circular chip a row's leading slot carries ([MinusLeadingIcon]). */
private val MinusLeadingChipDiameter = 40.dp

/**
 * The avatar→text gap in [DeviceCard].
 */
private val DeviceCardAvatarGap = 14.dp

/**
 * The leading inset that puts [DeviceCard]'s 56dp avatar CONCENTRIC with
 * the card's big corner.
 *
 * The same concentric rule the list rows use, at the card's scale:
 * `corner − diameter/2 = 36 − 28 = 8dp`. The avatar's circle center then
 * lands on the corner arc's center (36, 36 from the card's top-left) and
 * an even 8dp ring of card shows around it in the corner.
 */
private val DeviceCardAvatarInset = LsexCornerCard - 56.dp / 2

/**
 * The leading inset that puts the chip's circle CONCENTRIC with the row's
 * large corner.
 *
 * The row is a capsule: 72dp tall, rounding at [LsexCornerCard] = 36dp
 * (Ernest, 2026-12-02). A 36dp cap arc is centered 36dp in from the row's
 * edge AND 36dp down from the top — the row's half-height — so the 40dp
 * chip centers on exactly that point:
 *
 *     36 − 40/2 = 16dp of row background stays as a ring around the chip
 *
 * and the chip's circle is tangent to the cap arc from the inside
 * (chip radius 20 + inset 16 = 36 = the row's corner radius). A multi-line
 * row is taller than the cap, so there its chip keeps this X and centers
 * vertically.
 */
private val MinusLeadingChipInset = LsexCornerCard - MinusLeadingChipDiameter / 2

/**
 * A 40dp thumbnail in a row's leading slot — always a TRUE circle.
 *
 * Concentric with the row it sits in: the row rounds at [LsexCornerCard]
 * (36dp) and the leading slot sits at [MinusLeadingChipInset] (16dp) from
 * the edge, so the concentric corner is `36 − 16 = 20` — exactly the
 * radius of a 40dp thumbnail, i.e. a full circle whose centre (16 + 20)
 * lands on the row's arc centre (36, 36). Keep the thumbnail at
 * [MinusLeadingChipDiameter]: a 42dp box with the same 20dp corner would
 * come out 1dp short of round and read as a squircle. Written as the
 * formula rather than the number so it follows if either side moves.
 */
private val ThumbnailCorner = lsexInnerCorner(LsexCornerCard, MinusLeadingChipInset)

/**
 * Selected media-grid tile corner, concentric with its check badge.
 *
 * The badge is a circle of [MediaTileBadgeSize] inset [MediaTileBadgeInset]
 * from the tile's top-end corner, so its centre sits
 * `inset + size / 2` from that corner. A tile arc that shares the badge
 * circle's centre needs exactly that radius — 6 + 11 = 17dp — which is the
 * selected tile's four corners.
 */
private val MediaTileBadgeInset = 6.dp
private val MediaTileBadgeSize = 22.dp
private val MediaTileSelectedCorner = MediaTileBadgeInset + MediaTileBadgeSize / 2

/**
 * Content padding for a card whose bottom edge holds a Material button or
 * icon button — the case where the card's 36dp corner and the button's pill
 * corner have to share an arc center (Ernest, 2026-12-10, Receive →
 * "目标文件夹": the bottom-left pill did not follow the card's corner).
 *
 * Only the VISIBLE inset counts, and a Material button keeps a 48dp touch
 * target around its 40dp container: the library's `Surface` inflates the
 * layout by 4dp on every side and centres the visual. A card therefore
 * needs 4dp LESS vertical layout padding than horizontal for the eye to
 * read the same 16dp on every side:
 *
 *     visible inset = 12 (layout) + 4 (touch ring) = 16dp
 *
 * and `16 + 20` (the pill's radius) = 36 = [LsexCornerCard], so the nested
 * pill is concentric with the card's corner. With a plain 16dp all round
 * the bottom gap read 20dp while the side gap read 16dp — concentric on X
 * only.
 */
private val MinusCardButtonPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)

/**
 * The shape of ONE segment of a Minus group.
 *
 * A group is a stack of tiles: the tiles at the group's ends round at
 * [MinusGroupOuterCorner], every seam between two tiles stays at
 * [MinusGroupInnerCorner]. Everything that joins a group goes through
 * this function — repeated rows, the header of an expandable section
 * AND the panel that unfolds under it, which is simply the group's
 * next segment. That is the whole trick behind the accordion
 * geometry: while a panel is open its header is no longer the group's
 * last segment (its bottom edge is a seam, 4dp), and the panel takes
 * over the group's bottom corner when the header was the last row.
 */
private fun minusSegmentShape(first: Boolean, last: Boolean): RoundedCornerShape =
    RoundedCornerShape(
        topStart = if (first) MinusGroupOuterCorner else MinusGroupInnerCorner,
        topEnd = if (first) MinusGroupOuterCorner else MinusGroupInnerCorner,
        bottomStart = if (last) MinusGroupOuterCorner else MinusGroupInnerCorner,
        bottomEnd = if (last) MinusGroupOuterCorner else MinusGroupInnerCorner,
    )

/** The shape position [index] out of [count] takes in a group. */
private fun minusGroupShape(index: Int, count: Int): RoundedCornerShape =
    minusSegmentShape(first = index == 0, last = index == count - 1)

/**
 * [MinusGroup] flattened into the Settings LazyColumn (Ernest,
 * 2026-11-15: "slow while scrolling the settings"). A group used to
 * be ONE lazy item, so a whole group — up to ~15 rows — composed in
 * a single frame when it scrolled in. Here every row is its own
 * lazy item and composes individually. The spacing reproduces
* MinusGroup's exactly: the header keeps its own 10dp below it,
* rows sit 2dp apart (ListItemDefaults.SegmentedGap), and the list's
* 22dp group gap rides as the
 * last row's bottom padding (the Settings list is spacedBy(0)).
 */
private fun LazyListScope.minusGroupItems(
    title: String?,
    rows: List<@Composable (Int, Int, RoundedCornerShape) -> Unit>,
    keyPrefix: String,
) {
    if (title != null) {
        item(key = "$keyPrefix-header") { MinusGroupHeader(title) }
    }
    itemsIndexed(
        rows,
        key = { index, _ -> "$keyPrefix-$index" },
    ) { index, row ->
        Box(
            Modifier.padding(
                bottom = if (index == rows.lastIndex) MinusGroupGap else ListItemDefaults.SegmentedGap,
            ),
        ) {
            row(index, rows.size, historyTileShape(index, rows.size))
        }
    }
}

@Composable
private fun MinusTile(
    shape: RoundedCornerShape,
    content: @Composable () -> Unit,
) {
    Surface(
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        content()
    }
}

/**
 * Minus switch row: the WHOLE row is the switch target; when ON, the
 * tile fills with tertiaryContainer and its corners morph toward
 * extraLarge (36dp), and the icon circle goes active. The Switch itself
 * is decorative (no own change handler).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusSwitchRow(
    index: Int,
    count: Int,
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    // The group's position shape — the same geometry every other row
    // uses: 36dp at the group ends, 4dp in the middle. This row used
    // to compute its own (16dp) ends, one more corner scale on the page.
    // The ON state rounds the whole tile out to 36dp, folded into the
    // RESTING shape so [LsexSegmentedItem]'s corner animation morphs it
    // (the library's own `selectedShape` morph re-keys on the shapes
    // instance and would snap).
    val resting = if (checked) {
        RoundedCornerShape(LsexCornerCard)
    } else {
        historyTileShape(index, count)
    }
    LsexSegmentedItem(
        index = index,
        count = count,
        selected = checked,
        modifier = Modifier.fillMaxWidth(),
        shapesOverride = minusRowShapes(resting = resting),
        onClick = { onCheckedChange(!checked) },
        leading = {
            MinusLeadingIconSpaced(icon, checked)
        },
        supporting = subtitle?.let { text ->
            {
                Text(
                    text,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (checked) {
                        scheme.onTertiaryContainer
                    } else {
                        scheme.onSurfaceVariant
                    },
                )
            }
        },
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .height(32.dp)
                        .width(1.dp)
                        .background(scheme.outline.copy(alpha = 0.5f)),
                )
                Spacer(Modifier.width(12.dp))
                // Decorative: the whole row is the switch target.
                Switch(
                    checked = checked,
                    onCheckedChange = null,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = scheme.onTertiary,
                        checkedTrackColor = scheme.tertiary,
                        checkedBorderColor = scheme.tertiary,
                        checkedIconColor = scheme.onTertiary,
                    ),
                )
            }
        },
    ) {
        Text(title, style = MaterialTheme.typography.bodyMediumEmphasized)
    }
}

/**
 * The vertical-pill chevron (v0.10.0, Ernest's point 9 — demanded in
 * both projects). Where it belongs was settled by UDYAT's v1.3.3
 * list, which Ernest approved: the pill is the trailing of an
 * EXPANDABLE SECTION HEADER (expand_less / expand_more glyph), on a
 * segmented surfaceContainer tile group. Data rows carry a plain
 * chevron or their action icon — no pill. Researched honestly:
 * material3's only list composable is ListItem and it has no
 * pill-trailing variant — this component lives in the Material 3
 * Figma design kit, not the code library — so it is built here:
 * 30x42dp pill, fully rounded (percent 50), tertiaryContainer with
 * a 20dp glyph in onTertiaryContainer.
 */
@Composable
internal fun PillChevron(
    icon: androidx.compose.ui.graphics.vector.ImageVector =
        MaterialSymbols.Outlined.Chevron_right,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        // A pill, fully rounded: 50% of the shorter side. Not a fixed
        // dp radius — the old 28dp on a 30dp-wide surface was clamped
        // by the layout anyway, and said nothing about the shape.
        shape = RoundedCornerShape(percent = 50),
        color = scheme.tertiaryContainer,
        modifier = modifier.size(width = 30.dp, height = 42.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                icon,
                contentDescription = null,
                tint = scheme.onTertiaryContainer,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

/**
 * The segmented-list colours for every app list (material3 1.11's
 * segmentedColors() defaults the container to a near-transparent
 * tone, so it is pinned to the M3 segmented-list tokens:
 * surfaceContainer, tertiaryContainer when selected).
 *
 * EVERY selected content role must be pinned to onTertiaryContainer,
 * not just the headline (`selectedContentColor`): the library defaults
 * the leading / trailing / supporting / overline roles to
 * OnSecondaryContainer (its own selected container is
 * SecondaryContainer), so a row painted tertiaryContainer kept a grey
 * leading icon and subtitle while only the title followed the
 * selection (DESIGN_SPEC §2.4 / §3.2).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun lsexSegmentedColors(): ListItemColors {
    val scheme = MaterialTheme.colorScheme
    return ListItemDefaults.segmentedColors(
        containerColor = scheme.surfaceContainer,
        selectedContainerColor = scheme.tertiaryContainer,
        selectedContentColor = scheme.onTertiaryContainer,
        selectedLeadingContentColor = scheme.onTertiaryContainer,
        selectedTrailingContentColor = scheme.onTertiaryContainer,
        selectedSupportingContentColor = scheme.onTertiaryContainer,
        selectedOverlineContentColor = scheme.onTertiaryContainer,
    )
}

/**
 * The minimum height of a single-line list row, expressed as 2× the app's
 * big corner radius [LsexCornerCard] (36dp → 72dp).
 *
 * The library's own list item ships a fixed one-line container height
 * (`ListTokens.ItemOneLineContainerHeight` = 56dp) that is a hardcoded
 * constant — it has no relationship to any corner radius and would not
 * move if the corner tokens changed. Pinning the row to `2 ×
 * LsexCornerCard` ties the row's floor to the design's big-corner scale
 * (2026-11-21, user decision): the big radius is the app's primary
 * roundness, and a single-line row measuring its diameter keeps the rows
 * reading as generously round as the cards beside them.
 *
 * This is a MINIMUM (`heightIn`), not a fixed height: a row with a
 * subtitle or a wrapped headline grows past it naturally, exactly as the
 * library's two-/three-line rows do. It only overrides the library's
 * default one-line floor, which `InteractiveListItem` applies only when
 * the caller sets no height (`constraints.minHeight == 0`).
 *
 * The row's corner SHAPE follows the same number ([LsexCornerCard] =
 * 36dp via [lsexSegmentedShapes] / [minusRowShapes]), so a single-line row
 * is a true capsule: radius = height / 2 = 36dp, and the two rounded ends
 * close the row like a pill (Ernest, 2026-12-02). The leading chip is
 * concentric with that cap arc (see [MinusLeadingChipInset]).
 */
private val LsexRowMinHeight = LsexCornerCard * 2

/**
 * The list item's content padding. Zero vertical: the row heights come
 * from [LsexRowMinHeight] (72dp = 2 × the corner radius) exactly — the
 * default 10dp top/bottom here would ride on top of that height and push
 * a single-line row past the concentric geometry, while squashing the
 * 40dp chip into what's left.
 */
private val LsexRowEndInset = 16.dp

private val LsexRowContentPaddingWithLeading = PaddingValues(
    start = MinusLeadingChipInset,
    end = LsexRowEndInset,
)

/** Same, for rows with no leading slot: the text keeps the 16dp inset
 * (the chip's 16dp would hug the cap). */
private val LsexRowContentPaddingNoLeading = PaddingValues(
    start = 16.dp,
    end = LsexRowEndInset,
)

/**
 * Concentric trailing checkbox geometry for the media-picker rows.
 *
 * A 72dp row's 36dp corner has its arc centre at (36, 36) from the top-end
 * corner. The 48dp touch target already ends [LsexRowEndInset] inside the
 * row, so its centre sits at 16 + 24 = 40dp — 4dp past the arc centre.
 * Sliding the cell 4dp towards the edge ([LsexCheckboxEndShift]) puts the
 * 20dp visual box's centre exactly on (36, 36); its visible edge is then
 * 12 + (48 - 20) / 2 = 26dp from the row edge, so the concentric corner is
 * `lsexInnerCorner(36, 26)` = 10dp — half the box, i.e. a circle, matching
 * the grid's round check badge instead of M3's 2dp square.
 */
private val LsexCheckboxCellSize = 48.dp
private val LsexCheckboxVisualSize = 20.dp
private val LsexCheckboxEndShift =
    LsexRowEndInset - (LsexCornerCard - LsexCheckboxCellSize / 2)
private val LsexCheckboxCorner = lsexInnerCorner(
    LsexCornerCard,
    LsexRowEndInset - LsexCheckboxEndShift +
        (LsexCheckboxCellSize - LsexCheckboxVisualSize) / 2,
)

/**
 * The Minus leading icon, with the gap to the title restored to the
 * upstream 16dp.
 *
 * The library's list item spaces the leading content 12dp from the
 * title (`ListTokens.ItemBetweenSpace`); the hand-written upstream row
 * used a 16dp spacer. Without this compensation the whole text block
 * of a Minus row sits 4dp further left than upstream.
 */
@Composable
private fun MinusLeadingIconSpaced(icon: ImageVector, active: Boolean) {
    Box(Modifier.padding(end = 4.dp)) {
        MinusLeadingIcon(icon, active)
    }
}

/**
 * THE list row of this app: the official Material 3 Expressive
 * [SegmentedListItem] — the component behind the Android Settings
 * expressive lists and the Figma kit's segmented list (it was
 * internal-only in material3 1.10.0-alpha05, which is why earlier
 * passes missed it; it is public since material3 1.11.0-alpha07).
 * Position in the group comes from [index]/[count] via
 * [ListItemDefaults.segmentedShapes]; groups space their rows by
 * [ListItemDefaults.SegmentedGap]. The vertical pill belongs in the
 * trailing slot of expandable section headers (PillChevron).
 */

/**
 * The shapes [LsexSegmentedItem] actually draws with.
 *
 * One group geometry for the whole app — [historyTileShape]: the
 * group's first row rounds at the top (36dp), the rows in between keep
 * the small corner (4dp), the last row rounds at the bottom, and a
 * lone item is 36dp all round. The library's own `segmentedShapes()`
 * rounds the ends at `shapes.large` too, but it leaves a single-item
 * group at CornerExtraSmall (4dp) on every corner — so a collapsed
 * section header rendered almost square (Ernest's v0.10.0 verdict).
 * The Minus geometry fixes that, and it is the same one the
 * hand-written Minus groups already used.
 *
 * The PRESSED state keeps a roomier corner instead of being pinned to
 * the resting shape: that difference is what produces the MD3
 * Expressive press morph. The library's own list item goes from
 * CornerExtraSmall (4dp) at rest to CornerLarge (16dp) while held
 * down (`ListTokens.ItemContainerExpressiveShape` ->
 * `ListTokens.ItemPressedContainerExpressiveShape`) — the corners
 * round OUT under the finger, they do not tighten. Pinning
 * `pressedShape` to the same value as `shape` (as an earlier pass
 * did) silently disabled the morph — the row then only rippled.
 *
 * The morph only animates when every shape in the set belongs to one
 * family (see `ListItemShapes.shapeForInteraction` in material3
 * 1.11.0-alpha07): a `RoundedCornerShape` resting shape can be
 * interpolated against a `RoundedCornerShape` pressed shape, but not
 * against the theme's `CornerBasedShape`. The corners are therefore
 * spelled in dp here.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun lsexSegmentedShapes(index: Int, count: Int): ListItemShapes {
    // The SAME group geometry the Minus groups use
    // ([historyTileShape]): the group's first row rounds at the top
    // (36dp), the rows in between keep the small 4dp corner, the last
    // row rounds at the bottom.
    //
    // The library's own `segmentedShapes` would give 16dp here while
    // the Minus groups give 36dp — two scales for the same visual
    // job, which is what made the page look assembled from two
    // different apps. One scale now: the Minus one, because that is
    // the app's own drawing.
    val resting = historyTileShape(index, count)
    // The pressed state rounds out further, matching the library's
    // own motion (resting corner -> a roomier corner under the
    // finger). Every shape in the set is a `RoundedCornerShape`, so
    // the library interpolates the corner radii.
    val pressed = RoundedCornerShape(LsexCornerCard)
    return ListItemDefaults.shapes(
        shape = resting,
        selectedShape = resting,
        pressedShape = pressed,
        focusedShape = resting,
        hoveredShape = resting,
        draggedShape = resting,
    )
}

/**
 * Animates a segmented row's RESTING and SELECTED corner radii while its
 * place in the group changes.
 *
 * Expanding the History section, opening a picker, or a history entry
 * appearing changes `index`/`count` while the row is already on screen:
 * a lone segment (36dp all round) becomes the group's first/last segment
 * (36dp outside, 4dp at the seam). Material's M3E `SegmentedListItem`
 * DOES morph its shape, but only across its INTERACTION states and only
 * while the `ListItemShapes` instance stays the same — `shapeForInteraction`
 * wraps its morph in `key(shapes)`, and the set is rebuilt on every
 * recomposition here, so a group-position change re-created the morph at
 * the new shape and snapped. The corners are therefore animated here, on
 * the same fast-spatial spring the library uses for its own morph
 * ([bouncyDpSpring] mirrors `MotionSchemeKeyTokens.FastSpatial`).
 *
 * `pressedShape` is left untouched: it only changes with the interaction
 * state (not with `index`/`count`), so the library's own press morph keeps
 * running while this animation is idle.
 */
@Composable
private fun animatedSegmentShapes(target: ListItemShapes): ListItemShapes =
    target.copy(
        shape = animatedSegmentCorner(target.shape),
        selectedShape = animatedSegmentCorner(target.selectedShape),
    )

@Composable
private fun animatedSegmentCorner(target: Shape): Shape {
    // Only same-family rounded corners can be interpolated (the same
    // restriction the library's own morph has); anything else is drawn
    // as given.
    if (target !is RoundedCornerShape) return target
    // foundation 1.13 exposes RoundedCornerShape's corners as
    // `CornerSize`, not `Dp` (it used to be `Dp`). Every shape this
    // animates is dp-built (see [minusSegmentShape]), so resolve each
    // corner back to dp at a unit size + the real density — that
    // recovers the exact dp the shape was built with and lets
    // `animateDpAsState` (which still speaks dp) drive the spring.
    val density = LocalDensity.current
    fun cornerDp(corner: CornerSize): Dp {
        val px = corner.toPx(Size(1f, 1f), density)
        return with(density) { px.toDp() }
    }
    val spec = bouncyDpSpring()
    val topStart by animateDpAsState(cornerDp(target.topStart), spec, label = "segmentCornerTopStart")
    val topEnd by animateDpAsState(cornerDp(target.topEnd), spec, label = "segmentCornerTopEnd")
    val bottomStart by animateDpAsState(cornerDp(target.bottomStart), spec, label = "segmentCornerBottomStart")
    val bottomEnd by animateDpAsState(cornerDp(target.bottomEnd), spec, label = "segmentCornerBottomEnd")
    return RoundedCornerShape(
        topStart = topStart,
        topEnd = topEnd,
        bottomStart = bottomStart,
        bottomEnd = bottomEnd,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun LsexSegmentedItem(
    index: Int,
    count: Int,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    // Null = a STATIC (non-interactive) row: renders through
    // SegmentedListItem's no-interaction overload so it keeps the same
    // concentric geometry as its clickable neighbours — token
    // contentPadding, the 16dp leading-chip inset, the CenterVertically
    // row height, and the group-position `shapes` — but with no ripple
    // or press morph. This is what the settings static rows (Appearance
    // header, Quick-share tile) were missing: as bare `Surface` tiles
    // their padding/chip/height never matched the clickable rows.
    onClick: (() -> Unit)? = null,
    leading: @Composable (() -> Unit)? = null,
    supporting: @Composable (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null,
    // Lets a caller pin the resting geometry (e.g. a Minus group
    // position shape) while keeping the library's press shape so the
    // MD3 Expressive press morph still runs.
    shapesOverride: ListItemShapes? = null,
    content: @Composable () -> Unit,
) {
    // The shared Minus geometry: group-position resting shape, the
    // library's press morph, segmented colours, and the concentric
    // leading-chip content padding. Both the interactive and the static
    // path below feed these in, so a static row is pixel-identical to a
    // clickable one minus the interaction. The resting/selected corners
    // are animated so a group-position change morphs instead of snapping
    // (see [animatedSegmentShapes]).
    val shapes = animatedSegmentShapes(
        shapesOverride ?: lsexSegmentedShapes(index, count),
    )
    val colors = lsexSegmentedColors()
    // The library's default (`ListItemDefaults.verticalAlignment()`) is
    // only CenterVertically while the row is SHORT — past
    // `InteractiveListVerticalAlignmentBreakpoint` it flips to Top, so
    // a wrapped two-line subtitle pushes the text down and the leading
    // icon floats high of the text block's center. The Minus look pins
    // icon + text + trailing to one centered group at any row height.
    val alignment = Alignment.CenterVertically
    // Concentric leading chip + token-exact row heights; rows without
    // a leading slot keep the text at the standard 16dp inset.
    val padding =
        if (leading == null) {
            LsexRowContentPaddingNoLeading
        } else {
            LsexRowContentPaddingWithLeading
        }
    // Pin the row's MINIMUM height to 2× the list corner radius (see
    // [LsexRowMinHeight]) so the concentric geometry — leading cap arc
    // spanning the full row height, chip landing on the arc's center — is
    // bound to the corner token rather than left to the library's
    // hardcoded one-line constant. `heightIn` sets constraints.minHeight
    // ≠ 0, which is exactly what makes InteractiveListItem override its
    // own default one-line floor. Rows with a subtitle/wrapped headline
    // still grow past it. Applied after `modifier` so a caller can still
    // tighten (never loosen) the height.
    val rowModifier = modifier.heightIn(min = LsexRowMinHeight)
    if (onClick == null) {
        // Non-interactive overload: same Surface/measure/shape machinery
        // as the clickable rows, `onClick = null` so no ripple or press
        // morph. This is what keeps a STATIC row concentric with its
        // neighbours instead of drifting as a hand-padded tile.
        SegmentedListItem(
            shapes = shapes,
            modifier = rowModifier,
            verticalAlignment = alignment,
            colors = colors,
            contentPadding = padding,
            leadingContent = leading,
            supportingContent = supporting,
            trailingContent = trailing,
            content = content,
        )
    } else {
        SegmentedListItem(
            selected = selected,
            onClick = onClick,
            modifier = rowModifier,
            shapes = shapes,
            colors = colors,
            verticalAlignment = alignment,
            contentPadding = padding,
            leadingContent = leading,
            supportingContent = supporting,
            trailingContent = trailing,
            content = content,
        )
    }
}

/**
 * Round trailing checkbox concentric with the row's 36dp corner arc.
 * Use inside a selected-aware media-picker row together with
 * `Modifier.offset(x = LsexCheckboxEndShift)` on the trailing slot.
 */
@Composable
internal fun LsexCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(LsexCheckboxCorner)
    Box(
        modifier = modifier
            .size(LsexCheckboxCellSize)
            .clip(CircleShape)
            .toggleable(
                value = checked,
                role = Role.Checkbox,
                onValueChange = onCheckedChange,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(LsexCheckboxVisualSize)
                .clip(shape)
                .then(
                    if (checked) {
                        Modifier.background(scheme.tertiary)
                    } else {
                        Modifier.border(2.dp, scheme.onSurfaceVariant, shape)
                    },
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) {
                Icon(
                    MaterialSymbols.Outlined.Check,
                    contentDescription = null,
                    tint = scheme.onTertiary,
                    modifier = Modifier.fillMaxSize().padding(3.dp),
                )
            }
        }
    }
}

/**
 * Text-slot convenience over [LsexSegmentedItem] for the browse
 * lists: headline + optional supporting text.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun LsexListTile(
    headline: String,
    modifier: Modifier = Modifier,
    supporting: String? = null,
    index: Int = 0,
    count: Int = 1,
    selected: Boolean = false,
    shapesOverride: ListItemShapes? = null,
    leading: @Composable (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    LsexSegmentedItem(
        index = index,
        count = count,
        modifier = modifier,
        selected = selected,
        shapesOverride = shapesOverride,
        onClick = onClick,
        leading = leading,
        supporting = supporting?.let { text -> { Text(text) } },
        trailing = trailing,
    ) {
        Text(headline, maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}

/**
 * The list-item shapes for a Minus row.
 *
 * The resting geometry comes from the caller (the group's position
 * shape). The pressed geometry is where the MD3 Expressive press
 * morph travels to: the corners round OUT, the same direction the
 * library's own list item travels (resting CornerExtraSmall ->
 * pressed CornerLarge, see `ListTokens.ItemContainerExpressiveShape`
 * -> `ItemPressedContainerExpressiveShape`).
 *
 * Every shape in the set must be a `RoundedCornerShape` — the
 * library only interpolates between corner radii when the whole set
 * belongs to one family (`ListItemShapes.shapeForInteraction`).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun minusRowShapes(resting: RoundedCornerShape): ListItemShapes {
    // The rows sit at 36dp (group ends) or 4dp (group middles); the
    // pressed corner rounds OUT to the full 36dp, so group middles
    // morph up while group ends (already 36dp) stay put.
    val pressed = RoundedCornerShape(LsexCornerCard)
    return ListItemDefaults.shapes(
        shape = resting,
        selectedShape = resting,
        pressedShape = pressed,
        focusedShape = resting,
        hoveredShape = resting,
        draggedShape = resting,
    )
}

/**
 * Optical right-bearing of the two Material Symbols glyphs used as row
 * trailing icons, at the 24dp icon size.
 *
 * A Material Symbols glyph does not fill its 24dp box: `chevron_right`'s
 * ink stops at x = 616 / 960 of the box (8.6dp before the right edge),
 * `expand_more` / `expand_less` at 720 / 960 (6dp). A trailing ICON is
 * laid out by that box; a trailing VALUE TEXT is laid out by its ink —
 * the text's last pixel IS its edge. Measured on a 1080px screen: value
 * text ends at 994px, the chevron's ink at 972px. That 22px gap is the
 * whole bug — the value hugs the card edge, the chevron floats ~8dp
 * inside it, and a column of both reads as two different right margins.
 */
private val LsexChevronRightBearing = 8.6.dp
private val LsexExpandChevronBearing = 6.dp

/**
 * A row trailing icon that lands on the SAME optical right edge as a
 * trailing value text.
 *
 * Slides the 24dp box right by the glyph's own right bearing, so the
 * INK — not the box — ends on the row's [LsexRowEndInset] line: the
 * line the leading chip, the value text and the [PillChevron] pill
 * already sit on (DESIGN_SPEC §7). The box keeps its 24dp size and the
 * row keeps its clickable area; only the drawing moves, by less than
 * the 16dp end inset, so nothing clips.
 */
@Composable
private fun LsexTrailingIcon(
    icon: ImageVector,
    tint: Color,
    bearing: Dp,
) {
    Icon(
        icon,
        contentDescription = null,
        tint = tint,
        modifier = Modifier.offset(x = bearing),
    )
}

/**
 * A Minus-style navigation row.
 *
 * Built on the official [SegmentedListItem] rather than a Surface with
 * a hand-written `clickable`: the library's list item is the only
 * component that carries the MD3 Expressive press morph (its
 * `ListItemShapes.pressedShape` is interpolated against the resting
 * shape by `shapeForInteraction`, on the FastSpatial motion token).
 * A plain `Surface` + `clickable` only ripples — the corners never
 * move.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusNavRow(
    shape: RoundedCornerShape,
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    value: String? = null,
    expanded: Boolean? = null,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    LsexSegmentedItem(
        // The group's position shape decides the resting geometry;
        // the press shape pulls the corners in.
        index = 0,
        count = 1,
        modifier = Modifier.fillMaxWidth(),
        shapesOverride = minusRowShapes(resting = shape),
        onClick = onClick,
        leading = {
            MinusLeadingIconSpaced(icon, false)
        },
        supporting = subtitle?.let { text ->
            {
                Text(
                    text,
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurfaceVariant,
                )
            }
        },
        trailing = {
            when {
                expanded != null -> LsexTrailingIcon(
                    if (expanded) {
                        MaterialSymbols.Outlined.Expand_less
                    } else {
                        MaterialSymbols.Outlined.Expand_more
                    },
                    tint = scheme.onSurfaceVariant,
                    bearing = LsexExpandChevronBearing,
                )
                value != null -> Text(
                    value,
                    style = MaterialTheme.typography.labelLarge,
                    // The current value belongs to the emphasis family
                    // (DESIGN_SPEC §3.2: primary is reserved for brand and
                    // primary actions).
                    color = scheme.tertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                else -> LsexTrailingIcon(
                    MaterialSymbols.Outlined.Chevron_right,
                    tint = scheme.onSurfaceVariant,
                    bearing = LsexChevronRightBearing,
                )
            }
        },
    ) {
        Text(title, style = MaterialTheme.typography.bodyMediumEmphasized)
    }
}

/**
 * An expandable row of a Minus group.
 *
 * The panel is NOT a block glued under the row: it is the group's next
 * segment (see [minusSegmentShape]). That is what keeps the accordion
 * geometrically identical to the plain rows —
 *
 *  - closed: the header draws the group position shape
 *    ([minusGroupShape]) and nothing else exists;
 *  - open: the header's bottom edge becomes a seam (4dp) and the panel
 *    picks up the group's bottom corner when the header was the last
 *    row ([groupEnd] is true in the panel lambda).
 *
 * The gap above the panel is [ListItemDefaults.SegmentedGap] — the same 2dp
 * seam every other pair of rows in the group uses, so opening an editor does
 * not change the rhythm of the list.
 *
 * @param header receives the shape the row must be drawn with.
 * @param panel receives whether the open panel is the group's last
 *   segment (i.e. the header was the group's last row).
 */
@Composable
private fun MinusExpandableRow(
    index: Int,
    count: Int,
    expanded: Boolean,
    header: @Composable (RoundedCornerShape) -> Unit,
    panel: @Composable (groupEnd: Boolean) -> Unit,
) {
    Column {
        header(
            if (expanded) {
                // A seam under the open header, never the group's end.
                minusSegmentShape(first = index == 0, last = false)
            } else {
                minusGroupShape(index = index, count = count)
            },
        )
        LsexExpandableSection(expanded = expanded) {
            Column(Modifier.padding(top = ListItemDefaults.SegmentedGap)) {
                panel(index == count - 1)
            }
        }
    }
}

/**
 * A picker row: the row stays a plain group row and the options open in
 * a popup bubble anchored to it, instead of unfolding underneath.
 *
 * Uses the app's menu bubble ([LsexMenuPopup] + [LsexMenuGroup]) so the
 * picker shares the same 36dp bubble / 32dp concentric item corners as
 * every other menu; the selected option carries the check mark.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusPickerRow(
    index: Int,
    count: Int,
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    value: String,
    options: List<Pair<String, String>>,
    selectedValue: String,
    onSelect: (String) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    // Long pickers (the language list has ~50 entries) scroll inside the
    // bubble; cap the bubble at half the window so it never runs off-screen.
    val windowHeightPx = LocalWindowInfo.current.containerSize.height
    val maxMenuHeight = if (windowHeightPx > 0) {
        with(LocalDensity.current) {
            (windowHeightPx * 0.5f).toDp().coerceIn(240.dp, 480.dp)
        }
    } else {
        420.dp
    }
    // The row is the popup's anchor: the bubble hangs under the row,
    // end-aligned to it (see LsexMenuPositionProvider).
    Box {
        MinusNavRow(
            shape = minusGroupShape(index = index, count = count),
            icon = icon,
            title = title,
            subtitle = subtitle,
            value = value,
            onClick = { expanded = true },
        )
        LsexMenuPopup(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            maxHeight = maxMenuHeight,
        ) {
            LsexMenuGroup(scrollable = true) {
                options.forEachIndexed { optionIndex, (optionValue, label) ->
                    LsexMenuItem(
                        text = label,
                        onClick = {
                            expanded = false
                            onSelect(optionValue)
                        },
                        index = optionIndex,
                        count = options.size,
                        selected = selectedValue == optionValue,
                        trailingIcon = {
                            if (selectedValue == optionValue) {
                                Icon(
                                    MaterialSymbols.Outlined.Check,
                                    contentDescription = null,
                                )
                            }
                        },
                    )
                }
            }
        }
    }
}

/**
 * Minus's circle ↔ clover morph path (its MorphPolygonShape, copied
 * from AppearanceOptionsScreen).
 */
private class MorphPolygonShape(
    private val morph: Morph,
    private val progress: Float,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline = Outline.Generic(createPath(morph, progress, size, size))

    companion object {
        fun createPath(
            morph: Morph,
            progress: Float,
            size: Size,
            containerSize: Size,
        ): Path {
            // CMP's graphics-shapes has no Morph.toPath — build the
            // path from the morph's cubics directly (same geometry).
            val path = Path()
            val cubics = morph.asCubics(progress)
            if (cubics.isNotEmpty()) {
                path.moveTo(cubics.first().anchor0X, cubics.first().anchor0Y)
                for (cubic in cubics) {
                    path.cubicTo(
                        cubic.control0X, cubic.control0Y,
                        cubic.control1X, cubic.control1Y,
                        cubic.anchor1X, cubic.anchor1Y,
                    )
                }
                path.close()
            }
            val bounds = path.getBounds()
            val maxDimension = maxOf(bounds.width, bounds.height)
            val scale = if (maxDimension > 0f) {
                size.minDimension / maxDimension
            } else {
                1f
            }
            val matrix = Matrix()
            matrix.scale(scale, scale)
            path.transform(matrix)
            val newBounds = path.getBounds()
            path.translate(containerSize.center - newBounds.center)
            return path
        }
    }
}

/**
 * Minus's color-scheme swatch, copied from its
 * AppearanceOptionsScreen: a 54dp circle that morphs into a clover
 * (spring, low-bouncy) when selected and gains a 2dp onSurface ring;
 * inside, the scheme's surfaceVariant with primary bottom-left and
 * tertiaryContainer bottom-right, clipped to the morph.
 *
 * The morph itself is the official MD3 Expressive shape system
 * (`Morph` + `MaterialShapes.Clover4Leaf`), but the spring that
 * drives it is a DELIBERATE exception to the "timing comes from the
 * official motion scheme" rule: a long, low-bouncy settle is what
 * makes the clover read as a deliberate morph rather than a shape
 * swap. Do not swap it for `motionScheme.defaultSpatialSpec()`
 * without checking the swatch against the reference.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusSwatch(
    scheme: ColorScheme,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val morph = remember {
        Morph(MaterialShapes.Circle, MaterialShapes.Clover4Leaf)
    }
    val progress by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "swatchMorph",
    )
    val borderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
    Box(
        modifier = Modifier
            .size(54.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ) { onClick() },
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val fullPath = MorphPolygonShape.createPath(
                morph, progress, size, size,
            )
            if (selected) {
                drawPath(
                    path = fullPath,
                    color = borderColor,
                    style = Stroke(width = 2.dp.toPx()),
                )
            }
            val innerSize = Size(
                width = size.width - if (selected) 1.dp.toPx() else 0f,
                height = size.height - if (selected) 1.dp.toPx() else 0f,
            )
            val innerPath = MorphPolygonShape.createPath(
                morph, progress, innerSize, size,
            )
            clipPath(innerPath) {
                drawRect(color = scheme.surfaceVariant)
                drawRect(
                    color = scheme.primary,
                    size = size,
                    topLeft = Offset(-size.width / 2f, size.height / 2f),
                )
                drawRect(
                    color = scheme.tertiaryContainer,
                    size = size,
                    topLeft = Offset(size.width / 2f, size.height / 2f),
                )
            }
        }
    }
}

/**
 * Minus's theme-mode picker (its ThemeSection): a connected
 * ToggleButton group — System / Light / Dark — with the unchecked
 * container in surfaceVariant and the checked state on the default
 * ToggleButton colors.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusThemeModeGroup(
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
) {
    val strings = LocalStrings.current
    val options = listOf(
        MaterialSymbols.OutlinedFilled.Brightness_4 to strings.themeSystem,
        MaterialSymbols.OutlinedFilled.Light_mode to strings.themeLight,
        MaterialSymbols.OutlinedFilled.Dark_mode to strings.themeDark,
    )
    // Assembled by hand: see ConnectedChoiceGroup for why 1.13's
    // ButtonGroup no longer fits a hand-styled segmented row.
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(
            ButtonGroupDefaults.ConnectedSpaceBetween,
        ),
    ) {
        options.forEachIndexed { index, (icon, label) ->
            ToggleButton(
                checked = selectedIndex == index,
                onCheckedChange = { if (it) onSelect(index) },
                modifier = Modifier.weight(1f),
                colors = ToggleButtonDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                ),
                shapes = when (index) {
                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                    options.lastIndex ->
                        ButtonGroupDefaults.connectedTrailingButtonShapes()
                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                },
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(ToggleButtonDefaults.IconSize),
                )
                Spacer(Modifier.width(ToggleButtonDefaults.IconSpacing))
                LsexMarqueeText(label)
            }
        }
    }
}
/** Where LSEx releases live — the link the Share page hands out. */
private const val LSEX_RELEASES_URL =
    "https://github.com/Sam-Fic/localsend-expressive/releases"

/**
 * How far a scrolling page has to end above the viewport bottom.
 *
 * The transfer pill and the nav bar float over the page (`BottomCenter`, no
 * inset reserved for them), so a list that ends flush with the screen bottom
 * keeps its last row underneath the bar: unreadable, because the pill paints
 * over it, and untappable, because the bar takes the touch first. Every page
 * that scrolls inside the tabbed root has to reserve this much.
 */
private val LsexFloatingBarClearance = 128.dp

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ShareAppContent(onDismiss: () -> Unit) {
    val strings = LocalStrings.current
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    // The row shows the URL again shortly after a copy, so it never sits on
    // a stale "Copied" state.
    LaunchedEffect(copied) {
        if (copied) {
            delay(1800)
            copied = false
        }
    }
    LsexSubPageScaffold(
        title = strings.shareLsex,
        onBack = onDismiss,
        containerColor = pageBackground(),
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
            // The 16dp page padding already sits between the list and
            // the screen edge, so only the remainder is needed here.
            contentPadding = PaddingValues(
                top = innerPadding.calculateTopPadding() + 16.dp,
                bottom = LsexFloatingBarClearance,
            ),
        ) {
            // The rows are ONE group: 36dp at the outer ends, 4dp seams
            // inside — the same geometry every other segmented list uses.
            // Quick Share is not here: a row that only says "coming in a
            // future update" is dead weight, and it joins when the
            // protocol lands.
            val rowCount = 3
            item {
                MinusNavRow(
                    shape = minusGroupShape(index = 0, count = rowCount),
                    icon = MaterialSymbols.OutlinedFilled.Link,
                    title = strings.copyDownloadLink,
                    subtitle = if (copied) strings.copied else LSEX_RELEASES_URL,
                    onClick = {
                        clipboard.setText(AnnotatedString(LSEX_RELEASES_URL))
                        copied = true
                    },
                )
            }
            item {
                MinusNavRow(
                    shape = minusGroupShape(index = 1, count = rowCount),
                    icon = MaterialSymbols.OutlinedFilled.Bluetooth,
                    title = strings.shareViaBluetooth,
                    onClick = { shareText(LSEX_RELEASES_URL) },
                )
            }
            item {
                MinusNavRow(
                    shape = minusGroupShape(index = 2, count = rowCount),
                    icon = MaterialSymbols.OutlinedFilled.Open_in_new,
                    title = strings.openReleasesPage,
                    onClick = { openUrl(LSEX_RELEASES_URL) },
                )
            }
        }
    }
}

/**
 * One page of the Settings navigation stack.
 *
 * Every page owns an OPAQUE background. MiUIX pushes the incoming page
 * in over the outgoing one; the pages themselves are LazyColumns on the
 * app's single root Surface, so without a per-page background the page
 * below stayed visible through the page on top (and through the
 * transition scrim underneath it) — the transition read as a
 * translucent double exposure with the old list ghosting through the
 * new one, and the corner clip had no surface to cut. Painting the page
 * is what makes the push read as a push.
 *
 * A subpage passes [title] + [onBack] and gets [LsexSubPageScaffold]'s
 * large collapsing top bar (the same pattern as ETA's `EtaScaffoldPage`);
 * the root page passes [header] and keeps the pinned title band.
 *
 * The padding is the same on every page: 16dp sides, 12dp under the
 * title bar, 128dp at the bottom so the last group clears the gesture
 * bar.
 */
@Composable
private fun SettingsPage(
    listState: LazyListState = rememberLazyListState(),
    header: (@Composable (scrolled: Boolean) -> Unit)? = null,
    title: String? = null,
    onBack: (() -> Unit)? = null,
    content: LazyListScope.() -> Unit,
) {
    if (title != null && onBack != null) {
        LsexSubPageScaffold(
            title = title,
            onBack = onBack,
            containerColor = pageBackground(),
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                state = listState,
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = innerPadding.calculateTopPadding() + 12.dp,
                    bottom = LsexFloatingBarClearance,
                ),
                verticalArrangement = Arrangement.spacedBy(0.dp),
                content = content,
            )
        }
    } else {
        Column(
            Modifier
                .fillMaxSize()
                .background(pageBackground()),
        ) {
            if (header != null) header(listState.canScrollBackward)
            LazyColumn(
                modifier = Modifier.fillMaxWidth().weight(1f),
                state = listState,
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = if (header == null) 16.dp else 12.dp,
                    bottom = LsexFloatingBarClearance,
                ),
                verticalArrangement = Arrangement.spacedBy(0.dp),
                content = content,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalComposeUiApi::class)
@Composable
internal fun SettingsScreen(
    controller: LocalSendController,
    settings: AppSettings,
    listState: LazyListState = rememberLazyListState(),
    backStack: NavBackStack = rememberNavBackStack<SettingsRoute>(SettingsRoute.Root),
) {
    val strings = LocalStrings.current
    val local by controller.localDevice.collectAsState()
    var advanced by rememberSaveable { mutableStateOf(false) }
    val destinationPicker = rememberDestinationPickerLauncher { picked ->
        if (usesSafDestination()) {
            controller.updateSettings(settings.copy(destinationTreeUri = picked))
        } else {
            controller.updateSettings(settings.copy(destinationFolder = picked))
        }
    }
    var aliasText by remember(settings.alias) { mutableStateOf(settings.alias) }
    var modelText by remember(settings.deviceModel) {
        mutableStateOf(settings.deviceModel)
    }
    var portText by remember(settings.port) { mutableStateOf(settings.port.toString()) }
    var pinText by remember(settings.pin) { mutableStateOf(settings.pin) }
    var timeoutText by remember(settings.discoveryTimeoutSec) {
        mutableStateOf(settings.discoveryTimeoutSec.toString())
    }
    var multicastText by remember(settings.multicastAddress) {
        mutableStateOf(settings.multicastAddress)
    }
    var whitelistText by remember(settings.networkWhitelist) {
        mutableStateOf(settings.networkWhitelist)
    }
    var blacklistText by remember(settings.networkBlacklist) {
        mutableStateOf(settings.networkBlacklist)
    }
    var destinationText by remember(settings.destinationFolder) {
        mutableStateOf(settings.destinationFolder)
    }
    var showAvatarPicker by remember { mutableStateOf(false) }
    var connDialog by remember { mutableStateOf<String?>(null) }
    // Which inline picker/editor is expanded (accordion pattern, Minus).
    var expandedPicker by rememberSaveable { mutableStateOf<String?>(null) }
    fun togglePicker(key: String) {
        expandedPicker = if (expandedPicker == key) null else key
    }
    var favoritesExpanded by rememberSaveable { mutableStateOf(true) }
    var favoriteDetail by remember { mutableStateOf<FavoriteDevice?>(null) }

    // Which main tab a fresh launch lands on. The Share tab is labelled
    // "Send" in the UI, so both the value and the label use that name.
    val startupPageOptions = listOf(
        "home" to strings.home,
        "send" to strings.send,
        "input" to strings.inputTab,
    )
    // Every language the official LocalSend ships (UiStrings.kt).
    val languageOptions = listOf("system" to strings.languageSystem) + UiLanguageOptions
    val deviceTypeOptions = listOf(
        "" to strings.deviceTypeAuto,
        "mobile" to strings.deviceTypeMobile,
        "desktop" to strings.desktop,
        "web" to strings.deviceTypeWeb,
        "headless" to strings.deviceTypeHeadless,
        "server" to strings.server,
    )
    val orderOptions = listOf(
        "smallest" to strings.orderSmallest,
        "arrival" to strings.orderArrival,
        "largest" to strings.orderLargest,
        "name" to strings.orderName,
    )

    // ── The page stack ─────────────────────────────────────────────
    //
    // MiUIX's navigation runtime drives the page transition and the
    // edge-swipe back gesture. The pages themselves stay Material 3 —
    // the library is used for the navigation ANIMATION only.
    // The stack is HOISTED by the app scaffold (passed in as [backStack])
    // so the single bottom bar can tell the Settings tab's root page from
    // its detail pages and hide itself only on the latter. Hoisting also
    // preserves the open detail page across tab switches.

    // Pushing the same route twice is rejected by the runtime (duplicate
    // contentKey), so every "open a page" call goes through this.
    fun openSettingsPage(route: SettingsRoute) {
        if (backStack.lastOrNull() != route) backStack.add(route)
    }

    // The swipe direction must be read as a plain value OUTSIDE the
    // entry builder: NavDisplay caches the built entries with
    // remember(builder), so a direction read inside the builder would
    // stay frozen at its first value. RTL starts the gesture on the
    // right edge instead, so the direction flips with it.
    val navSwipeDismiss = when {
        LocalLayoutDirection.current == LayoutDirection.Rtl -> NavSwipeDirection.RightToLeft
        else -> NavSwipeDirection.LeftToRight
    }
    // MiUIX's default transition effect: the incoming page's leading
    // corners are clipped to the screen's own corner radius while it
    // slides in, and the outgoing page dims by half. The backdrop is the
    // page background: the card-ish part of the motion (and the reveal
    // during an edge swipe) shows it instead of whatever sits behind the
    // host.
    val navSystemCornerRadius = rememberNavSystemCornerRadius()
    val navBackground = pageBackground()
    val navEffects = remember(navSystemCornerRadius, navBackground) {
        NavDisplayEffects(
            cornerClipRadius = navSystemCornerRadius,
            backdropColor = navBackground,
        )
    }

    // `modifier` is NOT optional here: NavDisplayLayout turns this
    // modifier into the transition host itself, and it measures the host
    // with `onSizeChanged` to drive the slide distance. Without
    // `fillMaxSize` the host wraps its content instead of filling the
    // screen, and the entering translation is computed from a size the
    // layout does not actually have.
    NavDisplay(
        backStack = backStack,
        modifier = Modifier.fillMaxSize(),
        effects = navEffects,
    ) {
        // The stack bottom has no previous page to go back to, so it
        // gets no edge-swipe gesture.
        entry<SettingsRoute.Root>(swipeDismiss = NavSwipeDirection.None) {
            SettingsPage(
                listState = listState,
                header = { scrolled ->
                    PageHeader(strings.settings, scrolled)
                },
            ) {
                minusGroupItems(
                        title = null,
                        rows = buildList {
                            add { _, _, shape ->
                                MinusTile(shape) {
                                    Row(
                                        // The 56dp avatar rides the card's
                                        // 36dp top corner: inset =
                                        // 36 − 56/2 = 8dp puts its circle
                                        // centre on the corner's arc centre
                                        // (the same rule as DeviceCard). The
                                        // row is then 56 + 8 + 8 = 72dp tall,
                                        // so it is no longer a 92dp slab;
                                        // the label keeps a 16dp end inset.
                                        Modifier.padding(
                                            start = DeviceCardAvatarInset,
                                            end = 16.dp,
                                            top = DeviceCardAvatarInset,
                                            bottom = DeviceCardAvatarInset,
                                        ),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier
                                                .size(56.dp)
                                                .clip(CircleShape)
                                                .clickable { showAvatarPicker = true },
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    avatarIcon(settings.avatar)
                                                        ?: deviceIcon(local.deviceType),
                                                    contentDescription = strings.changeAvatar,
                                                    tint = MaterialTheme.colorScheme.onPrimary,
                                                    modifier = Modifier.size(28.dp),
                                                )
                                            }
                                        }
                                        Spacer(Modifier.width(16.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(
                                                settings.alias.ifEmpty { local.alias },
                                                style = MaterialTheme.typography.titleLarge,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                            )
                                            Text(
                                                local.deviceModel ?: strings.thisDevice,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme
                                                    .onSurfaceVariant,
                                            )
                                        }
                                    }
                                }
                            }
                            // The editor panel is a SEGMENT of the group
                            // (see MinusExpandableRow): the header drops to a
                            // 4dp seam while it is open and the panel takes
                            // over the group's 20dp bottom corner when this
                            // row was the group's last one.
                            add { index, count, _ ->
                                MinusExpandableRow(
                                    index = index,
                                    count = count,
                                    expanded = expandedPicker == "name",
                                    header = { shape ->
                                        MinusNavRow(
                                            shape = shape,
                                            icon = MaterialSymbols.OutlinedFilled.Badge,
                                            title = strings.deviceName,
                                            value = settings.alias.ifEmpty { local.alias },
                                            expanded = expandedPicker == "name",
                                            onClick = { togglePicker("name") },
                                        )
                                    },
                                ) { groupEnd ->
                                    MinusTile(minusSegmentShape(first = false, last = groupEnd)) {
                                        Column(
                                            Modifier.padding(16.dp),
                                            verticalArrangement = Arrangement.spacedBy(10.dp),
                                        ) {
                                            OutlinedTextField(
                                                value = aliasText,
                                                onValueChange = { aliasText = it },
                                                label = { Text(strings.deviceNameAlias) },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            LsexButton(
                                                onClick = {
                                                    controller.updateSettings(
                                                        settings.copy(
                                                            alias = aliasText.trim(),
                                                        ),
                                                    )
                                                    expandedPicker = null
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                            ) { Text(strings.saveName) }
                                        }
                                    }
                                }
                            }
                            // The panel hangs off the header row; see the
                            // "Device name" picker above for why.
                            add { index, count, _ ->
                                MinusExpandableRow(
                                    index = index,
                                    count = count,
                                    expanded = expandedPicker == "model",
                                    header = { shape ->
                                        MinusNavRow(
                                            shape = shape,
                                            icon = MaterialSymbols.OutlinedFilled.Smartphone,
                                            title = strings.deviceModel,
                                            value = settings.deviceModel
                                                .ifEmpty { platformDeviceModel() ?: "—" },
                                            expanded = expandedPicker == "model",
                                            onClick = { togglePicker("model") },
                                        )
                                    },
                                ) { groupEnd ->
                                    MinusTile(minusSegmentShape(first = false, last = groupEnd)) {
                                        Column(
                                            Modifier.padding(16.dp),
                                            verticalArrangement = Arrangement.spacedBy(10.dp),
                                        ) {
                                            OutlinedTextField(
                                                value = modelText,
                                                onValueChange = { modelText = it },
                                                label = {
                                                    Text(strings.deviceModelHint)
                                                },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            LsexButton(
                                                onClick = {
                                                    controller.updateSettings(
                                                        settings.copy(
                                                            deviceModel = modelText.trim(),
                                                        ),
                                                    )
                                                    expandedPicker = null
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                            ) { Text(strings.saveModel) }
                                        }
                                    }
                                }
                            }
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Info,
                                    title = strings.deviceType,
                                    value = deviceTypeOptions
                                        .firstOrNull { it.first == settings.deviceType }
                                        ?.second ?: strings.deviceTypeAuto,
                                    options = deviceTypeOptions,
                                    selectedValue = settings.deviceType,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(deviceType = value),
                                        )
                                    },
                                )
                            }
                            // Identity edits only take effect when the server
                            // restarts (peers keep seeing the announced values).
                            val identityDirty =
                                (settings.alias.isNotBlank() &&
                                    settings.alias != local.alias) ||
                                    settings.deviceModel.ifEmpty {
                                        platformDeviceModel() ?: ""
                                    } != (local.deviceModel ?: "") ||
                                    settings.deviceType.ifEmpty {
                                        platformDeviceType().name
                                    } != (local.deviceType?.name ?: "")
                            if (identityDirty) {
                                add { _, _, shape ->
                                    MinusTile(shape) {
                                        Row(
                                            // The trailing button sits on the
                                            // card's bottom corner: compensate
                                            // its 48dp touch ring (see
                                            // MinusCardButtonPadding) so the
                                            // pill is concentric with the
                                            // 36dp corner.
                                            Modifier.padding(MinusCardButtonPadding),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            MinusLeadingIcon(
                                                MaterialSymbols.OutlinedFilled.Restart_alt,
                                                true,
                                            )
                                            Spacer(Modifier.width(16.dp))
                                            Column(Modifier.weight(1f)) {
                                                Text(strings.restartServerToApply,
                                                    style = MaterialTheme.typography
                                                        .bodyMedium,
                                                )
                                                Text(
                                                    strings.identityAnnouncedNote,
                                                    style = MaterialTheme.typography
                                                        .bodySmall,
                                                    color = MaterialTheme.colorScheme
                                                        .onSurfaceVariant,
                                                )
                                            }
                                            Spacer(Modifier.width(12.dp))
                                            LsexButton(
                                                onClick = { controller.restartServer() },
                                            ) { Text(strings.restart) }
                                        }
                                    }
                                }
                            }
                        },
                        keyPrefix = "s1",
                    )
                    minusGroupItems(
                        title = null,
                        rows = buildList {
                            add { _, _, shape ->
                                MinusNavRow(
                                    shape = shape,
                                    icon = MaterialSymbols.OutlinedFilled.Tune,
                                    title = strings.general,
                                    onClick = { backStack.add(SettingsRoute.General) },
                                )
                            }
                            add { _, _, shape ->
                                MinusNavRow(
                                    shape = shape,
                                    icon = MaterialSymbols.OutlinedFilled.Download,
                                    title = strings.receive,
                                    onClick = { backStack.add(SettingsRoute.Receive) },
                                )
                            }
                            if (advanced) {
                                add { _, _, shape ->
                                    MinusNavRow(
                                        shape = shape,
                                        icon = MaterialSymbols.OutlinedFilled.Upload,
                                        title = strings.sending,
                                        onClick = { backStack.add(SettingsRoute.Sending) },
                                    )
                                }
                            }
                            add { _, _, shape ->
                                MinusNavRow(
                                    shape = shape,
                                    icon = MaterialSymbols.OutlinedFilled.Hub,
                                    title = strings.connection,
                                    onClick = { backStack.add(SettingsRoute.Connection) },
                                )
                            }
                            add { _, _, shape ->
                                MinusNavRow(
                                    shape = shape,
                                    icon = MaterialSymbols.OutlinedFilled.Language,
                                    title = strings.network,
                                    onClick = { backStack.add(SettingsRoute.Network) },
                                )
                            }
                            if (settings.favorites.isNotEmpty() ||
                                settings.favoriteDevices.isNotEmpty()
                            ) {
                                add { _, _, shape ->
                                    MinusNavRow(
                                        shape = shape,
                                        icon = MaterialSymbols.OutlinedFilled.Star,
                                        title = strings.favorites,
                                        onClick = { backStack.add(SettingsRoute.Favorites) },
                                    )
                                }
                            }
                            if (platformDeviceType() == DeviceType.desktop) {
                                add { _, _, shape ->
                                    MinusNavRow(
                                        shape = shape,
                                        icon = MaterialSymbols.OutlinedFilled.Desktop_windows,
                                        title = strings.desktop,
                                        onClick = { backStack.add(SettingsRoute.Desktop) },
                                    )
                                }
                            }
                        },
                        keyPrefix = "snav",
                    )
                minusGroupItems(
                        title = null,
                        rows = listOf { _, _, shape ->
                            MinusNavRow(
                                shape = shape,
                                icon = MaterialSymbols.OutlinedFilled.Share,
                                title = strings.shareLsex,
                                subtitle = strings.shareAppSubtitle,
                                onClick = { openSettingsPage(SettingsRoute.ShareApp) },
                            )
                        },
                        keyPrefix = "s10",
                    )
            }
        }
        entry<SettingsRoute.General>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.general,
                onBack = { backStack.removeLastOrNull() },
            ) {
                minusGroupItems(
                        title = null,
                        rows = buildList {
                            add { _, _, shape ->
                                // Appearance, laid out like Minus's appearance
                                // screen: mode group, then the "Color scheme"
                                // header over the morphing swatch row. This is
                                // a STATIC row (not clickable), so it goes
                                // through LsexSegmentedItem's no-interaction
                                // path (`onClick = null`) — NOT a bare Surface
                                // tile — so its content padding, row height and
                                // group-position corners match the clickable
                                // rows around it. No leading icon: the theme
                                // controls take the full row width.
                                LsexSegmentedItem(
                                    index = 0,
                                    count = 1,
                                    modifier = Modifier.fillMaxWidth(),
                                    shapesOverride = minusRowShapes(resting = shape),
                                    onClick = null,
                                ) {
                                    Column(
                                        Modifier.padding(top = 16.dp, bottom = 16.dp),
                                        verticalArrangement =
                                            Arrangement.spacedBy(16.dp),
                                    ) {
                                        Text(strings.appearance,
                                            style = MaterialTheme.typography
                                                .bodyMediumEmphasized,
                                        )
                                        MinusThemeModeGroup(
                                                selectedIndex =
                                                    when (settings.themeMode) {
                                                        "light" -> 1
                                                        "dark" -> 2
                                                        else -> 0
                                                    },
                                                onSelect = { index ->
                                                    controller.updateSettings(
                                                        settings.copy(
                                                            themeMode = listOf(
                                                                "system",
                                                                "light",
                                                                "dark",
                                                            )[index],
                                                        ),
                                                    )
                                                },
                                            )
                                        Column(
                                            verticalArrangement =
                                                Arrangement.spacedBy(8.dp),
                                        ) {
                                            Text(strings.colorScheme,
                                                style = MaterialTheme.typography
                                                    .labelMedium,
                                                color = MaterialTheme.colorScheme
                                                    .onSurfaceVariant,
                                            )
                                            val darkNow =
                                                when (settings.themeMode) {
                                                    "light" -> false
                                                    "dark" -> true
                                                    else -> isSystemInDarkTheme()
                                                }
                                            LazyRow(
                                                modifier = Modifier.fillMaxWidth(),
                                                contentPadding = PaddingValues(
                                                    horizontal = 16.dp,
                                                ),
                                                horizontalArrangement =
                                                    Arrangement.spacedBy(12.dp),
                                            ) {
                                                items(
                                                    listOf("brand") +
                                                        MinusColorSchemeIds +
                                                        listOf("mono"),
                                                ) { id ->
                                                    val swatchScheme = when (id) {
                                                        "brand" -> if (darkNow) {
                                                            DarkScheme
                                                        } else {
                                                            LightScheme
                                                        }
                                                        "mono" -> if (darkNow) {
                                                            MonoDarkScheme
                                                        } else {
                                                            MonoLightScheme
                                                        }
                                                        else -> minusColorScheme(
                                                            id, darkNow,
                                                        ) ?: if (darkNow) {
                                                            DarkScheme
                                                        } else {
                                                            LightScheme
                                                        }
                                                    }
                                                    MinusSwatch(
                                                        scheme = swatchScheme,
                                                        selected =
                                                            settings.colorMode == id ||
                                                                (id == "brand" &&
                                                                    settings
                                                                        .colorMode ==
                                                                        "dynamic"),
                                                        onClick = {
                                                            controller
                                                                .updateSettings(
                                                                    settings.copy(
                                                                        colorMode = id,
                                                                    ),
                                                                )
                                                        },
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            add { index, count, _ ->
                                // Minus's Material You toggle: wallpaper colors
                                // apply to the brand scheme only.
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Palette,
                                    title = strings.materialYou,
                                    subtitle = strings.wallpaperColorsNote,
                                    checked = settings.dynamicColor ||
                                        settings.colorMode == "dynamic",
                                    onCheckedChange = { on ->
                                        controller.updateSettings(
                                            settings.copy(
                                                dynamicColor = on,
                                                colorMode = if (!on &&
                                                    settings.colorMode == "dynamic"
                                                ) {
                                                    "brand"
                                                } else {
                                                    settings.colorMode
                                                },
                                            ),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Visibility,
                                    title = strings.showHiddenFilesLabel,
                                    checked = settings.showHiddenFiles,
                                    onCheckedChange = { on ->
                                        controller.updateSettings(
                                            settings.copy(showHiddenFiles = on),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Language,
                                    title = strings.language,
                                    value = languageOptions
                                        .firstOrNull { it.first == settings.language }
                                        ?.second ?: strings.languageSystem,
                                    options = languageOptions,
                                    selectedValue = settings.language,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(language = value),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Home,
                                    title = strings.startupPage,
                                    subtitle = strings.startupPageNote,
                                    value = startupPageOptions
                                        .firstOrNull { it.first == settings.startupPage }
                                        ?.second ?: strings.home,
                                    options = startupPageOptions,
                                    selectedValue = settings.startupPage,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(startupPage = value),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Animation,
                                    title = strings.animations,
                                    checked = settings.enableAnimations,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(enableAnimations = it),
                                        )
                                    },
                                )
                            }
                            if (supportsQuickShareTile()) {
                                add { _, _, shape ->
                                    // STATIC row (not clickable): route through
                                    // LsexSegmentedItem's no-interaction path so
                                    // its chip inset, content padding, row height
                                    // and group-position corners match the
                                    // clickable rows — not a bare Surface tile.
                                    LsexSegmentedItem(
                                        index = 0,
                                        count = 1,
                                        modifier = Modifier.fillMaxWidth(),
                                        shapesOverride = minusRowShapes(resting = shape),
                                        onClick = null,
                                        leading = {
                                            MinusLeadingIcon(
                                                MaterialSymbols.OutlinedFilled.Share,
                                                false,
                                            )
                                        },
                                        supporting = {
                                            Text(
                                                strings.quickTileNote,
                                                style = MaterialTheme.typography
                                                    .bodySmall,
                                                color = MaterialTheme.colorScheme
                                                    .onSurfaceVariant,
                                            )
                                        },
                                    ) {
                                        Text(strings.quickShareTile,
                                            style = MaterialTheme.typography
                                                .bodyMediumEmphasized,
                                        )
                                    }
                                }
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Tune,
                                    title = strings.advancedSettings,
                                    checked = advanced,
                                    onCheckedChange = { advanced = it },
                                )
                            }
                        },
                        keyPrefix = "s2",
                    )
            }
        }
        entry<SettingsRoute.Desktop>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.desktop,
                onBack = { backStack.removeLastOrNull() },
            ) {
                if (platformDeviceType() == DeviceType.desktop) {
                minusGroupItems(
                        title = null,
                        rows = listOf(
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Push_pin,
                                    title = strings.alwaysOnTop,
                                    checked = settings.alwaysOnTop,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(alwaysOnTop = it),
                                        )
                                    },
                                )
                            },
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Save,
                                    title = strings.saveWindowPlacement,
                                    checked = settings.saveWindowPlacement,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(saveWindowPlacement = it),
                                        )
                                    },
                                )
                            },
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Web_asset,
                                    title = strings.minimizeToTray,
                                    checked = settings.minimizeToTray,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(minimizeToTray = it),
                                        )
                                    },
                                )
                            },
                        ),
                        keyPrefix = "s3",
                    )
                }
            }
        }
        entry<SettingsRoute.Receive>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.receive,
                onBack = { backStack.removeLastOrNull() },
            ) {
                minusGroupItems(
                        title = null,
                        rows = buildList {
                            add { _, _, shape ->
                                MinusTile(shape) {
                                    Column(
                                        Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Text(strings.quickSave,
                                            style = MaterialTheme.typography
                                                .bodyMediumEmphasized,
                                        )
                                        Text(
                                            strings.quickSaveNote,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme
                                                .onSurfaceVariant,
                                        )
                                        QuickSaveConnectedGroup(
                                            options = listOf("Off", "Favorites", "Everyone"),
                                            selectedIndex = when {
                                                settings.quickSave -> 2
                                                settings.autoAcceptFavorites -> 1
                                                else -> 0
                                            },
                                            onSelect = { index ->
                                                controller.updateSettings(
                                                    settings.copy(
                                                        quickSave = index == 2,
                                                        autoAcceptFavorites = index == 1,
                                                    ),
                                                )
                                            },
                                        )
                                    }
                                }
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Pin,
                                    title = strings.requirePin,
                                    subtitle = if (settings.pin.isNotEmpty()) {
                                        "Senders must enter your PIN (set in Network)"
                                    } else {
                                        strings.anyoneCanOffer
                                    },
                                    checked = settings.pin.isNotEmpty(),
                                    onCheckedChange = { enabled ->
                                        controller.updateSettings(
                                            settings.copy(
                                                pin = if (enabled) {
                                                    settings.pin.ifEmpty { "1234" }
                                                } else {
                                                    ""
                                                },
                                            ),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Photo_library,
                                    title = strings.saveToGallery,
                                    subtitle = strings.photosVideosGalleryNote,
                                    checked = settings.saveToGallery,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(saveToGallery = it),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Done_all,
                                    title = strings.autoFinish,
                                    subtitle = strings.autoFinishNote,
                                    checked = settings.autoFinish,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(autoFinish = it),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.History,
                                    title = strings.saveToHistory,
                                    checked = settings.saveToHistory,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(saveToHistory = it),
                                        )
                                    },
                                )
                            }
                            if (advanced) {
                                add { index, count, _ ->
                                    MinusSwitchRow(
                                        index = index,
                                        count = count,
                                        icon = MaterialSymbols.OutlinedFilled.Verified,
                                        title = strings.verifyChecksums,
                                        subtitle = strings.verifyChecksumsNote,
                                        checked = settings.verifyChecksums,
                                        onCheckedChange = {
                                            controller.updateSettings(
                                                settings.copy(verifyChecksums = it),
                                            )
                                        },
                                    )
                                }
                            }
                            add { _, _, shape ->
                                MinusTile(shape) {
                                    Column(
                                        // Buttons sit on the card's bottom
                                        // corner: compensate their 48dp touch
                                        // ring so the visible inset is 16dp
                                        // (see MinusCardButtonPadding).
                                        Modifier.padding(MinusCardButtonPadding),
                                        verticalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Text(strings.destinationFolder,
                                            style = MaterialTheme.typography
                                                .bodyMediumEmphasized,
                                        )
                                        if (usesSafDestination()) {
                                            Text(
                                                if (settings.destinationTreeUri.isEmpty()) {
                                                    "Downloads (default)"
                                                } else {
                                                    "Custom folder (picked with " +
                                                        "the system picker)"
                                                },
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme
                                                    .onSurfaceVariant,
                                            )
                                            Row(
                                                horizontalArrangement =
                                                    Arrangement.spacedBy(8.dp),
                                            ) {
                                                LsexButton(onClick = destinationPicker) {
                                                    Text(strings.chooseFolder)
                                                }
                                                if (settings.destinationTreeUri
                                                        .isNotEmpty()
                                                ) {
                                                    LsexOutlinedButton(
                                                        onClick = {
                                                            controller.updateSettings(
                                                                settings.copy(
                                                                    destinationTreeUri = "",
                                                                ),
                                                            )
                                                        },
                                                    ) { Text(strings.useDownloads) }
                                                }
                                            }
                                        } else {
                                            OutlinedTextField(
                                                value = destinationText,
                                                onValueChange = { destinationText = it },
                                                label = { Text(strings.destinationFolderPath) },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            Row(
                                                horizontalArrangement =
                                                    Arrangement.spacedBy(8.dp),
                                            ) {
                                                LsexOutlinedButton(onClick = destinationPicker) {
                                                    Text(strings.browseEllipsis)
                                                }
                                                LsexButton(
                                                    onClick = {
                                                        controller.updateSettings(
                                                            settings.copy(
                                                                destinationFolder =
                                                                    destinationText.trim(),
                                                            ),
                                                        )
                                                    },
                                                ) { Text(strings.saveDestination) }
                                            }
                                        }
                                    }
                                }
                            }
                        },
                        keyPrefix = "s4",
                    )
            }
        }
        entry<SettingsRoute.Sending>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.sending,
                onBack = { backStack.removeLastOrNull() },
            ) {
                if (advanced) {
                minusGroupItems(
                        title = null,
                        rows = listOf(
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Link,
                                    title = strings.autoAcceptWebUploads,
                                    subtitle = strings.shareViaLinkAutoAcceptNote,
                                    checked = settings.shareViaLinkAutoAccept,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(
                                                shareViaLinkAutoAccept = it,
                                            ),
                                        )
                                    },
                                )
                            },
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Fingerprint,
                                    title = strings.createChecksums,
                                    subtitle = strings.createChecksumsNote,
                                    checked = settings.createChecksums,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(createChecksums = it),
                                        )
                                    },
                                )
                            },
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Replay,
                                    title = strings.retryAutomatically,
                                    subtitle = strings.autoRetryNote,
                                    checked = settings.autoRetry,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(autoRetry = it),
                                        )
                                    },
                                )
                            },
                            { index: Int, count: Int, _: RoundedCornerShape ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Bolt,
                                    title = strings.chunkedTransfers,
                                    subtitle = strings.chunkedNote,
                                    checked = settings.chunkedTransfers,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(chunkedTransfers = it),
                                        )
                                    },
                                )
                            },
                        ),
                        keyPrefix = "s5",
                    )
                }
            }
        }
        entry<SettingsRoute.Connection>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.connection,
                onBack = { backStack.removeLastOrNull() },
            ) {
                minusGroupItems(
                        title = null,
                        rows = buildList {
                            add { _, _, shape ->
                                MinusNavRow(
                                    shape = shape,
                                    icon = MaterialSymbols.OutlinedFilled.Wifi_tethering,
                                    title = strings.hotspot,
                                    subtitle = strings.hotspotGroupSubtitle,
                                    onClick = { connDialog = "hotspot" },
                                )
                            }
                            add { _, _, shape ->
                                MinusNavRow(
                                    shape = shape,
                                    icon = MaterialSymbols.OutlinedFilled.Router,
                                    title = strings.wifiDirect,
                                    subtitle = strings.groupNamePasswordBand,
                                    onClick = { connDialog = "p2p" },
                                )
                            }
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Sort,
                                    title = strings.receiveQueueOrder,
                                    value = orderOptions
                                        .firstOrNull { it.first == settings.receiveOrder }
                                        ?.second ?: strings.orderSmallest,
                                    options = orderOptions,
                                    selectedValue = settings.receiveOrder,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(receiveOrder = value),
                                        )
                                    },
                                )
                            }
                        },
                        keyPrefix = "s6",
                    )
            }
        }
        entry<SettingsRoute.Network>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.network,
                onBack = { backStack.removeLastOrNull() },
            ) {
                minusGroupItems(
                        title = null,
                        rows = buildList {
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Dns,
                                    title = strings.server,
                                    subtitle = strings.otherDevicesCanFind,
                                    checked = settings.serverEnabled,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(serverEnabled = it),
                                        )
                                    },
                                )
                            }
                            add { _, _, shape ->
                                MinusTile(shape) {
                                    Column(
                                        Modifier.padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(10.dp),
                                    ) {
                                        OutlinedTextField(
                                            value = portText,
                                            onValueChange = {
                                                portText = it.filter { c -> c.isDigit() }
                                            },
                                            label = { Text(strings.port) },
                                            singleLine = true,
                                            modifier = Modifier.fillMaxWidth(),
                                        )
                                        OutlinedTextField(
                                            value = pinText,
                                            onValueChange = { pinText = it },
                                            label = { Text(strings.pinHint) },
                                            singleLine = true,
                                            modifier = Modifier.fillMaxWidth(),
                                        )
                                        LsexButton(
                                            onClick = {
                                                controller.updateSettings(
                                                    settings.copy(
                                                        port = portText.toIntOrNull()
                                                            ?: ProtocolConstants
                                                                .DEFAULT_PORT,
                                                        pin = pinText.trim(),
                                                    ),
                                                )
                                            },
                                            modifier = Modifier.fillMaxWidth(),
                                        ) { Text(strings.savePortAndPin) }
                                    }
                                }
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Lock,
                                    title = strings.encryptionHttps,
                                    subtitle = strings.httpsNote,
                                    checked = settings.https,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(https = it),
                                        )
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Language,
                                    title = strings.downloadApi,
                                    subtitle = strings.shareViaLinkWebNote,
                                    checked = settings.downloadApi,
                                    onCheckedChange = {
                                        controller.updateSettings(
                                            settings.copy(downloadApi = it),
                                        )
                                    },
                                )
                            }
                            if (advanced) {
                                add { _, _, shape ->
                                    MinusTile(shape) {
                                        Column(
                                            Modifier.padding(16.dp),
                                            verticalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            InfoRow(strings.deviceModel,
                                                local.deviceModel ?: "—",
                                            )
                                            InfoRow(strings.deviceType,
                                                local.deviceType.name.lowercase(),
                                            )
                                            InfoRow(strings.fingerprint,
                                                local.fingerprint.take(24) + "…",
                                            )
                                            InfoRow(
                                                "Transfer core",
                                                if (rustCoreActive()) {
                                                    "Rust (native)"
                                                } else {
                                                    "Kotlin fallback"
                                                },
                                            )
                                        }
                                    }
                                }
                                add { _, _, shape ->
                                    MinusTile(shape) {
                                        Column(
                                            // The save button ends the group,
                                            // so it sits on the card's 36dp
                                            // bottom corner: compensate its
                                            // 48dp touch ring (see
                                            // MinusCardButtonPadding).
                                            Modifier.padding(MinusCardButtonPadding),
                                            verticalArrangement =
                                                Arrangement.spacedBy(10.dp),
                                        ) {
                                            OutlinedTextField(
                                                value = timeoutText,
                                                onValueChange = {
                                                    timeoutText =
                                                        it.filter { c -> c.isDigit() }
                                                },
                                                label = {
                                                    Text(strings.discoveryTimeout)
                                                },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            OutlinedTextField(
                                                value = multicastText,
                                                onValueChange = { multicastText = it },
                                                label = {
                                                    Text(
                                                        strings.multicastGroupLabel,
                                                    )
                                                },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            OutlinedTextField(
                                                value = whitelistText,
                                                onValueChange = { whitelistText = it },
                                                label = {
                                                    Text(
                                                        "Network whitelist " +
                                                            "(IPs/CIDRs, comma-separated)",
                                                    )
                                                },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            OutlinedTextField(
                                                value = blacklistText,
                                                onValueChange = { blacklistText = it },
                                                label = {
                                                    Text(
                                                        "Network blacklist " +
                                                            "(IPs/CIDRs, comma-separated)",
                                                    )
                                                },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                            )
                                            LsexButton(
                                                onClick = {
                                                    controller.updateSettings(
                                                        settings.copy(
                                                            discoveryTimeoutSec =
                                                                timeoutText.toIntOrNull()
                                                                    ?: 10,
                                                            multicastAddress =
                                                                multicastText.trim(),
                                                            networkWhitelist =
                                                                whitelistText.trim(),
                                                            networkBlacklist =
                                                                blacklistText.trim(),
                                                        ),
                                                    )
                                                },
                                                modifier = Modifier.fillMaxWidth(),
                                            ) { Text(strings.saveAdvancedNetwork) }
                                        }
                                    }
                                }
                            }
                        },
                        keyPrefix = "s7",
                    )
            }
        }
        entry<SettingsRoute.Favorites>(swipeDismiss = navSwipeDismiss) {
            SettingsPage(
                title = strings.favorites,
                onBack = { backStack.removeLastOrNull() },
            ) {
                if ((settings.favorites.isNotEmpty() || settings.favoriteDevices.isNotEmpty())) {
                val legacyFavorites = settings.favorites.filter { fp ->
                    settings.favoriteDevices.none { it.fingerprint == fp }
                }
                val favoriteCount = settings.favoriteDevices.size + legacyFavorites.size
                // The section is ONE group: the header is its first segment
                // and every favourite follows it, so the group rounds at the
                // header's top and at the LAST favourite's bottom — the rows
                // used to be four independent 20dp cards. While the section
                // is open the header's bottom edge is a seam (4dp), which is
                // exactly what `count = rows + 1` produces.
                val favoriteSegments = favoriteCount + 1
                // The favorites section is ONE lazy item: the header and
                // the collapsible rows live in the same item, so the
                // section can animate open and shut. Splitting them into
                // separate lazy items (the old `minusGroupItems` shape)
                // made a cross-item animation impossible.
                item(key = "s8") {
                    Column(
                        // The upstream Favorites group closed with the
                        // list's 22dp group gap; this section is one lazy
                        // item, so the gap rides on the section itself.
                        modifier = Modifier.padding(bottom = MinusGroupGap),
                        verticalArrangement =
                            Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                    ) {
                        // The header is an official segmented list item, so
                        // pressing it morphs the corners instead of only
                        // rippling.
                        LsexSegmentedItem(
                            index = 0,
                            count = if (favoritesExpanded) favoriteSegments else 1,
                            onClick = { favoritesExpanded = !favoritesExpanded },
                                            leading = {
                                MinusLeadingIconSpaced(
                                    MaterialSymbols.OutlinedFilled.Star,
                                    false,
                                )
                            },
                            supporting = {
                                Text(
                                    strings.savedCount.fill(favoriteCount),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme
                                        .onSurfaceVariant,
                                )
                            },
                            trailing = {
                                PillChevron(
                                    icon = if (favoritesExpanded) {
                                        MaterialSymbols.Outlined.Expand_less
                                    } else {
                                        MaterialSymbols.Outlined.Expand_more
                                    },
                                )
                            },
                        ) {
                            Text(
                                strings.favoriteDevices,
                                style = MaterialTheme.typography
                                    .bodyMediumEmphasized,
                            )
                        }
                        LsexExpandableSection(expanded = favoritesExpanded) {
                            Column(
                                verticalArrangement =
                                    Arrangement.spacedBy(
                                        ListItemDefaults.SegmentedGap,
                                    ),
                            ) {
                                settings.favoriteDevices.forEachIndexed { rowIndex, fav ->
                                    MinusTile(
                                        minusGroupShape(
                                            index = rowIndex + 1,
                                            count = favoriteSegments,
                                        ),
                                    ) {
                                        Row(
                                            // The chip needs 36 − 40/2 = 16dp;
                                            // the icon buttons need 12dp
                                            // because their 48dp touch ring
                                            // adds 4dp. Both circles then share
                                            // the row's corner arc centre, and
                                            // 12dp vertical makes the row 72dp
                                            // (2 × the 36dp corner).
                                            Modifier.padding(
                                                start = 16.dp,
                                                end = 12.dp,
                                                top = 12.dp,
                                                bottom = 12.dp,
                                            ),
                                            verticalAlignment =
                                                Alignment.CenterVertically,
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = MaterialTheme.colorScheme
                                                    .tertiaryContainer,
                                                modifier = Modifier.size(40.dp),
                                            ) {
                                                Box(
                                                    contentAlignment =
                                                        Alignment.Center,
                                                ) {
                                                    Icon(
                                                        avatarIcon(fav.avatar)
                                                            ?: deviceIcon(
                                                                fav.deviceType
                                                                    ?.let { n ->
                                                                        DeviceType
                                                                            .entries
                                                                            .firstOrNull {
                                                                                it.name == n
                                                                            }
                                                                    },
                                                            ),
                                                        contentDescription = null,
                                                        tint = MaterialTheme
                                                            .colorScheme
                                                            .onTertiaryContainer,
                                                        modifier = Modifier
                                                            .size(20.dp),
                                                    )
                                                }
                                            }
                                            Spacer(Modifier.width(12.dp))
                                            Column(Modifier.weight(1f)) {
                                                Text(
                                                    fav.alias,
                                                    style = MaterialTheme
                                                        .typography.bodyMedium,
                                                    maxLines = 1,
                                                    overflow =
                                                        TextOverflow.Ellipsis,
                                                )
                                                Text(
                                                    listOfNotNull(
                                                        fav.deviceModel
                                                            ?.takeIf {
                                                                it.isNotBlank()
                                                            },
                                                        fav.deviceType,
                                                    ).joinToString(" · ")
                                                        .ifEmpty { "—" },
                                                    style = MaterialTheme
                                                        .typography.bodySmall,
                                                    color = MaterialTheme
                                                        .colorScheme
                                                        .onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow =
                                                        TextOverflow.Ellipsis,
                                                )
                                            }
                                            LsexIconButton(
                                                onClick = {
                                                    favoriteDetail = fav
                                                },
                                            ) {
                                                Icon(
                                                    MaterialSymbols.Outlined.Info,
                                                    contentDescription = strings.details,
                                                )
                                            }
                                            LsexIconButton(
                                                onClick = {
                                                    controller.toggleFavorite(
                                                        fav.fingerprint,
                                                    )
                                                },
                                            ) {
                                                Icon(
                                                    MaterialSymbols.OutlinedFilled
                                                        .Close,
                                                    contentDescription =
                                                        strings.removeFavorite,
                                                )
                                            }
                                        }
                                    }
                                }
                                legacyFavorites.forEachIndexed { rowIndex, fingerprint ->
                                    MinusTile(
                                        minusGroupShape(
                                            index = settings.favoriteDevices.size +
                                                rowIndex + 1,
                                            count = favoriteSegments,
                                        ),
                                    ) {
                                        Row(
                                            // The chip needs 36 − 40/2 = 16dp;
                                            // the icon buttons need 12dp
                                            // because their 48dp touch ring
                                            // adds 4dp. Both circles then share
                                            // the row's corner arc centre, and
                                            // 12dp vertical makes the row 72dp
                                            // (2 × the 36dp corner).
                                            Modifier.padding(
                                                start = 16.dp,
                                                end = 12.dp,
                                                top = 12.dp,
                                                bottom = 12.dp,
                                            ),
                                            verticalAlignment =
                                                Alignment.CenterVertically,
                                        ) {
                                            MinusLeadingIcon(
                                                MaterialSymbols.OutlinedFilled
                                                    .Star,
                                                false,
                                            )
                                            Spacer(Modifier.width(16.dp))
                                            Column(Modifier.weight(1f)) {
                                                Text(strings.unknownDevice,
                                                    style = MaterialTheme
                                                        .typography.bodyMedium,
                                                )
                                                Text(
                                                    fingerprint.take(20) + "…",
                                                    style = MaterialTheme
                                                        .typography.bodySmall,
                                                    color = MaterialTheme.colorScheme
                                                        .onSurfaceVariant,
                                                )
                                            }
                                            LsexIconButton(
                                                onClick = {
                                                    controller.toggleFavorite(
                                                        fingerprint,
                                                    )
                                                },
                                            ) {
                                                Icon(
                                                    MaterialSymbols.OutlinedFilled
                                                        .Close,
                                                    contentDescription =
                                                        strings.removeFavorite,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                }
            }
        }
        // About → share: a page of THIS stack, so it gets the same push
        // transition and the same back handling as every other Settings
        // page. It used to be a dialog with its own slide.
        entry<SettingsRoute.ShareApp>(swipeDismiss = navSwipeDismiss) {
            ShareAppContent(onDismiss = { backStack.removeLastOrNull() })
        }
    }


    if (showAvatarPicker) {
        AvatarPickerDialog(
            current = settings.avatar,
            onDismiss = { showAvatarPicker = false },
            onPick = { avatarId ->
                controller.updateSettings(settings.copy(avatar = avatarId))
                showAvatarPicker = false
            },
        )
    }
    connDialog?.let { kind ->
        ConnectionSettingsDialog(
            controller = controller,
            settings = settings,
            kind = kind,
            onDismiss = { connDialog = null },
        )
    }
    favoriteDetail?.let { fav ->
        FavoriteDetailDialog(
            favorite = fav,
            onUnfavorite = {
                controller.toggleFavorite(fav.fingerprint)
                favoriteDetail = null
            },
            onDismiss = { favoriteDetail = null },
        )
    }
}

/**
 * The pinned title band of a Settings page: the root page shows its
 * title, a subpage shows a back button next to it.
 *
 * It lives OUTSIDE the list (see [SettingsPage]), so it stays put while
 * the groups scroll under it and the back arrow is always reachable.
 */
/**
 * A ROOT page title band: [LsexPageHeader] with the page background as its
 * resting colour and [LsexPageTitle] for the text. Subpages get the large
 * collapsing bar from [LsexSubPageScaffold] instead.
 */
@Composable
private fun PageHeader(
    title: String,
    scrolled: Boolean = false,
) {
    LsexPageHeader(
        scrolled = scrolled,
        containerColor = pageBackground(),
    ) {
        LsexPageTitle(title)
    }
}

/** One confirmation dialog for every destructive clear action. */
@Composable
private fun LsexConfirmDialog(
    title: String,
    text: String,
    confirmLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(text) },
        confirmButton = {
            LsexButton(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError,
                ),
            ) { Text(confirmLabel) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}

/** Details for a remembered favorite (Settings → Favorites). */
@Composable
private fun FavoriteDetailDialog(
    favorite: FavoriteDevice,
    onUnfavorite: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    val info = favorite
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                avatarIcon(info.avatar) ?: deviceIcon(
                    info.deviceType?.let { n ->
                        DeviceType.entries.firstOrNull { it.name == n }
                    },
                ),
                contentDescription = null,
            )
        },
        title = { Text(info.alias) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                info.deviceModel?.takeIf { it.isNotBlank() }?.let {
                    InfoRow(strings.model, it)
                }
                info.deviceType?.let { InfoRow(strings.type, it) }
                Column {
                    Text(strings.fingerprint,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        info.fingerprint.chunked(16).joinToString(" "),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                if (info.lastSeenMillis > 0) {
                    InfoRow(strings.lastSeen, formatDate(info.lastSeenMillis))
                }
            }
        },
        confirmButton = {
            LsexButton(onClick = onDismiss) { Text(strings.done) }
        },
        dismissButton = {
            TextButton(onClick = onUnfavorite) { Text(strings.unfavorite) }
        },
    )
}
@Composable
private fun InfoChip(text: String) {
    Surface(
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface,
    ) {
        Text(
            text,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}
/** Position corners for a segmented list (Minus anatomy): 36dp outer, 4dp inner. */
private fun historyTileShape(index: Int, count: Int): RoundedCornerShape =
    minusGroupShape(index = index, count = count)

/** One circular action button behind a swipe-revealed row (mockup style). */
@Composable
private fun SwipeActionButton(
    container: Color,
    content: Color,
    icon: ImageVector,
    description: String,
    onClick: () -> Unit,
) {
    // Circular swipe action, sized to match the row's leading icon chip
    // (a 40dp circle with a 20dp glyph). The reveal row is centered
    // vertically, so a fixed-size circle no longer needs the explicit
    // measured row height that fillMaxHeight() required. Still a Surface
    // rather than the official IconButton, which pins its own size.
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = container,
        modifier = Modifier.size(40.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                icon,
                contentDescription = description,
                tint = content,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun HistoryRow(
    entry: HistoryEntry,
    index: Int,
    count: Int,
    onOpen: (() -> Unit)? = null,
    onInstall: (() -> Unit)? = null,
    onResend: (() -> Unit)? = null,
    onCopy: (() -> Unit)? = null,
    onRemove: () -> Unit,
    onDeleteFile: (() -> Unit)? = null,
    hintSwipe: Boolean = false,
) {
    if (!prefersSwipeActions()) {
        // Pointer platforms: actions stay visible on the tile, and
        // the row's click runs its primary action.
        HistoryRowItem(
            entry = entry,
            index = index,
            count = count,
            onOpen = onOpen,
            onInstall = onInstall,
            onResend = onResend,
            onCopy = onCopy,
            onRemove = onRemove,
            showActions = true,
            onClick = onOpen ?: onInstall ?: onResend ?: onCopy,
        )
        return
    }
    // Touch: a left swipe reveals the mockup's circular action buttons —
    // remove-entry, the row's primary action (open / install / resend),
    // and for received files a red delete that removes the file itself.
    // (v0.8.0 shipped History with NO slide options at all.)
    val hasPrimary = onOpen != null || onInstall != null || onResend != null || onCopy != null
    val actionCount = 1 + (if (hasPrimary) 1 else 0) + (if (onDeleteFile != null) 1 else 0)
    val density = LocalDensity.current
    // UDYAT's measured geometry (its latest list fix, ported): the
    // item measures its own height for the buttons, the button
    // cluster measures its own width, and the open anchor is the
    // cluster width + the 2dp gap between the item and the first
    // button. The constructor anchors use the computed cluster size
    // (48dp buttons, 2dp gaps) so they exist from the first frame.
    var itemHeightPx by remember { mutableStateOf(0) }
    var revealWidthPx by remember { mutableStateOf(0f) }
    val revealPx = with(density) { (actionCount * 50).dp.toPx() }
    val state = remember {
        AnchoredDraggableState(
            initialValue = 0,
            anchors = DraggableAnchors {
                0 at 0f
                1 at -revealPx
            },
        )
    }
    LaunchedEffect(revealWidthPx) {
        if (revealWidthPx > 0f) {
            state.updateAnchors(DraggableAnchors {
                0 at 0f
                1 at -(revealWidthPx + with(density) { 2.dp.toPx() })
            })
        }
    }
    if (hintSwipe) {
        // First-run tour: the row peeks its actions open and shut
        // until the user double-taps the placeholder away.
        LaunchedEffect(Unit) {
            while (true) {
                delay(900)
                state.animateTo(1, tween(550))
                delay(1200)
                state.animateTo(0, tween(550))
                delay(600)
            }
        }
    }
    val scope = rememberCoroutineScope()
    Box(
        Modifier
            .fillMaxWidth()
            .clip(lsexSegmentedShapes(index, count).shape),
    ) {
        Box(Modifier.matchParentSize(), contentAlignment = Alignment.CenterEnd) {
            Row(
                Modifier
                    .then(
                        if (itemHeightPx > 0) {
                            Modifier.height(with(density) { itemHeightPx.toDp() })
                        } else {
                            Modifier
                        },
                    )
                    .onSizeChanged { revealWidthPx = it.width.toFloat() },
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
            SwipeActionButton(
                container = MaterialTheme.colorScheme.tertiaryContainer,
                content = MaterialTheme.colorScheme.onTertiaryContainer,
                icon = MaterialSymbols.Outlined.Close,
                description = "Remove from history",
            ) {
                scope.launch { state.snapTo(0) }
                onRemove()
            }
            if (hasPrimary) {
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.tertiaryContainer,
                    content = MaterialTheme.colorScheme.onTertiaryContainer,
                    icon = when {
                        onInstall != null -> MaterialSymbols.Outlined.System_update
                        onCopy != null -> MaterialSymbols.Outlined.Content_copy
                        else -> MaterialSymbols.Outlined.Logout
                    },
                    description = when {
                        onOpen != null -> "Open file"
                        onInstall != null -> "Install this package"
                        onCopy != null -> "Copy text"
                        else -> "Resend"
                    },
                ) {
                    scope.launch { state.snapTo(0) }
                    (onOpen ?: onInstall ?: onResend ?: onCopy)?.invoke()
                }
            }
            if (onDeleteFile != null) {
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.error,
                    content = MaterialTheme.colorScheme.onError,
                    icon = MaterialSymbols.Outlined.Delete,
                    description = "Delete the received file",
                ) {
                    scope.launch { state.snapTo(0) }
                    onDeleteFile()
                }
            }
            }
        }
        HistoryRowItem(
            entry = entry,
            index = index,
            count = count,
            onOpen = onOpen,
            onInstall = onInstall,
            onResend = onResend,
            onCopy = onCopy,
            onRemove = onRemove,
            showActions = false,
            modifier = Modifier
                .fillMaxWidth()
                .onSizeChanged { itemHeightPx = it.height }
                .offset {
                    val off = state.offset
                    IntOffset(if (off.isNaN()) 0 else off.roundToInt(), 0)
                }
                .anchoredDraggable(state, Orientation.Horizontal),
            onClick = {
                if (state.currentValue == 1) {
                    scope.launch { state.snapTo(0) }
                } else if (onOpen == null && onInstall == null && onResend == null) {
                    // A text entry's primary action is copying it.
                    onCopy?.invoke()
                }
            },
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun HistoryRowItem(
    entry: HistoryEntry,
    index: Int,
    count: Int,
    onOpen: (() -> Unit)?,
    onInstall: (() -> Unit)?,
    onResend: (() -> Unit)?,
    onCopy: (() -> Unit)?,
    onRemove: () -> Unit,
    showActions: Boolean,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
    val strings = LocalStrings.current
    LsexSegmentedItem(
        index = index,
        count = count,
        modifier = modifier,
        onClick = onClick,
        leading = {
            // Settings-page treatment: history entries ride their
            // download / send glyph on a circular chip too, matching the
            // History header above.
            MinusLeadingIcon(
                if (entry.incoming) {
                    MaterialSymbols.Outlined.Download
                } else {
                    MaterialSymbols.Outlined.Send
                },
                active = false,
            )
        },
        supporting = {
            Text(
                "${entry.peerAlias} · ${formatSize(entry.size)}",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        },
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showActions) {
                    if (onInstall != null) {
                        LsexIconButton(onClick = onInstall) {
                            Icon(
                                MaterialSymbols.Outlined.System_update,
                                contentDescription = strings.installPackage,
                                tint = MaterialTheme.colorScheme.tertiary,
                            )
                        }
                    }
                    if (onOpen != null) {
                        LsexIconButton(onClick = onOpen) {
                            Icon(
                                MaterialSymbols.Outlined.Open_in_new,
                                contentDescription = strings.openFile,
                                tint = MaterialTheme.colorScheme.tertiary,
                            )
                        }
                    }
                    if (onResend != null) {
                        LsexIconButton(onClick = onResend) {
                            Icon(
                                MaterialSymbols.Outlined.Send,
                                contentDescription = strings.stageForResending,
                                tint = MaterialTheme.colorScheme.tertiary,
                            )
                        }
                    }
                    if (onCopy != null) {
                        LsexIconButton(onClick = onCopy) {
                            Icon(
                                MaterialSymbols.Outlined.Content_copy,
                                contentDescription = strings.copyText,
                                tint = MaterialTheme.colorScheme.tertiary,
                            )
                        }
                    }
                    LsexIconButton(onClick = onRemove) {
                        Icon(
                            MaterialSymbols.Outlined.Close,
                            contentDescription = strings.removeFromHistory,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                Icon(
                    if (entry.success) {
                        MaterialSymbols.Outlined.Check_circle
                    } else {
                        MaterialSymbols.Outlined.Error
                    },
                    contentDescription = null,
                    tint = if (entry.success) {
                        MaterialTheme.colorScheme.tertiary
                    } else {
                        MaterialTheme.colorScheme.error
                    },
                )
            }
        },
    ) {
        Text(
            entry.fileName,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}



private fun deviceTypeOf(name: String?): DeviceType? =
    name?.let { runCatching { DeviceType.valueOf(it) }.getOrNull() }

// ── Outbox (persistent sends: global + per-file retry) ─────────────────────
/** One peer's sends: active jobs and finished jobs share a single card. */
private data class DeviceTransferGroup(
    val identity: String,
    val label: String,
    val activeJobs: List<OutboxJob>,
    val finishedJobs: List<OutboxJob>,
)

private fun groupJobsByDevice(jobs: List<OutboxJob>): List<DeviceTransferGroup> =
    jobs.groupBy { it.targetIdentity }.map { (identity, list) ->
        // A job whose files are all DONE is finished for display even if
        // the outbox hasn't flipped its own `finished` flag yet.
        fun done(job: OutboxJob): Boolean =
            job.finished ||
                (job.files.isNotEmpty() && job.files.all { it.status == TransferStatus.DONE })
        DeviceTransferGroup(
            identity = identity,
            label = list.last().targetAlias,
            activeJobs = list.filter { !done(it) },
            finishedJobs = list.filter { done(it) },
        )
    }

/** Outer corner of a file row nested 16dp inside a 36dp card: 36 − 16 = 20dp. */
private val OutboxFileOuterCorner = lsexInnerCorner(LsexCornerCard, 16.dp)

/** Segmented file-row shape: 20dp at the group's ends, 4dp at inner seams. */
private fun outboxFileShape(index: Int, count: Int): RoundedCornerShape =
    RoundedCornerShape(
        topStart = if (index == 0) OutboxFileOuterCorner else LsexCornerSeam,
        topEnd = if (index == 0) OutboxFileOuterCorner else LsexCornerSeam,
        bottomStart = if (index == count - 1) OutboxFileOuterCorner else LsexCornerSeam,
        bottomEnd = if (index == count - 1) OutboxFileOuterCorner else LsexCornerSeam,
    )

/**
 * One device's transfer as ONE card: every job aimed at the same peer is
 * merged into one surface instead of one near-identical card per file.
 * The file rows sit 16dp in, so they take `36 − 16 = 20` and stay
 * concentric with this card's edge.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun DeviceTransferCard(
    controller: LocalSendController,
    group: DeviceTransferGroup,
    finished: Boolean,
    showDeviceLabel: Boolean,
) {
    val strings = LocalStrings.current
    val jobs = if (finished) group.finishedJobs else group.activeJobs
    val files = jobs.flatMap { it.files }
    val totalBytes = files.sumOf { it.size }
    val doneCount = files.count { it.status == TransferStatus.DONE }
    val failedCount = files.count { it.status == TransferStatus.FAILED }
    val inFlight = files.any { it.status == TransferStatus.ACTIVE }
    val summary = when {
        finished -> strings.sentFilesSummary.fill(files.size, formatSize(totalBytes))
        failedCount > 0 -> strings.sentProgressFailed.fill(doneCount, files.size, failedCount)
        else -> strings.sentProgress.fill(doneCount, files.size)
    }
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(LsexCornerCard),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ),
    ) {
        Column(
            // The action row closes the card on its 36dp bottom corner:
            // compensate the buttons' 48dp touch ring (see
            // MinusCardButtonPadding) so the visible inset stays 16dp.
            Modifier.padding(MinusCardButtonPadding),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showDeviceLabel) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            group.label,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            summary,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                } else {
                    // Per-device sheet: the state lives in the card header
                    // (instead of a section title above the card).
                    Text(
                        if (finished) strings.completed else strings.sending,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                if (!finished && jobs.any { it.chunked }) {
                    InfoChip(strings.resumable)
                }
                if (finished || !inFlight) {
                    LsexIconButton(
                        onClick = { jobs.forEach { controller.dismissOutboxJob(it.id) } },
                    ) {
                        Icon(
                            MaterialSymbols.Outlined.Close,
                            contentDescription = strings.remove,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            val fileEntries = jobs.flatMap { job ->
                job.files.map { file -> job to file }
            }
            Column(verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)) {
                fileEntries.forEachIndexed { index, (job, file) ->
                    val enabled = job.files.none { it.status == TransferStatus.ACTIVE }
                    OutboxFileRow(
                        controller = controller,
                        job = job,
                        file = file,
                        enabled = enabled,
                        shape = outboxFileShape(index, fileEntries.size),
                    )
                }
            }
            if (!finished) {
                jobs.forEach { job ->
                    OutboxJobActions(controller, job)
                }
            }
        }
    }
}

/** Primary job controls (pin, pause/resume/retry/cancel) kept inside the card. */
@Composable
private fun OutboxJobActions(
    controller: LocalSendController,
    job: OutboxJob,
) {
    val strings = LocalStrings.current
    var pin by remember(job.id) { mutableStateOf("") }
    if (job.needsPin) {
        OutlinedTextField(
            value = pin,
            onValueChange = { pin = it },
            label = { Text(strings.pin) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        LsexButton(
            onClick = { controller.retryOutboxJob(job.id, pin) },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(strings.retryWithPin) }
    }
    val active = job.files.any { it.status == TransferStatus.ACTIVE }
    val stalled = !job.paused && !active &&
        job.files.any { it.status == TransferStatus.WAITING }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        when {
            job.paused || stalled -> LsexButton(
                onClick = { controller.resumeOutboxJob(job.id) },
            ) {
                Icon(MaterialSymbols.Outlined.Play_arrow, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(strings.resume)
            }
            active -> {
                LsexOutlinedButton(onClick = { controller.pauseOutboxJob(job.id) }) {
                    Icon(MaterialSymbols.Outlined.Pause, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(strings.pause)
                }
                LsexOutlinedButton(onClick = { controller.cancelSend() }) {
                    Text(strings.cancelSend)
                }
            }
            job.files.any { it.status != TransferStatus.DONE } ->
                LsexOutlinedButton(onClick = { controller.retryOutboxJob(job.id) }) {
                    Icon(MaterialSymbols.Outlined.Replay, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(strings.retry)
                }
        }
    }
    if (job.paused) {
        Text(
            strings.pausedChunkedNote,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/**
 * One file of a send job as its OWN card (Ernest's sending-view request):
 * progress bar plus a quick cancel while it's the file in flight.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun OutboxFileRow(
    controller: LocalSendController,
    job: OutboxJob,
    file: OutboxFile,
    enabled: Boolean,
    shape: RoundedCornerShape,
) {
    val strings = LocalStrings.current
    Surface(
        // Nested in [DeviceTransferCard]'s 16dp-padded column: group ends
        // take the concentric 20dp corner, inner seams 4dp ([LsexCornerSeam]).
        shape = shape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        file.displayPath ?: file.name,
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        when (file.status) {
                            TransferStatus.DONE -> formatSize(file.size)
                            TransferStatus.WAITING -> "${strings.waiting} · ${formatSize(file.size)}"
                            TransferStatus.CANCELLED -> "${strings.cancelled} · ${formatSize(file.size)}"
                            else ->
                                "${formatSize(file.confirmedBytes)} / ${formatSize(file.size)}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                when (file.status) {
                    TransferStatus.DONE -> Icon(
                        MaterialSymbols.Outlined.Check_circle,
                        contentDescription = strings.done,
                        tint = MaterialTheme.colorScheme.tertiary,
                    )
                    TransferStatus.FAILED -> if (enabled) {
                        LsexIconButton(
                            onClick = { controller.retryOutboxFile(job.id, file.fileId) },
                        ) {
                            Icon(
                                MaterialSymbols.Outlined.Replay,
                                contentDescription = strings.retryThisFile,
                                tint = MaterialTheme.colorScheme.error,
                            )
                        }
                    } else {
                        Icon(
                            MaterialSymbols.Outlined.Error,
                            contentDescription = strings.failed,
                            tint = MaterialTheme.colorScheme.error,
                        )
                    }
                    TransferStatus.ACTIVE -> {
                        ContainedLoadingIndicator(Modifier.size(20.dp))
                        LsexIconButton(onClick = { controller.cancelSend() }) {
                            Icon(
                                MaterialSymbols.Outlined.Close,
                                contentDescription = strings.cancelThisSend,
                                tint = MaterialTheme.colorScheme.error,
                            )
                        }
                    }
                    else -> Unit
                }
            }
            if (file.status == TransferStatus.ACTIVE ||
                (file.confirmedBytes > 0 && file.status != TransferStatus.DONE)
            ) {
                LinearProgressIndicator(
                    progress = {
                        if (file.size > 0) {
                            (file.confirmedBytes.toFloat() / file.size).coerceIn(0f, 1f)
                        } else {
                            0f
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (file.status == TransferStatus.FAILED) {
                file.lastError?.let { error ->
                    Text(
                        error,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
        }
    }
}
@Composable
private fun QrCode(content: String) {
    val matrix = remember(content) {
        runCatching {
            com.google.zxing.qrcode.QRCodeWriter().encode(
                content, com.google.zxing.BarcodeFormat.QR_CODE, 0, 0,
            )
        }.getOrNull()
    }
    val dark = MaterialTheme.colorScheme.onSurface
    Surface(
        // The QR plate is 20dp: nested in a 36dp card behind a 16dp
        // padding that is `36 − 16 = 20` (the concentric rule). Where
        // the plate floats on the page instead of inside a card, the
        // same 20dp simply reads as the plate's own roundness.
        shape = RoundedCornerShape(lsexInnerCorner(LsexCornerCard, 16.dp)),
        color = Color.White,
        modifier = Modifier.size(176.dp),
    ) {
        Canvas(Modifier.fillMaxSize().padding(10.dp)) {
            matrix?.let { m ->
                val cell = size.minDimension / m.width
                for (x in 0 until m.width) {
                    for (y in 0 until m.height) {
                        if (m[x, y]) {
                            drawRect(
                                color = Color.Black,
                                topLeft = androidx.compose.ui.geometry.Offset(x * cell, y * cell),
                                size = androidx.compose.ui.geometry.Size(cell, cell),
                            )
                        }
                    }
                }
            }
        }
    }
}
@Composable
private fun IncomingOfferDialog(controller: LocalSendController, offer: IncomingOffer) {
    val strings = LocalStrings.current
    var checked by remember(offer.sessionId) {
        mutableStateOf(offer.files.map { it.id }.toSet())
    }
    AlertDialog(
        onDismissRequest = { controller.respondOffer(null) },
        icon = {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(
                    MaterialSymbols.Outlined.Download,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp),
                )
            }
        },
        title = { Text(strings.wantsToSend.fill(offer.peer.alias)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                offer.files.forEach { file ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = file.id in checked,
                            onCheckedChange = { on ->
                                checked = if (on) checked + file.id else checked - file.id
                            },
                        )
                        Column {
                            Text(
                                file.fileName,
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                formatSize(file.size),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    strings.totalFrom.fill(formatSize(offer.totalSize), offer.peerIp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            LsexButton(
                onClick = { controller.respondOffer(checked) },
                enabled = checked.isNotEmpty(),
            ) { Text(strings.accept) }
        },
        dismissButton = {
            TextButton(onClick = { controller.respondOffer(null) }) { Text(strings.decline) }
        },
    )
}
@Composable
private fun TextMessageDialog(
    target: DiscoveredDevice?,
    initialText: String = "",
    onDismiss: () -> Unit,
    onSend: (String) -> Unit,
) {
    val strings = LocalStrings.current
    var text by remember { mutableStateOf(initialText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(
                    MaterialSymbols.Outlined.Chat,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp),
                )
            }
        },
        title = { Text(strings.sendText) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(strings.message) },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (target == null) {
                    Text(strings.pickDeviceFirst,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
        },
        confirmButton = {
            LsexButton(
                onClick = { onSend(text) },
                enabled = target != null && text.isNotBlank(),
            ) { Text(strings.sendLabel) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}
@Composable
private fun IpAddressDialog(
    onDismiss: () -> Unit,
    onProbe: (String) -> Unit,
) {
    val strings = LocalStrings.current
    var ip by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(
                    MaterialSymbols.Outlined.Lan,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp),
                )
            }
        },
        title = { Text(strings.addIpAddress) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = ip,
                    onValueChange = { ip = it },
                    label = { Text(strings.ipAddressHint) },
                    placeholder = { Text("192.168.1.50") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(strings.deviceAppearsNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            LsexButton(
                onClick = { onProbe(ip.trim()) },
                enabled = ip.isNotBlank(),
            ) { Text(strings.add) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}
@Composable
private fun DeviceInfoDialog(
    device: DiscoveredDevice,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    val info = device.info
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(
                    deviceIcon(info.deviceType),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp),
                )
            }
        },
        title = { Text(info.alias) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                InfoRow(strings.model, info.deviceModel ?: "—")
                InfoRow(strings.type, deviceTypeLabel(info.deviceType, strings) ?: "—")
                InfoRow(strings.address, "${device.ip}:${info.port}")
                InfoRow("Protocol", "${info.version} (${info.protocol})")
                InfoRow("Web share", if (info.download) "Available" else "Off")
                Text(strings.fingerprint,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.tertiary,
                )
                Text(
                    device.fingerprint.chunked(16).joinToString(" "),
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        },
        confirmButton = {
            LsexButton(onClick = onDismiss) { Text(strings.done) }
        },
        dismissButton = {
            TextButton(onClick = onToggleFavorite) {
                Text(if (isFavorite) "Unfavorite" else "Favorite")
            }
        },
    )
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.width(84.dp),
        )
        Text(value, style = MaterialTheme.typography.bodyMedium)
    }
}
@Composable
private fun TroubleshootDialog(onDismiss: () -> Unit) {
    val strings = LocalStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.troubleshootDiscovery) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(strings.bulletSameWifi)
                Text("• Allow LSEx through the firewall: UDP 224.0.0.167:53317 for discovery and TCP 53317 for transfers.")
                Text(strings.bulletVpn)
                Text(strings.bulletKeepAwake)
                Text("• As a fallback, add the device by IP address (its address is shown on its Receive screen).")
            }
        },
        confirmButton = {
            LsexButton(onClick = onDismiss) { Text(strings.ok) }
        },
    )
}
/**
 * Ernest's progress rule (v0.10.0): every bar is the SOLID MD3E
 * LinearProgressIndicator — except while a received file is being
 * checked (VERIFYING), which keeps the wavy one, like UDYAT's
 * completed-file check.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun TransferProgressBar(progress: FileProgress, modifier: Modifier = Modifier) {
    if (progress.status == TransferStatus.VERIFYING) {
        LinearWavyProgressIndicator(
            progress = { progress.fraction },
            modifier = modifier,
        )
    } else {
        LinearProgressIndicator(
            progress = { progress.fraction },
            modifier = modifier,
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun FileProgressRow(progress: FileProgress) {
    val strings = LocalStrings.current
    Column(Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                progress.fileName,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            when (progress.status) {
                TransferStatus.DONE -> Icon(
                    MaterialSymbols.Outlined.Check_circle,
                    contentDescription = strings.done,
                    tint = MaterialTheme.colorScheme.tertiary,
                )
                TransferStatus.FAILED, TransferStatus.CANCELLED -> Icon(
                    MaterialSymbols.Outlined.Error,
                    contentDescription = strings.failed,
                    tint = MaterialTheme.colorScheme.error,
                )
                else -> Text(
                    "${formatSize(progress.done)} / ${formatSize(progress.total)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        if (progress.status == TransferStatus.ACTIVE ||
            progress.status == TransferStatus.WAITING ||
            progress.status == TransferStatus.VERIFYING
        ) {
            TransferProgressBar(progress, Modifier.fillMaxWidth())
        }
    }
}
private fun deviceIcon(type: DeviceType?): ImageVector = when (type) {
    DeviceType.mobile -> MaterialSymbols.Outlined.Phone_android
    DeviceType.web -> MaterialSymbols.Outlined.Language
    else -> MaterialSymbols.Outlined.Computer
}
private fun deviceTypeLabel(type: DeviceType?, strings: UiStrings): String? = when (type) {
    DeviceType.mobile -> strings.deviceTypeMobile
    DeviceType.desktop -> strings.desktop
    DeviceType.web -> strings.deviceTypeWeb
    DeviceType.headless -> strings.deviceTypeHeadless
    DeviceType.server -> strings.server
    null -> null
}

private fun formatSize(bytes: Long): String = when {
    bytes < 1024 -> "$bytes B"
    bytes < 1024 * 1024 -> "${bytes / 1024} KB"
    bytes < 1024 * 1024 * 1024 -> "${"%.1f".format(bytes / 1024.0 / 1024.0)} MB"
    else -> "${"%.2f".format(bytes / 1024.0 / 1024.0 / 1024.0)} GB"
}
@Composable
private fun ConnectivityTile(
    icon: ImageVector,
    label: String,
    active: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    Card(
        onClick = onClick,
        modifier = modifier.height(76.dp),
        shape = RoundedCornerShape(LsexCornerCard),
        colors = CardDefaults.cardColors(
            containerColor = if (active) scheme.tertiaryContainer else scheme.surfaceContainerHigh,
            contentColor = if (active) scheme.onTertiaryContainer else scheme.onSurface,
        ),
    ) {
        Column(
            Modifier.fillMaxSize().padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = if (active) scheme.onTertiaryContainer else scheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp),
            )
            Spacer(Modifier.height(5.dp))
            Text(label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

// ── Avatars (Settings picker; default = the device-type glyph) ────────────

private fun avatarIcon(id: String?): ImageVector? = when (id) {
    "person" -> MaterialSymbols.Outlined.Person
    "rocket" -> MaterialSymbols.Outlined.Rocket_launch
    "pets" -> MaterialSymbols.Outlined.Pets
    "bolt" -> MaterialSymbols.Outlined.Bolt
    "toy" -> MaterialSymbols.Outlined.Smart_toy
    "game" -> MaterialSymbols.Outlined.Sports_esports
    "music" -> MaterialSymbols.Outlined.Music_note
    "flight" -> MaterialSymbols.Outlined.Flight
    "car" -> MaterialSymbols.Outlined.Directions_car
    "coffee" -> MaterialSymbols.Outlined.Coffee
    "heart" -> MaterialSymbols.Outlined.Favorite
    "eco" -> MaterialSymbols.Outlined.Eco
    "terminal" -> MaterialSymbols.Outlined.Terminal
    "star" -> MaterialSymbols.Outlined.Star
    else -> null
}

private val AvatarOptions: List<Pair<String, String>> = listOf(
    "" to "Device icon",
    "person" to "Person",
    "rocket" to "Rocket",
    "pets" to "Pet",
    "bolt" to "Bolt",
    "toy" to "Robot",
    "game" to "Games",
    "music" to "Music",
    "flight" to "Flight",
    "car" to "Car",
    "coffee" to "Coffee",
    "heart" to "Heart",
    "eco" to "Leaf",
    "terminal" to "Terminal",
    "star" to "Star",
)

// ── Share page (Ernest's mockup): devices, split Send, picker grid ────────

/**
 * Position shape for tile (row, col) of the Share picker's [rows]×[cols]
 * grid. The grid is ONE segmented group laid out in two dimensions, so
 * only the grid's four outer corners take [MinusGroupOuterCorner] (36dp);
 * every edge that meets a neighbour is a [MinusGroupInnerCorner] (4dp)
 * seam, exactly like a list group's middle rows.
 */
private fun shareTileShape(
    row: Int,
    col: Int,
    rows: Int = 2,
    cols: Int = 3,
): RoundedCornerShape = RoundedCornerShape(
    topStart = if (row == 0 && col == 0) MinusGroupOuterCorner else MinusGroupInnerCorner,
    topEnd = if (row == 0 && col == cols - 1) MinusGroupOuterCorner else MinusGroupInnerCorner,
    bottomStart = if (row == rows - 1 && col == 0) MinusGroupOuterCorner else MinusGroupInnerCorner,
    bottomEnd = if (row == rows - 1 && col == cols - 1) MinusGroupOuterCorner else MinusGroupInnerCorner,
)

/**
 * One tile of the Share picker grid. Resting geometry is its place in the
 * segmented group ([shareTileShape]); while held down the corners round
 * out to [LsexCornerCard] on the same FastSpatial spring the segmented
 * list rows use for their press morph ([animatedSegmentCorner]), so the
 * tile reacts like a list row instead of only rippling.
 */
@Composable
private fun SharePickerTile(
    label: String,
    icon: ImageVector,
    shape: RoundedCornerShape,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val target: Shape = if (pressed) RoundedCornerShape(LsexCornerCard) else shape
    val animatedShape = animatedSegmentCorner(target)
    Surface(
        shape = animatedShape,
        color = MaterialTheme.colorScheme.surfaceContainer,
        modifier = modifier
            .clip(animatedShape)
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onClick,
            ),
    ) {
        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                icon,
                contentDescription = label,
                modifier = Modifier.size(28.dp),
                tint = MaterialTheme.colorScheme.tertiary,
            )
            Spacer(Modifier.height(6.dp))
            Text(label, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
internal fun ShareScreen(
    controller: LocalSendController,
    settings: AppSettings,
    staged: List<StagedItem>,
    listState: LazyListState = rememberLazyListState(),
    onStagedChange: (List<StagedItem>) -> Unit,
    selectedFingerprints: Set<String>,
    onSelectedChange: (Set<String>) -> Unit,
    onAddByIp: () -> Unit,
    onShowTransfers: () -> Unit,
    onShowDeviceTransfers: (DiscoveredDevice) -> Unit = {},
    onShareViaLink: () -> Unit,
    /**
     * Open the full-screen content picker. The picker is a page of the ROOT
     * stack, not a dialog inside this screen: it has to slide in with the
     * navigation runtime's transition and be popped by the system back
     * button like every other page.
     */
    onOpenPicker: (ContentTab) -> Unit = {},
) {
    val strings = LocalStrings.current
    val devices by controller.devices.collectAsState()
    val scanning by controller.scanning.collectAsState()
    val outbox by controller.outbox.collectAsState()
    val incomingPeer by controller.incomingPeer.collectAsState()
    val incomingProgress by controller.incomingProgress.collectAsState()
    val scope = rememberCoroutineScope()
    var infoDevice by remember { mutableStateOf<DiscoveredDevice?>(null) }
    var editIndex by remember { mutableStateOf(-1) }
    var folderDetail by remember { mutableStateOf<StagedItem.FolderItem?>(null) }
    var showTextComposer by remember { mutableStateOf(false) }
    var selectionExpanded by rememberSaveable { mutableStateOf(true) }
    var confirmClearSelection by remember { mutableStateOf(false) }
    var sendMenuOpen by remember { mutableStateOf(false) }
    val clipboard = rememberClipboardText()

    LaunchedEffect(Unit) { controller.refreshDiscovery() }

    val stagedIds = staged.stagedIds()

    fun toggleFile(file: PickedFile) {
        onStagedChange(staged.togglingFile(file))
    }

    /**
     * Open a staged file: packages go to the built-in installer — an
     * Apps-tile pick is a cache-dir .apks path, and a plain VIEW intent
     * on a file:// path dies with FileUriExposedException (Ernest's
     * "the APK I selected from Apps can't open" report). Everything else
     * opens through the normal viewer.
     */
    fun openStagedFile(file: PickedFile) {
        if (isInstallablePackage(file.name) && installerSupported()) {
            installPackage(file.handle, file.name)
        } else {
            openReceivedFile(file.handle, file.name)
        }
    }

    /**
     * Add a whole picker result at once (v0.12.4): toggling file-by-file
     * rebuilt the list from the SAME stale snapshot for every item, so a
     * multi-pick collapsed to just the last file — Ernest's "media
     * selection returns only one file / selecting another replaces the
     * whole selection" report. Picker results are additive, deduped by
     * handle.
     */
    fun addPicked(picked: List<PickedFile>) {
        val additions = picked
            .distinctBy { it.handle }
            .filter { "file:${it.handle}" !in stagedIds }
            .map { StagedItem.FileItem(it) }
        if (additions.isNotEmpty()) onStagedChange(staged + additions)
    }

    fun toggleFolder(folder: BrowserItem) {
        onStagedChange(staged.togglingFolder(folder))
    }

    suspend fun expandStaged(): Pair<List<PickedFile>, List<String>> {
        val files = mutableListOf<PickedFile>()
        val texts = mutableListOf<String>()
        for (item in staged) {
            when (item) {
                is StagedItem.FileItem -> files += item.file
                is StagedItem.FolderItem -> files += expandBrowserFolder(item.folder)
                is StagedItem.TextItem -> texts += item.text
            }
        }
        return files to texts
    }

    val targets = devices.filter { it.info.fingerprint in selectedFingerprints }

    fun doSend() {
        if (staged.isEmpty() || targets.isEmpty()) return
        scope.launch {
            val (files, texts) = expandStaged()
            if (files.isNotEmpty()) {
                if (targets.size == 1) {
                    controller.sendFiles(targets[0], files)
                } else {
                    controller.sendFilesToTargets(targets, files)
                }
            }
            texts.forEach { text ->
                if (targets.size == 1) {
                    controller.sendText(targets[0], text)
                } else {
                    controller.sendTextToTargets(targets, text)
                }
            }
            onStagedChange(emptyList())
            if (targets.size == 1) {
                onShowDeviceTransfers(targets[0])
            } else {
                onShowTransfers()
            }
        }
    }

    val systemFilePicker = rememberFilePickerLauncher { picked ->
        addPicked(picked)
    }
    val systemFolderPicker = rememberFolderPickerLauncher { picked ->
        addPicked(picked)
    }
    val mediaPicker = rememberMediaPickerLauncher { picked ->
        addPicked(picked)
    }

    // Desktop drop + paste (v0.12.4): files/folders dragged from the
    // OS or pasted with Ctrl+V land in the selection; pasted text with
    // no files in the clipboard stages as a text item instead.
    fun stageDroppedPaths(paths: List<String>) {
        val files = mutableListOf<PickedFile>()
        for (path in paths) {
            if (pathIsDirectory(path)) {
                toggleFolder(
                    BrowserItem(
                        id = "file:$path",
                        name = path.substringAfterLast('/'),
                        isFolder = true,
                        handle = path,
                    ),
                )
            } else {
                pickedFileFromPath(path)?.let { files.add(it) }
            }
        }
        if (files.isNotEmpty()) addPicked(files)
    }
    val pageFocusRequester = remember { FocusRequester() }
    LaunchedEffect(Unit) { pageFocusRequester.requestFocus() }

    // Pull-to-refresh (v0.12.4): pull the page to re-scan for devices,
    // with the official indicator, UDYAT-style. The indicator answers the
    // gesture only — tying it to `scanning` made the first-launch auto
    // scan pop a blob over the wordmark.
    var pullRefreshing by remember { mutableStateOf(false) }
    LaunchedEffect(scanning) { if (!scanning) pullRefreshing = false }
    LaunchedEffect(pullRefreshing) {
        if (!pullRefreshing) return@LaunchedEffect
        // refreshDiscovery flips scanning on asynchronously; if no scan
        // starts (discovery not running), release the indicator.
        delay(800)
        if (!controller.scanning.value) pullRefreshing = false
    }
    val ptrState = rememberPullToRefreshState()
    // The indicator belongs to the scrolling area below the pinned title
    // band, not to the status bar strip: offset it by the band's measured
    // height so it slides out from under the wordmark.
    var headerHeightPx by remember { mutableIntStateOf(0) }
    PullToRefreshBox(
        modifier = Modifier
            .focusRequester(pageFocusRequester)
            .focusable()
            .fileDropTarget { paths -> stageDroppedPaths(paths) }
            .onKeyEvent { event ->
                if (event.type == KeyEventType.KeyDown &&
                    event.isCtrlPressed && event.key == Key.V
                ) {
                    val paths = clipboardFilePaths()
                    if (paths.isNotEmpty()) {
                        stageDroppedPaths(paths)
                        true
                    } else {
                        val text = clipboardTextOrNull()?.trim().orEmpty()
                        if (text.isNotEmpty()) {
                            onStagedChange(
                                staged + StagedItem.TextItem(text),
                            )
                            true
                        } else {
                            false
                        }
                    }
                } else {
                    false
                }
            },
        isRefreshing = pullRefreshing,
        onRefresh = {
            pullRefreshing = true
            controller.refreshDiscovery()
        },
        state = ptrState,
        indicator = {
            PullToRefreshDefaults.LoadingIndicator(
                state = ptrState,
                isRefreshing = pullRefreshing,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(
                        top = with(LocalDensity.current) {
                            headerHeightPx.toDp()
                        },
                    ),
            )
        },
    ) {
    // The wordmark is this page's title band: pinned above the list
    // rather than riding in it, so it holds its place while the page
    // scrolls and only raises a hairline once content moves under it.
    Column(Modifier.fillMaxSize()) {
        LsexPageHeader(
            scrolled = listState.canScrollBackward,
            containerColor = pageBackground(),
            modifier = Modifier.onSizeChanged { headerHeightPx = it.height },
        ) { LsexWordmark() }
        LazyColumn(
            Modifier.fillMaxWidth().weight(1f),
            state = listState,
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 12.dp, bottom = 140.dp,
            ),
            // spacedBy(0) like the Settings list: every item carries its
            // own bottom padding, so the device group's 2dp seams and the
            // 16dp section gaps can coexist (a uniform list spacing
            // cannot do both).
            verticalArrangement = Arrangement.spacedBy(0.dp),
        ) {

        // ── Nearby devices + split Send button ──
        item {
            Row(
                Modifier.padding(bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    strings.nearbyDevices,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f),
                )
                // The official expressive SplitButton: leading = Send,
                // trailing = a toggle whose chevron spins as its menu
                // opens and whose shape morphs to a full pill. The box is
                // the popup's anchor, so the bubble hangs 8dp under the
                // button and its right edge lines up with the chevron's.
                Box {
                    SplitButtonLayout(
                        leadingButton = {
                            SplitButtonDefaults.LeadingButton(
                                onClick = { doSend() },
                                enabled = staged.isNotEmpty() && targets.isNotEmpty(),
                            ) {
                                Icon(MaterialSymbols.Outlined.Send, contentDescription = null)
                                Spacer(Modifier.width(6.dp))
                                Text(strings.sendLabel)
                            }
                        },
                        trailingButton = {
                            SplitButtonDefaults.TrailingButton(
                                checked = sendMenuOpen,
                                onCheckedChange = { sendMenuOpen = it },
                            ) {
                                val chevronRotation by animateFloatAsState(
                                    if (sendMenuOpen) 180f else 0f,
                                )
                                Icon(
                                    MaterialSymbols.Outlined.Expand_more,
                                    contentDescription = strings.moreSendOptions,
                                    modifier = Modifier.graphicsLayer {
                                        rotationZ = chevronRotation
                                    },
                                )
                            }
                        },
                    )
                    LsexMenuPopup(
                        expanded = sendMenuOpen,
                        onDismissRequest = { sendMenuOpen = false },
                    ) {
                        LsexMenuGroup {
                            LsexMenuItem(
                                text = strings.sendToMultiple,
                                onClick = {
                                    sendMenuOpen = false
                                    controller.updateSettings(
                                        settings.copy(multiDeviceSend = !settings.multiDeviceSend),
                                    )
                                    if (settings.multiDeviceSend) {
                                        // Leaving multi mode: collapse the
                                        // target set to at most one device.
                                        onSelectedChange(selectedFingerprints.take(1).toSet())
                                    }
                                },
                                index = 0,
                                count = 3,
                                leadingIcon = {
                                    Icon(MaterialSymbols.Outlined.Devices, contentDescription = null)
                                },
                                trailingIcon = {
                                    if (settings.multiDeviceSend) {
                                        Icon(
                                            MaterialSymbols.Outlined.Check,
                                            contentDescription = strings.on,
                                            tint = MaterialTheme.colorScheme.tertiary,
                                        )
                                    }
                                },
                            )
                            LsexMenuItem(
                                text = strings.sendViaLink,
                                onClick = {
                                    sendMenuOpen = false
                                    onShareViaLink()
                                },
                                index = 1,
                                count = 3,
                                leadingIcon = {
                                    Icon(MaterialSymbols.Outlined.Link, contentDescription = null)
                                },
                            )
                            LsexMenuItem(
                                text = strings.addDeviceByIp,
                                onClick = {
                                    sendMenuOpen = false
                                    onAddByIp()
                                },
                                index = 2,
                                count = 3,
                                leadingIcon = {
                                    Icon(MaterialSymbols.Outlined.Lan, contentDescription = null)
                                },
                            )
                        }
                    }
                }
            }
        }

        // The one persistent indicator: only while nothing has been found
        // yet. Once devices exist, background discovery stays quiet (the
        // list itself is the feedback), and a pull-refresh owns the header
        // indicator instead, so two indicators never show at once.
        val showInlineScanning = scanning && devices.isEmpty() && !pullRefreshing
        item {
            AnimatedVisibility(
                visible = showInlineScanning,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically(),
            ) {
                Row(
                    Modifier.padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    ContainedLoadingIndicator(Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Text(
                        strings.searching,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        // Only after the scan settles: "No devices yet" must not argue with
        // the "searching" row above while discovery is still running.
        if (devices.isEmpty() && !scanning) {
            item {
                Column(Modifier.padding(bottom = 16.dp)) {
                    Text(
                        "No devices yet. Make sure both devices are on the same network.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LsexOutlinedButton(
                        onClick = { controller.refreshDiscovery() },
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(MaterialSymbols.Outlined.Refresh, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(strings.searchAgain)
                    }
                }
            }
        }

        val orderedDevices = devices.sortedByDescending {
            it.info.fingerprint in settings.favorites
        }
        val deviceCount = orderedDevices.size
        // The device rows form ONE JOINED GROUP (Ernest, 2026-11-19):
        // 2dp seams between the cards, seam corners inside, 36dp group
        // ends — the same grouping the Settings lists use. Every row
        // carries its own bottom padding because this list is
        // spacedBy(0), exactly like the Settings list (minusGroupItems).
        itemsIndexed(
            orderedDevices,
            key = { _, device -> device.info.fingerprint },
        ) { index, device ->
            val isSelected = device.info.fingerprint in selectedFingerprints
            // A device counts as "in a transfer" when an outbox job for
            // it has files queued or moving (not just mid-file — between
            // files and while queued count too, or the tap falls through
            // to selection toggling: the v0.8.0 "sometimes won't open"
            // bug), or when we are receiving from it right now.
            val hasActiveTransfer = outbox.any { job ->
                job.targetFingerprint == device.info.fingerprint &&
                    job.files.any {
                        it.status == TransferStatus.ACTIVE ||
                            it.status == TransferStatus.WAITING
                    }
            } || incomingPeer == device.info.fingerprint
            val failedJob = outbox.firstOrNull { job ->
                job.targetFingerprint == device.info.fingerprint && job.hasFailures
            }
            // Live progress with THIS device, drawn behind its card
            // (Ernest's mockup): sending from the outbox job, receiving
            // from the incoming progress attributed to this peer.
            val transferFraction: Float? = when {
                hasActiveTransfer -> {
                    val job = outbox.firstOrNull {
                        it.targetFingerprint == device.info.fingerprint &&
                            it.files.any { f ->
                                f.status == TransferStatus.ACTIVE ||
                                    f.status == TransferStatus.WAITING
                            }
                    }
                    when {
                        job != null -> {
                            val total = job.files.sumOf { it.size }
                            if (total > 0) {
                                (job.files.sumOf { it.confirmedBytes }.toFloat() / total)
                                    .coerceIn(0f, 1f)
                            } else {
                                null
                            }
                        }
                        incomingPeer == device.info.fingerprint -> {
                            val total = incomingProgress.sumOf { it.total }
                            if (total > 0) {
                                (incomingProgress.sumOf { it.done }.toFloat() / total)
                                    .coerceIn(0f, 1f)
                            } else {
                                null
                            }
                        }
                        else -> null
                    }
                }
                else -> null
            }
            Column(
                modifier = Modifier
                    .animateItem(placementSpec = bouncyOffsetSpring())
                    .padding(
                        bottom = if (index == deviceCount - 1) 16.dp else ListItemDefaults.SegmentedGap,
                    ),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                DeviceCard(
                    device = device,
                    isSelected = isSelected,
                    isFavorite = device.info.fingerprint in settings.favorites,
                    position = when {
                        deviceCount == 1 -> DeviceGroupPosition.Standalone
                        index == 0 -> DeviceGroupPosition.GroupFirst
                        index == deviceCount - 1 -> DeviceGroupPosition.GroupLast
                        else -> DeviceGroupPosition.GroupMiddle
                    },
                    transferFraction = transferFraction,
                    onClick = {
                        val hasTransferData = hasActiveTransfer || failedJob != null ||
                            outbox.any {
                                it.targetFingerprint == device.info.fingerprint && !it.finished
                            }
                        when {
                            // A selection is staged: the tap SELECTS the
                            // device as a target (Ernest, v0.12.4) — it
                            // must not open the transfer sheet.
                            staged.isNotEmpty() || !hasTransferData -> {
                                if (settings.multiDeviceSend) {
                                    onSelectedChange(
                                        if (isSelected) {
                                            selectedFingerprints - device.info.fingerprint
                                        } else {
                                            selectedFingerprints + device.info.fingerprint
                                        },
                                    )
                                } else {
                                    onSelectedChange(
                                        if (isSelected) {
                                            emptySet()
                                        } else {
                                            setOf(device.info.fingerprint)
                                        },
                                    )
                                }
                            }
                            // Nothing staged and this device has transfers:
                            // open ITS sheet (the unified sheet is only
                            // reachable through the transfer pill).
                            else -> onShowDeviceTransfers(device)
                        }
                    },
                    onToggleFavorite = { controller.toggleFavorite(device) },
                    onInfo = { infoDevice = device },
                )
                if (failedJob != null) {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(LsexCornerCard))
                            .clickable { onShowDeviceTransfers(device) }
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            MaterialSymbols.Outlined.Error,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(strings.someFilesNeedAttention,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            }
        }

        // ── Share: picker grid (Ernest's mockup tiles) ──
        item {
            Text(
                strings.share,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp),
            )
        }
        item {
            val tiles: List<Triple<String, ImageVector, () -> Unit>> = listOf(
                Triple("Files", MaterialSymbols.Outlined.Description) { systemFilePicker() },
                Triple("Media", MaterialSymbols.Outlined.Image) { mediaPicker() },
                Triple("Folder", MaterialSymbols.Outlined.Folder) { systemFolderPicker() },
                Triple("Browse", MaterialSymbols.Outlined.Folder_open) { onOpenPicker(ContentTab.Files) },
                Triple("Apps", MaterialSymbols.Outlined.Apps) { onOpenPicker(ContentTab.Apps) },
                Triple("Text", MaterialSymbols.Outlined.Chat) { showTextComposer = true },
            )
            Column(Modifier.padding(bottom = 16.dp)) {
                // The six tiles are ONE segmented group laid out in a 3×2
                // grid: 2dp seams between neighbours (SegmentedGap), 36dp
                // outer corners, 4dp seams inside — same as the list groups.
                Column(
                    verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    tiles.chunked(3).forEachIndexed { rowIndex, rowTiles ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                        ) {
                            rowTiles.forEachIndexed { colIndex, tile ->
                                val (label, icon, action) = tile
                                SharePickerTile(
                                    label = label,
                                    icon = icon,
                                    shape = shareTileShape(rowIndex, colIndex),
                                    onClick = action,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(92.dp),
                                )
                            }
                            repeat(3 - rowTiles.size) { Spacer(Modifier.weight(1f)) }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                LsexOutlinedButton(
                    onClick = {
                        clipboard()?.takeIf { it.isNotBlank() }?.let { text ->
                            onStagedChange(staged + StagedItem.TextItem(text))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(MaterialSymbols.Outlined.Content_paste, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(strings.pasteFromClipboard)
                }
            }
        }

        // ── Selection of files ──
        // Same list pattern as History: one segmented group on the
        // background, header tile first, pill chevron, 2dp seams.
        if (staged.isNotEmpty()) {
            item {
                // Same reason as the History group: the height animation
                // belongs to [LsexExpandableSection] alone.
                Column(
                    verticalArrangement =
                        Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    LsexSegmentedItem(
                        index = 0,
                        count = if (selectionExpanded) staged.size + 1 else 1,
                        onClick = { selectionExpanded = !selectionExpanded },
                        leading = {
                            Icon(
                                MaterialSymbols.Outlined.Attach_file,
                                contentDescription = null,
                            )
                        },
                        trailing = {
                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically,
                            ) {
                                TextButton(
                                    onClick = { confirmClearSelection = true },
                                ) {
                                    Text(strings.clear)
                                }
                                PillChevron(
                                    icon = if (selectionExpanded) {
                                        MaterialSymbols.Outlined.Expand_less
                                    } else {
                                        MaterialSymbols.Outlined.Expand_more
                                    },
                                )
                            }
                        },
                    ) {
                        Text("${strings.selection} · ${staged.size}")
                    }
                    // The staged files animate open and shut with the
                    // official motion scheme; the earlier plain `if`
                    // snapped them in and out.
                    LsexExpandableSection(expanded = selectionExpanded) {
                        Column(
                            verticalArrangement =
                                Arrangement.spacedBy(
                                    ListItemDefaults.SegmentedGap,
                                ),
                        ) {
                            staged.forEachIndexed { index, item ->
                                StagedItemCard(
                                    item = item,
                                    index = index + 1,
                                    count = staged.size + 1,
                                        onOpen = {
                                            when (item) {
                                                is StagedItem.FileItem ->
                                                    openStagedFile(item.file)
                                                is StagedItem.TextItem -> editIndex = index
                                                is StagedItem.FolderItem -> folderDetail = item
                                            }
                                        },
                                        onEdit = { editIndex = index },
                                        onDiscard = {
                                            onStagedChange(
                                                staged.filterIndexed { i, _ -> i != index },
                                            )
                                        },
                                    )
                            }
                            if (staged.isEmpty() && !settings.tourSeen) {
                                // First-run tour placeholder (v0.12.4),
                                // mirroring the History one.
                                Box(
                                    Modifier.pointerInput(Unit) {
                                        detectTapGestures(
                                            onDoubleTap = {
                                                controller.updateSettings(
                                                    settings.copy(tourSeen = true),
                                                )
                                            },
                                        )
                                    },
                                ) {
                                    StagedItemCard(
                                        item = StagedItem.FileItem(
                                            PickedFile(
                                                handle = "tour",
                                                name = "IMG_2041.jpg",
                                                size = 2_400_000,
                                            ),
                                        ),
                                        index = 1,
                                        count = 2,
                                        onOpen = {},
                                        onEdit = {},
                                        onDiscard = {},
                                        hintSwipe = true,
                                    )
                                }
                                Text(
                                    strings.tourHint,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme
                                        .onSurfaceVariant,
                                    // No horizontal padding: the list already
                                    // carries the page's 16dp, so extra inset
                                    // left this text hanging off the card edge.
                                    modifier = Modifier.padding(
                                        vertical = 4.dp,
                                    ),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    }
    }
    if (confirmClearSelection) {
        LsexConfirmDialog(
            title = strings.clearSelectionTitle,
            text = strings.clearSelectionText,
            confirmLabel = strings.clear,
            onConfirm = {
                confirmClearSelection = false
                onStagedChange(emptyList())
            },
            onDismiss = { confirmClearSelection = false },
        )
    }

    infoDevice?.let { device ->
        DeviceInfoDialog(
            device = device,
            isFavorite = device.info.fingerprint in settings.favorites,
            onToggleFavorite = { controller.toggleFavorite(device) },
            onDismiss = { infoDevice = null },
        )
    }
    folderDetail?.let { folderItem ->
        FolderContentsDialog(
            folder = folderItem,
            onOpenFile = { openStagedFile(it) },
            onDismiss = { folderDetail = null },
            onCommit = { remaining ->
                // Replace the folder with its remaining files (or drop
                // it entirely when every file was discarded).
                val idx = staged.indexOf(folderItem)
                if (idx >= 0) {
                    onStagedChange(
                        staged.toMutableList().also { list ->
                            list.removeAt(idx)
                            list.addAll(idx, remaining.map { StagedItem.FileItem(it) })
                        },
                    )
                }
                folderDetail = null
            },
        )
    }
    if (showTextComposer) {
        AlertDialog(
            onDismissRequest = { showTextComposer = false },
            title = { Text(strings.sendText) },
            text = {
                TextComposer(onStageText = { text ->
                    onStagedChange(staged + StagedItem.TextItem(text))
                    showTextComposer = false
                })
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { showTextComposer = false }) { Text(strings.close) }
            },
        )
    }
    if (editIndex in staged.indices) {
        val item = staged[editIndex]
        when (item) {
            is StagedItem.FileItem -> StagedEditDialog(
                title = strings.renameFile,
                initial = item.file.name,
                onDismiss = { editIndex = -1 },
                onSave = { newName ->
                    onStagedChange(
                        staged.mapIndexed { i, current ->
                            if (i == editIndex && current is StagedItem.FileItem) {
                                StagedItem.FileItem(current.file.copy(name = newName))
                            } else {
                                current
                            }
                        },
                    )
                    editIndex = -1
                },
            )
            is StagedItem.TextItem -> StagedEditDialog(
                title = strings.editText,
                initial = item.text,
                multiline = true,
                onDismiss = { editIndex = -1 },
                onSave = { newText ->
                    onStagedChange(
                        staged.mapIndexed { i, current ->
                            if (i == editIndex) StagedItem.TextItem(newText) else current
                        },
                    )
                    editIndex = -1
                },
            )
            is StagedItem.FolderItem -> editIndex = -1
        }
    }
}

// ── In-app content picker (the tabbed browsers, full screen) ──────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun PickerScreen(
    initialTab: ContentTab,
    controller: LocalSendController,
    settings: AppSettings,
    stagedIds: Set<String>,
    onToggleFile: (PickedFile) -> Unit,
    onToggleFolder: (BrowserItem) -> Unit,
    onStageFile: (PickedFile) -> Unit,
    stagedCount: Int,
    onDismiss: () -> Unit,
) {
    val strings = LocalStrings.current
    var tab by remember { mutableStateOf(initialTab) }
    val tabs = listOf(
        ContentTab.Apps, ContentTab.Photos, ContentTab.Videos,
        ContentTab.Audio, ContentTab.Files,
    )
    LsexSubPageScaffold(
        title = strings.addFiles,
        onBack = onDismiss,
        containerColor = pageBackground(),
        actions = {
            LsexButton(onClick = onDismiss) {
                Text(strings.doneCount.fill(stagedCount))
            }
        },
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
                .padding(horizontal = 12.dp),
        ) {
                // Ernest (v0.10.0): NO tabs — the content sections
                // switch through the same connected ToggleButton
                // group as "Off / Favorites / Everyone", icons included.
                ConnectedChoiceGroup(
                    options = tabs.map { entry ->
                        when (entry) {
                            ContentTab.Apps ->
                                MaterialSymbols.Outlined.Apps to "Apps"
                            ContentTab.Photos ->
                                MaterialSymbols.Outlined.Image to "Photos"
                            ContentTab.Videos ->
                                MaterialSymbols.Outlined.Movie to "Videos"
                            ContentTab.Audio ->
                                MaterialSymbols.Outlined.Music_note to "Music"
                            ContentTab.Files ->
                                MaterialSymbols.Outlined.Folder to "Files"
                            else -> MaterialSymbols.Outlined.Description to entry.name
                        }
                    },
                    selectedIndex = tabs.indexOf(tab),
                    modifier = Modifier.fillMaxWidth(),
                    compactLabels = true,
                    onSelect = { tab = tabs[it] },
                )
                Box(Modifier.weight(1f).padding(top = 10.dp)) {
                    when (tab) {
                        ContentTab.Apps -> AppsBrowser(
                            settings = settings,
                            onToggleHideSystem = {
                                controller.updateSettings(
                                    settings.copy(hideSystemApps = !settings.hideSystemApps),
                                )
                            },
                            stagedIds = stagedIds,
                            onToggleApp = { app ->
                                onToggleFile(
                                    PickedFile(
                                        handle = app.apkHandle,
                                        name = if (
                                            app.apkHandle.endsWith(".apks")
                                        ) {
                                            "${app.label}.apks"
                                        } else {
                                            "${app.label}.apk"
                                        },
                                        size = app.apkSize,
                                    ),
                                )
                            },
                        )
                        ContentTab.Photos -> MediaBrowser(
                            kind = MediaKind.PHOTOS,
                            stagedIds = stagedIds,
                            onToggleItem = { item ->
                                onToggleFile(PickedFile(item.handle, item.name, item.size))
                            },
                            settings = settings,
                            onUpdateSettings = { controller.updateSettings(it) },
                        )
                        ContentTab.Videos -> MediaBrowser(
                            kind = MediaKind.VIDEOS,
                            stagedIds = stagedIds,
                            onToggleItem = { item ->
                                onToggleFile(PickedFile(item.handle, item.name, item.size))
                            },
                            settings = settings,
                            onUpdateSettings = { controller.updateSettings(it) },
                        )
                        ContentTab.Audio -> MediaBrowser(
                            kind = MediaKind.AUDIO,
                            stagedIds = stagedIds,
                            onToggleItem = { item ->
                                onToggleFile(PickedFile(item.handle, item.name, item.size))
                            },
                            settings = settings,
                            onUpdateSettings = { controller.updateSettings(it) },
                        )
                        ContentTab.Files -> FileBrowser(
                            stagedIds = stagedIds,
                            onToggleFile = { item ->
                                onToggleFile(PickedFile(item.handle, item.name, item.size))
                            },
                            onToggleFolder = onToggleFolder,
                            onStageFile = onStageFile,
                            settings = settings,
                            onUpdateSettings = { controller.updateSettings(it) },
                        )
                        else -> Unit
                    }
                }
        }
    }
}

// ── Transfers: the bottom sheet + the global pill (Ernest's mockups) ──────

/**
 * A staged folder's contents (Ernest, v0.12.4): tapping a folder in the
 * selection opens this sublist, whose files carry the same operations
 * as top-level staged files — open, rename, discard. Discards/renames
 * are staged locally and committed on Done (the folder is replaced by
 * its remaining files).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun FolderContentsDialog(
    folder: StagedItem.FolderItem,
    onOpenFile: (PickedFile) -> Unit,
    onDismiss: () -> Unit,
    onCommit: (List<PickedFile>) -> Unit,
) {
    val strings = LocalStrings.current
    var files by remember { mutableStateOf<List<PickedFile>?>(null) }
    var editing by remember { mutableStateOf<PickedFile?>(null) }
    LaunchedEffect(folder) { files = expandBrowserFolder(folder.folder) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(folder.folder.name) },
        text = {
            val current = files
            when {
                current == null -> Row(verticalAlignment = Alignment.CenterVertically) {
                    ContainedLoadingIndicator(Modifier.size(20.dp))
                    Spacer(Modifier.width(12.dp))
                    Text(strings.loading)
                }
                current.isEmpty() -> Text(strings.folderNoFiles)
                else -> LazyColumn(Modifier.heightIn(max = 420.dp)) {
                    items(current, key = { it.handle }) { file ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    file.displayPath ?: file.name,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    formatSize(file.size),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            LsexIconButton(onClick = { onOpenFile(file) }) {
                                Icon(
                                    MaterialSymbols.Outlined.Open_in_new,
                                    contentDescription = strings.open,
                                )
                            }
                            LsexIconButton(onClick = { editing = file }) {
                                Icon(
                                    MaterialSymbols.Outlined.Edit,
                                    contentDescription = strings.rename,
                                )
                            }
                            LsexIconButton(onClick = { files = current - file }) {
                                Icon(
                                    MaterialSymbols.Outlined.Close,
                                    contentDescription = strings.discard,
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onCommit(files ?: emptyList()) }) { Text(strings.done) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
    editing?.let { file ->
        StagedEditDialog(
            title = strings.renameFile,
            initial = file.name,
            onDismiss = { editing = null },
            onSave = { newName ->
                files = files?.map { current ->
                    if (current.handle == file.handle) {
                        current.copy(
                            name = newName,
                            displayPath = current.displayPath?.let { path ->
                                path.substringBeforeLast('/', "") +
                                    (if ('/' in path) "/" else "") + newName
                            },
                        )
                    } else {
                        current
                    }
                }
                editing = null
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun TransferSheet(
    controller: LocalSendController,
    settings: AppSettings,
    onDismiss: () -> Unit,
    onGoToShare: () -> Unit,
    /**
     * Per-device sheet (v0.12.4): when set, only this device's transfers
     * show and the title is its name. Null = the unified sheet, which is
     * reached ONLY through the transfer pill and — Ernest's rule — does
     * not list resumable jobs for devices that aren't connected.
     */
    deviceIdentity: String? = null,
    deviceLabel: String? = null,
) {
    val strings = LocalStrings.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val incoming by controller.incomingProgress.collectAsState()
    val incomingPeer by controller.incomingPeer.collectAsState()
    val outbox by controller.outbox.collectAsState()
    val sendState by controller.sendState.collectAsState()
    val queuedOffers by controller.queuedOfferCount.collectAsState()
    val devices by controller.devices.collectAsState()

    val peerIdentity = incomingPeer?.let { fp ->
        devices.firstOrNull { it.fingerprint == fp }?.identityKey ?: fp
    }
    val scopedJobs = if (deviceIdentity == null) {
        outbox
    } else {
        outbox.filter { it.targetIdentity == deviceIdentity }
    }
    val onlineIdentities = devices.map { it.identityKey }.toSet()
    val activeJobs = scopedJobs.filter { job ->
        !job.finished && (
            deviceIdentity != null ||
                job.files.any { it.status == TransferStatus.ACTIVE } ||
                job.targetIdentity in onlineIdentities
            )
    }
    val finishedJobs = scopedJobs.filter { it.finished }
    val receiving = incoming.isNotEmpty() &&
        (deviceIdentity == null || peerIdentity == deviceIdentity)
    val textSend = sendState?.takeIf {
        it.jobId == null &&
            (deviceIdentity == null ||
                it.target.identityKey == deviceIdentity)
    }

    // One card per peer: every job aimed at the same device is grouped.
    val groups = groupJobsByDevice(activeJobs + finishedJobs)
    val activeGroups = groups.filter { it.activeJobs.isNotEmpty() }
    val finishedGroups = groups.filter { it.finishedJobs.isNotEmpty() }

    // Aggregate over the SAME job set the cards render, so the bottom bar
    // never disagrees with the list above it.
    val scopedIncoming = if (receiving) incoming else emptyList()
    val sendJobs = activeJobs + finishedJobs
    val sendFiles = sendJobs.flatMap { it.files }
    val totalFiles = sendFiles.size + scopedIncoming.size
    val doneFiles = sendFiles.count { it.status == TransferStatus.DONE } +
        scopedIncoming.count { it.status == TransferStatus.DONE }
    val totalBytes = sendFiles.sumOf { it.size } + scopedIncoming.sumOf { it.total }
    val doneBytes = sendFiles.sumOf { file ->
        if (file.status == TransferStatus.DONE) file.size else file.confirmedBytes
    } + scopedIncoming.sumOf { it.done }
    val inFlight = totalFiles > 0 && doneFiles < totalFiles
    val rate = rememberTransferRate(doneBytes)
    val etaSeconds = if (inFlight && rate > 1 && totalBytes > doneBytes) {
        ((totalBytes - doneBytes) / rate).toLong()
    } else {
        null
    }
    val sendSubtitle = when {
        receiving || sendFiles.isEmpty() -> null
        sendFiles.all { it.status == TransferStatus.DONE } ->
            strings.sentFilesSummary.fill(
                sendFiles.size,
                formatSize(sendFiles.sumOf { it.size }),
            )
        else -> "${strings.sending} · " + strings.filesProgress.fill(
            sendFiles.count { it.status == TransferStatus.DONE },
            sendFiles.size,
        )
    }

    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = sheetState) {
        // The sheet is a window of its own (the scrim reaches up over the
        // status bar), so it needs the glyph appearance set inside it.
        SyncSystemBars()
        Column(Modifier.fillMaxWidth()) {
        LazyColumn(
            Modifier.fillMaxWidth().weight(1f),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            deviceLabel ?: strings.transfers,
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.weight(1f),
                        )
                        if (queuedOffers > 0) {
                            InfoChip(strings.waitingToSend.fill(queuedOffers))
                        }
                    }
                    sendSubtitle?.let { subtitle ->
                        Text(
                            subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
            if (!receiving && activeJobs.isEmpty() && textSend == null && finishedJobs.isEmpty()) {
                item {
                    Text(strings.nothingTransferring,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LsexButton(
                        onClick = onGoToShare,
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text(strings.pickFilesToSend) }
                }
            }
            if (receiving) {
                item { SectionTitle(strings.receive) }
                item {
                    ReceiveQueueList(
                        files = scopedIncoming,
                        defaultOrder = settings.receiveOrder,
                        onOrderChange = { controller.setReceiveOrder(it) },
                    )
                }
            }
            if (textSend != null) {
                item { SectionTitle(strings.sending) }
                item {
                    Surface(
                        shape = RoundedCornerShape(LsexCornerCard),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            // The cancel/dismiss button closes the card on its
                            // 36dp bottom corner: compensate the 48dp touch
                            // ring (see MinusCardButtonPadding).
                            Modifier.padding(MinusCardButtonPadding),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                strings.textTo.fill(textSend.target.info.alias),
                                style = MaterialTheme.typography.titleMedium,
                            )
                            if (textSend.active) {
                                ContainedLoadingIndicator()
                            }
                            textSend.error?.let { error ->
                                Text(
                                    error,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                )
                            }
                            Row {
                                if (textSend.active) {
                                    LsexOutlinedButton(onClick = { controller.cancelSend() }) {
                                        Text(strings.cancel)
                                    }
                                } else {
                                    TextButton(onClick = { controller.clearSendState() }) {
                                        Text(strings.dismiss)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (activeGroups.isNotEmpty()) {
                // Per-device sheets put the state in the card header, so
                // the section title is only for the unified list.
                if (deviceIdentity == null) item { SectionTitle(strings.sending) }
                items(activeGroups, key = { "active:${it.identity}" }) { group ->
                    DeviceTransferCard(
                        controller = controller,
                        group = group,
                        finished = false,
                        showDeviceLabel = deviceIdentity == null,
                    )
                }
            }
            if (finishedGroups.isNotEmpty()) {
                if (deviceIdentity == null) {
                    val finishedFileCount = finishedGroups.sumOf { group ->
                        group.finishedJobs.sumOf { it.files.size }
                    }
                    item { SectionTitle("${strings.completed} · $finishedFileCount") }
                }
                items(finishedGroups, key = { "finished:${it.identity}" }) { group ->
                    DeviceTransferCard(
                        controller = controller,
                        group = group,
                        finished = true,
                        showDeviceLabel = deviceIdentity == null,
                    )
                }
            }
        }
        if (totalFiles > 0) {
            // The summary bar is FIXED at the sheet's bottom (v0.12.4,
            // Ernest: it must not change size and must be visible without
            // scrolling to the end of the list). While transferring it shows
            // files/speed/ETA + progress; once everything is done it turns
            // into a quiet completion summary without the full bar.
            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(LsexCornerCard),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            if (!inFlight) {
                                Icon(
                                    MaterialSymbols.Outlined.Check_circle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            Text(
                                if (inFlight) strings.transfer else strings.transferComplete,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f),
                            )
                            InfoChip(
                                if (inFlight) {
                                    strings.filesProgress.fill(doneFiles, totalFiles)
                                } else {
                                    strings.filesSummary.fill(totalFiles, formatSize(totalBytes))
                                },
                            )
                        }
                        if (inFlight) {
                            if (rate > 1 || etaSeconds != null) {
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    if (rate > 1) {
                                        InfoChip("${formatSize(rate.toLong())}/s")
                                    }
                                    etaSeconds?.let { eta ->
                                        InfoChip(strings.etaLabel.fill(formatEta(eta)))
                                    }
                                }
                            }
                            LinearProgressIndicator(
                                progress = {
                                    if (totalBytes > 0) {
                                        (doneBytes.toFloat() / totalBytes).coerceIn(0f, 1f)
                                    } else {
                                        0f
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }
        }
        }
    }
}

/** Bytes/second, sampled from aggregate progress deltas every 600 ms. */
@Composable
private fun rememberTransferRate(doneBytes: Long): Double {
    var rate by remember { mutableStateOf(0.0) }
    val latest = rememberUpdatedState(doneBytes)
    LaunchedEffect(Unit) {
        var previous = latest.value
        while (true) {
            delay(600)
            val now = latest.value
            val instant = (now - previous) / 0.6
            rate = when {
                now == previous -> 0.0
                rate == 0.0 -> instant
                else -> rate * 0.6 + instant * 0.4
            }
            previous = now
        }
    }
    return rate
}

private fun formatEta(seconds: Long): String = when {
    seconds < 60 -> "${seconds}s"
    seconds < 3600 -> "${seconds / 60}m ${seconds % 60}s"
    else -> "${seconds / 3600}h ${(seconds % 3600) / 60}m"
}

/**
 * The receive queue (Ernest's spec): the incoming session's files in
 * Active / Queued / Done sections (UDYAT's design). Queued files carry a
 * drag handle — long-press and drag to reorder; the effective order is
 * published through [onOrderChange] and an LSEx sender follows it
 * between files (the priority sync). Default order comes from Settings
 * (smallest first unless changed).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ReceiveQueueList(
    files: List<FileProgress>,
    defaultOrder: String,
    onOrderChange: (List<String>) -> Unit,
) {
    val strings = LocalStrings.current
    var manualOrder by remember { mutableStateOf<List<String>?>(null) }
    val sortedDefault = remember(files, defaultOrder) {
        when (defaultOrder) {
            "smallest" -> files.sortedBy { it.total }
            "largest" -> files.sortedByDescending { it.total }
            "name" -> files.sortedBy { it.fileName.lowercase() }
            else -> files
        }
    }
    val display = manualOrder?.let { ids ->
        ids.mapNotNull { id -> files.firstOrNull { it.fileId == id } } +
            files.filter { it.fileId !in ids }
    } ?: sortedDefault
    val displayIds = display.map { it.fileId }
    LaunchedEffect(displayIds) { onOrderChange(displayIds) }

    val active = display.filter {
        it.status == TransferStatus.ACTIVE || it.status == TransferStatus.VERIFYING
    }
    val queued = display.filter { it.status == TransferStatus.WAITING }
    val done = display.filter {
        it.status == TransferStatus.DONE || it.status == TransferStatus.FAILED ||
            it.status == TransferStatus.CANCELLED
    }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (active.isNotEmpty()) {
            QueueSectionHeader(strings.active, active.size)
            active.forEach { file -> ReceiveQueueRow(file) }
        }
        if (queued.isNotEmpty()) {
            QueueSectionHeader(strings.queued, queued.size)
            DraggableQueueRows(
                queued = queued,
                onReorder = { newQueuedIds ->
                    // Splice the reordered queue back into the full order.
                    val ids = display.map { it.fileId }.toMutableList()
                    val positions = display.indices.filter {
                        display[it].status == TransferStatus.WAITING
                    }
                    positions.forEachIndexed { i, pos ->
                        newQueuedIds.getOrNull(i)?.let { ids[pos] = it }
                    }
                    manualOrder = ids
                },
            )
        }
        if (done.isNotEmpty()) {
            QueueSectionHeader(strings.done, done.size)
            done.forEach { file -> ReceiveQueueRow(file) }
        }
    }
}

@Composable
private fun QueueSectionHeader(label: String, count: Int) {
    Text(
        "$label · $count",
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.tertiary,
        modifier = Modifier.padding(top = 4.dp),
    )
}

/** The queued rows with long-press drag reordering (drag by the handle). */
@Composable
private fun DraggableQueueRows(
    queued: List<FileProgress>,
    onReorder: (List<String>) -> Unit,
) {
    val strings = LocalStrings.current
    var rowStridePx by remember { mutableIntStateOf(0) }
    var draggingId by remember { mutableStateOf<String?>(null) }
    var dragBaseIndex by remember { mutableIntStateOf(0) }
    var dragDelta by remember { mutableFloatStateOf(0f) }
    val density = LocalDensity.current
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        queued.forEachIndexed { index, file ->
            val dragging = draggingId == file.fileId
            Box(
                Modifier
                    .fillMaxWidth()
                    .onSizeChanged { size ->
                        if (size.height > 0) {
                            rowStridePx = size.height +
                                with(density) { 8.dp.roundToPx() }
                        }
                    }
                    .zIndex(if (dragging) 1f else 0f)
                    .graphicsLayer {
                        translationY = if (dragging) dragDelta else 0f
                    },
            ) {
                ReceiveQueueRow(
                    file = file,
                    dragHandle = {
                        Icon(
                            MaterialSymbols.Outlined.Drag_indicator,
                            contentDescription = strings.reorder,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .size(28.dp)
                                .pointerInput(file.fileId) {
                                    detectDragGesturesAfterLongPress(
                                        onDragStart = {
                                            draggingId = file.fileId
                                            dragBaseIndex = index
                                            dragDelta = 0f
                                        },
                                        onDragEnd = {
                                            draggingId = null
                                            dragDelta = 0f
                                        },
                                        onDragCancel = {
                                            draggingId = null
                                            dragDelta = 0f
                                        },
                                        onDrag = { change, amount ->
                                            change.consume()
                                            dragDelta += amount.y
                                            if (rowStridePx > 0) {
                                                val current = queued.indexOfFirst {
                                                    it.fileId == draggingId
                                                }
                                                val target = (
                                                    dragBaseIndex +
                                                        (dragDelta / rowStridePx)
                                                            .roundToInt()
                                                    ).coerceIn(0, queued.lastIndex)
                                                if (current >= 0 && target != current) {
                                                    val ids = queued
                                                        .map { it.fileId }
                                                        .toMutableList()
                                                    ids.removeAt(current)
                                                    ids.add(target, draggingId!!)
                                                    onReorder(ids)
                                                }
                                            }
                                        },
                                    )
                                },
                        )
                    },
                )
            }
        }
    }
}

/** One receive-queue row (icon, name, status; optional drag handle). */
@Composable
private fun ReceiveQueueRow(
    file: FileProgress,
    dragHandle: (@Composable () -> Unit)? = null,
) {
    val strings = LocalStrings.current
    Surface(
        // A queue row floats ALONE (the queue stacks its rows with an 8dp
        // gap, it is not a joined group) → the big corner (36dp).
        shape = RoundedCornerShape(LsexCornerCard),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            // Standalone 36dp capsule: the 36dp icon chip takes
            // `36 − 36/2 = 18dp` so its circle shares both left corner
            // arc centres, and 16dp vertical makes the row exactly 72dp
            // (2 × the corner radius) around the two-line text.
            Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    modifier = Modifier.size(36.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            fileTypeIcon(file.fileName),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(
                        file.fileName,
                        style = MaterialTheme.typography.bodyLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        when (file.status) {
                            TransferStatus.DONE -> formatSize(file.total)
                            TransferStatus.ACTIVE ->
                                "${formatSize(file.done)} / ${formatSize(file.total)}"
                            TransferStatus.FAILED -> "Failed · ${formatSize(file.total)}"
                            else -> "Waiting · ${formatSize(file.total)}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                when (file.status) {
                    TransferStatus.DONE -> Icon(
                        MaterialSymbols.Outlined.Check_circle,
                        contentDescription = strings.done,
                        tint = MaterialTheme.colorScheme.tertiary,
                    )
                    TransferStatus.FAILED -> Icon(
                        MaterialSymbols.Outlined.Error,
                        contentDescription = strings.failed,
                        tint = MaterialTheme.colorScheme.error,
                    )
                    TransferStatus.ACTIVE -> Text(
                        "${(file.fraction * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                    )
                    else -> dragHandle?.invoke()
                }
            }
            if (file.status == TransferStatus.ACTIVE ||
                file.status == TransferStatus.VERIFYING
            ) {
                Spacer(Modifier.height(6.dp))
                TransferProgressBar(file, Modifier.fillMaxWidth())
            }
        }
    }
}

/** Leading glyph for a transfer row, by file extension. */
private fun fileTypeIcon(fileName: String): ImageVector {
    val ext = fileName.substringAfterLast('.', "").lowercase()
    return when (ext) {
        "jpg", "jpeg", "png", "gif", "webp", "bmp", "heic" -> MaterialSymbols.Outlined.Image
        "mp4", "mkv", "webm", "mov", "avi" -> MaterialSymbols.Outlined.Movie
        "mp3", "flac", "ogg", "wav", "m4a" -> MaterialSymbols.Outlined.Music_note
        "apk", "apks", "xapk", "apkm" -> MaterialSymbols.Outlined.Android
        "zip", "rar", "7z", "tar", "gz" -> MaterialSymbols.Outlined.Folder_zip
        "pdf" -> MaterialSymbols.Outlined.Picture_as_pdf
        "txt", "md", "log" -> MaterialSymbols.Outlined.Description
        else -> MaterialSymbols.Outlined.Description
    }
}

/**
 * The GLOBAL transfer pill (Ernest's addendum): floats above the nav bar
 * on every page while anything is sending or receiving; tapping opens
 * the transfer sheet.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
/**
 * Visibility + state for the global transfer pill, isolated from the
 * scaffold so progress updates recompose only the pill (perf pass).
 */
@Composable
private fun GlobalTransferPillHost(
    controller: LocalSendController,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onResumeDevice: (identityKey: String, alias: String) -> Unit,
) {
    val strings = LocalStrings.current
    val outbox by controller.outbox.collectAsState()
    val sendState by controller.sendState.collectAsState()
    val incomingProgress by controller.incomingProgress.collectAsState()
    val devices by controller.devices.collectAsState()
    val sending = outbox.any { job ->
        !job.paused && job.files.any { it.status == TransferStatus.ACTIVE }
    } || (sendState?.active == true)
    val receiving = incomingProgress.any {
        it.status == TransferStatus.ACTIVE || it.status == TransferStatus.VERIFYING
    }
    // Resume pill (Ernest, v0.12.4): pending unsent files for a device
    // surface as a pill when that device RECONNECTS — tapping opens its
    // sheet, where Resume/Retry continues them. Only when nothing is
    // actively transferring (the live pill takes precedence).
    val onlineIdentities = devices.map { it.identityKey }.toSet()
    val resumable = if (!sending && !receiving) {
        outbox.firstOrNull { job ->
            !job.finished && job.targetIdentity in onlineIdentities &&
                job.files.none { it.status == TransferStatus.ACTIVE } &&
                job.files.any {
                    it.status == TransferStatus.WAITING ||
                        it.status == TransferStatus.FAILED
                }
        }
    } else {
        null
    }
    AnimatedVisibility(
        visible = sending || receiving,
        modifier = modifier,
        enter =
            scaleIn(animationSpec = bouncyFloatSpring(), initialScale = 0.7f) +
                fadeIn(tween(160)) +
                slideInVertically(
                    animationSpec = bouncyOffsetSpring(),
                    initialOffsetY = { it / 2 },
                ),
        exit = scaleOut(tween(160)) + fadeOut(tween(160)),
    ) {
        GlobalTransferPill(
            controller = controller,
            sending = sending,
            receiving = receiving,
            onClick = onClick,
        )
    }
    AnimatedVisibility(
        visible = resumable != null,
        modifier = modifier,
        enter =
            scaleIn(animationSpec = bouncyFloatSpring(), initialScale = 0.7f) +
                fadeIn(tween(160)) +
                slideInVertically(
                    animationSpec = bouncyOffsetSpring(),
                    initialOffsetY = { it / 2 },
                ),
        exit = scaleOut(tween(160)) + fadeOut(tween(160)),
    ) {
        val job = resumable ?: return@AnimatedVisibility
        Surface(
            onClick = { onResumeDevice(job.targetIdentity, job.targetAlias) },
            shape = CircleShape,
            color = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            shadowElevation = 6.dp,
        ) {
            Row(
                Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Icon(
                    MaterialSymbols.Outlined.Play_arrow,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp),
                )
                Text(
                    strings.resumeTo.fill(job.pendingCount, job.targetAlias),
                    style = MaterialTheme.typography.titleSmall,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun GlobalTransferPill(
    controller: LocalSendController,
    sending: Boolean,
    receiving: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val strings = LocalStrings.current
    val incoming by controller.incomingProgress.collectAsState()
    val outbox by controller.outbox.collectAsState()
    val sendFiles = outbox.filter { !it.finished && !it.paused }.flatMap { it.files }
    val activeSendCount = sendFiles.count {
        it.status == TransferStatus.ACTIVE || it.status == TransferStatus.WAITING
    }
    val activeReceiveCount = incoming.count {
        it.status == TransferStatus.ACTIVE || it.status == TransferStatus.VERIFYING
    }
    val doneCount = sendFiles.count { it.status == TransferStatus.DONE } +
        incoming.count { it.status == TransferStatus.DONE }
    val totalBytes = sendFiles.sumOf { it.size } + incoming.sumOf { it.total }
    val doneBytes = sendFiles.sumOf { it.confirmedBytes } + incoming.sumOf { it.done }
    val label = when {
        sending && receiving -> "Sending + receiving"
        receiving -> strings.receivingLabel
        else -> strings.sending
    }
    Surface(
        onClick = onClick,
        // The app's one surface corner (36dp). With the 40dp leading chip
        // and 16dp vertical padding the row measures 72dp = 2 × 36, so the
        // ends close as a true capsule; the chip's 20dp radius sits 16dp in,
        // concentric with the outer arc (36 − 16 = 20).
        shape = RoundedCornerShape(LsexCornerCard),
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        shadowElevation = 6.dp,
        modifier = modifier,
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        when {
                            sending && receiving -> MaterialSymbols.Outlined.Compare_arrows
                            receiving -> MaterialSymbols.Outlined.Download
                            else -> MaterialSymbols.Outlined.Send
                        },
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Column(
                Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    "$label · " + strings.filesProgress.fill(doneCount + activeReceiveCount + sendFiles.count { it.status == TransferStatus.ACTIVE }, activeSendCount + activeReceiveCount + doneCount),
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                LinearProgressIndicator(
                    progress = {
                        if (totalBytes > 0) {
                            (doneBytes.toFloat() / totalBytes).coerceIn(0f, 1f)
                        } else {
                            0f
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

// ── Receive / share via link page ──────────────────────────────────────────

/**
 * Share / receive through the local web page.
 *
 * A page of the ROOT navigation stack: it uses the shared subpage scaffold
 * (large collapsing title + round back button) and lets the runtime animate
 * it in and out, instead of being a dialog with its own slide.
 */
@Composable
private fun LinkPage(
    controller: LocalSendController,
    settings: AppSettings,
    local: LocalDevice,
    localIp: String?,
    onBack: () -> Unit,
) {
    val strings = LocalStrings.current
    val scrollState = rememberScrollState()
    LsexSubPageScaffold(
        title = strings.linkSharing,
        onBack = onBack,
        containerColor = pageBackground(),
    ) { innerPadding ->
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp),
        ) {
            Spacer(Modifier.height(innerPadding.calculateTopPadding()))
            Text(
                "Anyone on this network with the link can open the page to download the files you share — and to send files to you (you approve each upload, unless auto-accept is on).",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp),
            )
            WebSharePanel(controller, settings, local, localIp)
            Spacer(Modifier.height(24.dp))
        }
    }
}

/** Avatar picker: a grid of built-in avatars (Material Symbols) + the device default. */
@Composable
private fun AvatarPickerDialog(
    current: String,
    onDismiss: () -> Unit,
    onPick: (String) -> Unit,
) {
    val strings = LocalStrings.current
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.chooseYourAvatar) },
        text = {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 76.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                items(AvatarOptions, key = { it.first }) { (id, label) ->
                    val selected = id == current
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(LsexCornerCard))
                            .clickable { onPick(id) }
                            .padding(6.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (selected) {
                                MaterialTheme.colorScheme.tertiary
                            } else {
                                // The dialog container is surfaceContainerHigh;
                                // an unselected avatar must step away from it
                                // (Highest sat on top of it and read flat).
                                MaterialTheme.colorScheme.surfaceContainerLow
                            },
                            modifier = Modifier.size(52.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    avatarIcon(id) ?: MaterialSymbols.Outlined.Devices,
                                    contentDescription = label,
                                    tint = if (selected) {
                                        MaterialTheme.colorScheme.onTertiary
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    modifier = Modifier.size(26.dp),
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            label,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}

// ── Input page: phone text → the PC's input-from-web (direct HTTP) ───────

/** How often the open page re-checks the server (catches restarts/network changes). */
private const val InputHealthIntervalMs = 5_000L

/**
 * The phone's keyboard/microphone for the PC's input-from-web.
 *
 * The PC runs only input-from-web (no LSEx, no relay): the phone posts text
 * straight to its `/send` with the token in the query, and reads/writes the
 * same `/settings` the web UI edits. The page is a session — success clears
 * the field but keeps the focus, the keyboard and the connection, because
 * the real use is dictating several messages in a row.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun InputPage(
    controller: LocalSendController,
    /**
     * Clear the phone's floating bottom bar while the keyboard is down. The
     * wide layout has no bar under the sheet, so it passes false.
     */
    reserveBottomBar: Boolean = true,
) {
    val strings = LocalStrings.current
    val settings by controller.settings.collectAsState()
    val scope = rememberCoroutineScope()

    /** null = first health check still in flight. */
    var serverState by remember { mutableStateOf<InputServerState?>(null) }
    var probeGeneration by remember { mutableStateOf(0) }
    // The draft and history survive tab switches: the tab content leaves the
    // composition when another destination is selected.
    var text by rememberSaveable { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    var outcome by remember { mutableStateOf<InputSendOutcome?>(null) }
    var remote by remember { mutableStateOf<InputRemoteSettings?>(null) }
    var showServerDialog by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    var showQrScanner by remember { mutableStateOf(false) }
    var qrError by remember { mutableStateOf<String?>(null) }
    val focus = remember { FocusRequester() }

    // Same session history as input-from-web's web UI: sent texts are kept,
    // ‹ / › step through them and restore whatever was being typed as a draft.
    var history by rememberSaveable { mutableStateOf(listOf<String>()) }
    var histIdx by rememberSaveable { mutableIntStateOf(0) }
    var draft by rememberSaveable { mutableStateOf("") }

    val connected = serverState == InputServerState.Connected
    val configured = settings.inputServerUrl.isNotBlank()
    val serverLabel = remember(settings.inputServerUrl) {
        inputServerLabel(settings.inputServerUrl)
    }

    // Poll while the page is open: input-from-web can be started or stopped
    // on the PC at any time, and the phone should notice without a manual retry.
    LaunchedEffect(probeGeneration, settings.inputServerUrl, settings.inputServerToken) {
        if (!configured) {
            serverState = InputServerState.Unreachable
            remote = null
            return@LaunchedEffect
        }
        serverState = null
        remote = null
        while (true) {
            val state = controller.inputHealth()
            serverState = state
            if (state == InputServerState.Connected) {
                if (remote == null) remote = controller.inputSettings()
            } else {
                remote = null
            }
            delay(InputHealthIntervalMs)
        }
    }

    // Focus once the input box appears, so the keyboard opens on landing.
    LaunchedEffect(connected) {
        if (connected) focus.requestFocus()
    }

    fun applyServer(rawUrl: String, rawToken: String) {
        val target = parseInputServer(rawUrl, rawToken)
        controller.updateSettings(
            settings.copy(
                inputServerUrl = target.url,
                inputServerToken = target.token,
            ),
        )
        outcome = null
        serverState = null
        remote = null
        showServerDialog = false
        probeGeneration++
    }

    /**
     * input-from-web's QR encodes `http://host:port/?token=…`; with a
     * permanent link later runs print the bare `http://host:port/`, so keep
     * the saved token when the scan points at the same server.
     */
    fun applyScannedCode(code: String): Boolean {
        val trimmed = code.trim()
        if (!trimmed.startsWith("http://", ignoreCase = true) &&
            !trimmed.startsWith("https://", ignoreCase = true)
        ) {
            return false
        }
        val parsed = parseInputServer(trimmed, "")
        if (parsed.url.isEmpty()) return false
        val token = if (parsed.token.isNotEmpty()) {
            parsed.token
        } else {
            val currentUrl = parseInputServer(settings.inputServerUrl, "").url
            if (currentUrl.equals(parsed.url, ignoreCase = true)) {
                settings.inputServerToken
            } else {
                ""
            }
        }
        applyServer(parsed.url, token)
        return true
    }

    fun clearText() {
        text = ""
        outcome = null
        focus.requestFocus()
    }

    fun histBack() {
        if (histIdx <= 0) return
        if (histIdx == history.size) draft = text
        histIdx--
        text = history[histIdx]
        outcome = null
        focus.requestFocus()
    }

    fun histForward() {
        if (histIdx >= history.size) return
        histIdx++
        text = if (histIdx < history.size) history[histIdx] else draft
        outcome = null
        focus.requestFocus()
    }

    fun sendNow(value: String) {
        if (value.isBlank() || sending || !connected) return
        scope.launch {
            sending = true
            val result = controller.sendInputText(value)
            sending = false
            outcome = if (result.ok) null else result
            when {
                result.ok -> {
                    history = history + value
                    histIdx = history.size
                    draft = ""
                    text = ""
                    // Keep the keyboard up for the next line.
                    focus.requestFocus()
                }
                result.message == "token" -> {
                    // Stale token: switch to the setup view so it can be
                    // fixed immediately rather than failing every send.
                    outcome = null
                    serverState = InputServerState.TokenRejected
                }
            }
        }
    }

    // input-from-web's own dictation shortcuts: a trailing word triggers the
    // action after a pause. Defaults match its built-in word lists.
    val voiceEnabled = connected && remote?.voiceSendEnabled == true
    LaunchedEffect(text, voiceEnabled, sending) {
        if (!voiceEnabled || text.isBlank() || sending) return@LaunchedEffect
        delay(1500)
        val trimmed = text.trimEnd()
        val sendWord = listOf("send", "发送").firstOrNull { trimmed.endsWith(it) }
        val clearWord = listOf("clear", "清除").firstOrNull { trimmed.endsWith(it) }
        when {
            clearWord != null -> clearText()
            sendWord != null -> {
                val payload = trimmed.dropLast(sendWord.length).trimEnd()
                text = payload
                if (payload.isNotBlank()) sendNow(payload)
            }
        }
    }

    // Clear the floating bottom bar (64dp tall, on top of the system
    // navigation bar) while the keyboard is down, and the IME while it is up.
    // Taking the max of the two — instead of swapping them on a boolean —
    // keeps the inset continuous through the keyboard animation, so the
    // content tracks the IME without jumping a bar's height at either end.
    val imeInsets = WindowInsets.ime
    val navInsets = WindowInsets.navigationBars
    val bottomInsets = remember(reserveBottomBar, imeInsets, navInsets) {
        val bar = if (reserveBottomBar) WindowInsets(bottom = 64.dp) else WindowInsets(0.dp)
        imeInsets.union(navInsets.add(bar))
    }
    Surface(
        color = pageBackground(),
        modifier = Modifier.fillMaxSize(),
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .windowInsetsPadding(bottomInsets),
        ) {
            LsexPageHeader(
                scrolled = false,
                containerColor = pageBackground(),
                actions = {
                    if (connected) {
                        // Which input-from-web this phone types into; tapping
                        // it edits the address and token. Capped so a long
                        // address ellipsizes instead of squeezing the title.
                        LsexOutlinedButton(
                            onClick = { showServerDialog = true },
                            modifier = Modifier.widthIn(max = 176.dp),
                            contentPadding = ButtonDefaults.SmallContentPadding,
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(8.dp),
                            ) {}
                            Spacer(Modifier.width(6.dp))
                            Text(
                                serverLabel ?: strings.inputServerNone,
                                style = MaterialTheme.typography.labelMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Spacer(Modifier.width(2.dp))
                            Icon(
                                MaterialSymbols.Outlined.Expand_more,
                                contentDescription = strings.inputServer,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                },
            ) { LsexPageTitle(strings.inputFromWeb) }

            if (connected) {
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp)
                        .padding(top = 8.dp, bottom = 12.dp),
                ) {
                    OutlinedTextField(
                        value = text,
                        onValueChange = {
                            text = it
                            outcome = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .focusRequester(focus),
                        placeholder = { Text(strings.inputPlaceholder) },
                        textStyle = MaterialTheme.typography.bodyLarge,
                        shape = RoundedCornerShape(LsexCornerCard),
                        minLines = 4,
                    )
                    Spacer(Modifier.height(4.dp))
                    // History + feedback strip: char count while typing,
                    // "position / total" when empty, and the last send error.
                    Row(
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        LsexIconButton(
                            onClick = { histBack() },
                            enabled = histIdx > 0,
                        ) {
                            Icon(
                                MaterialSymbols.Outlined.Chevron_left,
                                contentDescription = strings.inputPrev,
                            )
                        }
                        val errorText = outcome?.takeIf { !it.ok }?.let { current ->
                            if (current.message == "token") {
                                strings.inputServerTokenRejected
                            } else {
                                strings.inputFailed
                            }
                        }
                        val infoText = when {
                            errorText != null -> errorText
                            text.isNotEmpty() -> strings.inputCharCount.fill(text.length)
                            history.isNotEmpty() -> {
                                val position = if (histIdx < history.size) {
                                    histIdx + 1
                                } else {
                                    history.size + 1
                                }
                                "$position / ${history.size + 1}"
                            }
                            else -> ""
                        }
                        Text(
                            infoText,
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (errorText != null) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            textAlign = TextAlign.Center,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
                        )
                        LsexIconButton(
                            onClick = { histForward() },
                            enabled = histIdx < history.size,
                        ) {
                            Icon(
                                MaterialSymbols.Outlined.Chevron_right,
                                contentDescription = strings.inputNext,
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        LsexButton(
                            onClick = { sendNow(text) },
                            modifier = Modifier.weight(1f).height(72.dp),
                            enabled = text.isNotBlank() && !sending,
                        ) {
                            if (sending) {
                                ContainedLoadingIndicator(Modifier.size(24.dp))
                            } else {
                                Icon(
                                    MaterialSymbols.Outlined.Send,
                                    contentDescription = null,
                                    modifier = Modifier.size(24.dp),
                                )
                            }
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (sending) strings.inputSending else strings.inputSend,
                                style = MaterialTheme.typography.titleMedium,
                            )
                        }
                        LsexIconButton(
                            onClick = { clearText() },
                            enabled = text.isNotEmpty(),
                        ) {
                            Icon(
                                MaterialSymbols.Outlined.Delete,
                                contentDescription = strings.inputClear,
                            )
                        }
                        LsexIconButton(
                            onClick = { showSettings = true },
                            enabled = connected,
                        ) {
                            Icon(
                                MaterialSymbols.OutlinedFilled.Tune,
                                contentDescription = strings.inputSettings,
                            )
                        }
                    }
                }
            } else {
                InputServerSetupView(
                    configured = configured,
                    serverLabel = serverLabel,
                    state = serverState,
                    onConfigure = { showServerDialog = true },
                    onScan = {
                        qrError = null
                        showQrScanner = true
                    },
                    onRetry = { probeGeneration++ },
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
    }

    if (showServerDialog) {
        InputServerDialog(
            initialUrl = settings.inputServerUrl,
            initialToken = settings.inputServerToken,
            onDismiss = { showServerDialog = false },
            onScan = {
                qrError = null
                showQrScanner = true
            },
            onSave = { url, token -> applyServer(url, token) },
        )
    }

    if (showQrScanner) {
        AlertDialog(
            onDismissRequest = {
                showQrScanner = false
                qrError = null
            },
            title = { Text(strings.inputScanQr) },
            text = {
                Column(
                    // AlertDialog puts the text slot flush under the title
                    // line box; give the preview its own breathing room.
                    Modifier.padding(top = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Box(
                        Modifier
                            .fillMaxWidth()
                            .height(320.dp)
                            // QR plate corner: 36dp dialog − 16dp inset = 20dp
                            // (concentric rule, same as QrCode()).
                            .clip(RoundedCornerShape(lsexInnerCorner(LsexCornerCard, 16.dp))),
                    ) {
                        QrScannerView(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(
                                    RoundedCornerShape(
                                        lsexInnerCorner(LsexCornerCard, 16.dp),
                                    ),
                                ),
                            onCode = { code ->
                                if (applyScannedCode(code)) {
                                    showQrScanner = false
                                    qrError = null
                                } else {
                                    qrError = strings.inputScanInvalid
                                }
                            },
                        )
                    }
                    qrError?.let { message ->
                        Text(
                            message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    showQrScanner = false
                    qrError = null
                }) { Text(strings.close) }
            },
        )
    }

    if (showSettings && connected) {
        InputSettingsSheet(
            controller = controller,
            onDismiss = { showSettings = false },
            onLoaded = { remote = it },
        )
    }
}

/** `http://192.168.1.5:5123/…` → `192.168.1.5:5123` for the server pill. */
private fun inputServerLabel(url: String): String? {
    val trimmed = url.trim()
    if (trimmed.isEmpty()) return null
    val withoutScheme = trimmed.substringAfter("://", trimmed)
    return withoutScheme.substringBefore('/').ifEmpty { null }
}

/**
 * Shown while the page is not connected: either nothing is configured yet
 * (the step list) or the configured server is unreachable / refused the
 * token (the reason plus "edit" and "retry").
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun InputServerSetupView(
    configured: Boolean,
    serverLabel: String?,
    state: InputServerState?,
    onConfigure: () -> Unit,
    onScan: () -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalStrings.current
    Column(
        modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        MinusTile(RoundedCornerShape(LsexCornerCard)) {
            Column(
                // Buttons sit on the card's bottom corner: compensate their
                // 48dp touch ring so the visible inset stays 16dp.
                Modifier.padding(MinusCardButtonPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    MinusLeadingIcon(MaterialSymbols.OutlinedFilled.Keyboard, active = false)
                    Spacer(Modifier.width(12.dp))
                    Text(
                        if (configured && serverLabel != null) {
                            serverLabel
                        } else {
                            strings.inputServerSetupTitle
                        },
                        style = MaterialTheme.typography.titleMedium,
                    )
                }
                if (!configured) {
                    Text(
                        strings.inputServerSetupNote,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LsexButton(
                        onClick = onScan,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(
                            MaterialSymbols.Outlined.Qr_code_scanner,
                            contentDescription = null,
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(strings.inputScanQr)
                    }
                    LsexOutlinedButton(
                        onClick = onConfigure,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Text(strings.inputServerConnect)
                    }
                } else {
                    when (state) {
                        null -> Row(verticalAlignment = Alignment.CenterVertically) {
                            ContainedLoadingIndicator(Modifier.size(18.dp))
                            Spacer(Modifier.width(10.dp))
                            Text(
                                strings.inputProbing,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        InputServerState.TokenRejected -> Text(
                            strings.inputServerTokenRejected,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                        )
                        InputServerState.Unreachable -> Text(
                            strings.inputServerUnreachable,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                        )
                        InputServerState.Connected -> Unit
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        LsexButton(onClick = onConfigure) {
                            Text(strings.inputServerEdit)
                        }
                        LsexOutlinedButton(onClick = onRetry) {
                            Icon(MaterialSymbols.Outlined.Refresh, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(strings.retry)
                        }
                    }
                    LsexOutlinedButton(
                        onClick = onScan,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(
                            MaterialSymbols.Outlined.Qr_code_scanner,
                            contentDescription = null,
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(strings.inputScanQr)
                    }
                }
            }
        }
    }
}

/**
 * Address + token of the PC's input-from-web. Pasting the link the program
 * prints (which carries `?token=`) fills both fields at once.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun InputServerDialog(
    initialUrl: String,
    initialToken: String,
    onDismiss: () -> Unit,
    onScan: () -> Unit,
    onSave: (String, String) -> Unit,
) {
    val strings = LocalStrings.current
    var urlText by remember { mutableStateOf(initialUrl) }
    var tokenText by remember { mutableStateOf(initialToken) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(strings.inputServer) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = urlText,
                    onValueChange = { input ->
                        // Only split when the pasted text actually carries a
                        // token; normalising partial input on every keystroke
                        // would rewrite "192…" into "http://192…:5123".
                        if (input.contains("token=")) {
                            val parsed = parseInputServer(input, tokenText)
                            urlText = parsed.url
                            tokenText = parsed.token
                        } else {
                            urlText = input
                        }
                    },
                    label = { Text(strings.inputServerAddress) },
                    placeholder = { Text(strings.inputServerAddressHint) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                OutlinedTextField(
                    value = tokenText,
                    onValueChange = { tokenText = it },
                    label = { Text(strings.inputServerToken) },
                    placeholder = { Text(strings.inputServerTokenHint) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                LsexOutlinedButton(
                    onClick = onScan,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(
                        MaterialSymbols.Outlined.Qr_code_scanner,
                        contentDescription = null,
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(strings.inputScanQr)
                }
                Text(
                    strings.inputServerPasteNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
        confirmButton = {
            LsexButton(
                onClick = { onSave(urlText, tokenText) },
                enabled = urlText.isNotBlank(),
            ) { Text(strings.inputServerSave) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(strings.cancel) }
        },
    )
}

/**
 * input-from-web's settings, edited directly over HTTP.
 *
 * Every change is written straight through: the phone does not keep a copy,
 * so the web UI and the phone can never disagree.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun InputSettingsSheet(
    controller: LocalSendController,
    onDismiss: () -> Unit,
    onLoaded: (InputRemoteSettings?) -> Unit,
) {
    val strings = LocalStrings.current
    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var reloadToken by remember { mutableStateOf(0) }
    var loaded by remember { mutableStateOf(false) }
    var remote by remember { mutableStateOf<InputRemoteSettings?>(null) }
    var failed by remember { mutableStateOf(false) }

    LaunchedEffect(reloadToken) {
        loaded = false
        failed = false
        val answer = controller.inputSettings()
        remote = answer
        loaded = true
        failed = answer == null
        onLoaded(answer)
    }

    fun save(next: InputRemoteSettings) {
        remote = next
        scope.launch {
            val answer = controller.updateInputSettings(next)
            failed = answer == null
            if (answer != null) {
                remote = answer
                onLoaded(answer)
            }
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
    ) {
        SyncSystemBars()
        Column(
            Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.size(40.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            MaterialSymbols.OutlinedFilled.Tune,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    strings.inputSettings,
                    style = MaterialTheme.typography.titleLarge,
                )
            }
            Spacer(Modifier.height(20.dp))
            when {
                !loaded -> Box(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    ContainedLoadingIndicator()
                }
                remote == null -> Column(
                    Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        strings.inputSettingsFailed,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    LsexOutlinedButton(onClick = { reloadToken++ }) {
                        Icon(MaterialSymbols.Outlined.Refresh, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(strings.retry)
                    }
                }
                else -> {
                    val current = remote!!
                    MinusGroupHeader(strings.inputMethod)
                    Spacer(Modifier.height(8.dp))
                    ConnectedChoiceGroup(
                        options = listOf(
                            MaterialSymbols.Outlined.Edit to strings.inputMethodType,
                            MaterialSymbols.Outlined.Content_copy to
                                strings.inputMethodClipboard,
                        ),
                        selectedIndex = if (current.method == "clipboard") 1 else 0,
                        uncheckedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        onSelect = {
                            save(current.copy(method = if (it == 1) "clipboard" else "type"))
                        },
                    )
                    Spacer(Modifier.height(16.dp))
                    MinusGroupHeader(strings.inputPasteKey)
                    Spacer(Modifier.height(8.dp))
                    ConnectedChoiceGroup(
                        options = listOf(
                            MaterialSymbols.Outlined.Content_copy to "Ctrl+V",
                            MaterialSymbols.Outlined.Content_copy to "Ctrl+Shift+V",
                        ),
                        selectedIndex = if (current.pasteKey.contains("shift", true)) 1 else 0,
                        uncheckedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        onSelect = {
                            save(
                                current.copy(
                                    pasteKey = if (it == 1) "ctrl+shift+v" else "ctrl+v",
                                ),
                            )
                        },
                    )
                    Spacer(Modifier.height(16.dp))
                    Column(
                        verticalArrangement = Arrangement.spacedBy(
                            ListItemDefaults.SegmentedGap,
                        ),
                    ) {
                        MinusSwitchRow(
                            index = 0,
                            count = 3,
                            icon = MaterialSymbols.OutlinedFilled.Content_paste,
                            title = strings.inputAutoPaste,
                            checked = current.autoPaste,
                        ) { save(current.copy(autoPaste = it)) }
                        MinusSwitchRow(
                            index = 1,
                            count = 3,
                            icon = MaterialSymbols.OutlinedFilled.Keyboard_return,
                            title = strings.inputAutoEnter,
                            checked = current.autoPressEnter,
                        ) { save(current.copy(autoPressEnter = it)) }
                        MinusSwitchRow(
                            index = 2,
                            count = 3,
                            icon = MaterialSymbols.OutlinedFilled.Mic,
                            title = strings.inputVoiceSend,
                            checked = current.voiceSendEnabled,
                        ) { save(current.copy(voiceSendEnabled = it)) }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        strings.inputSettingsRemoteNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (failed) {
                        Text(
                            strings.inputSettingsFailed,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(top = 6.dp),
                        )
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
            LsexButton(
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
            ) { Text(strings.done) }
        }
    }
}
