package dev.kurokawa.localsend.expressive.ui
import com.composables.icons.materialsymbols.MaterialSymbols
import com.composables.icons.materialsymbols.outlined.*
import com.composables.icons.materialsymbols.outlinedfilled.*

import androidx.compose.ui.draw.alpha
import androidx.compose.animation.core.Animatable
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
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.statusBarsPadding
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.ListItemColors
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.ListItemShapes
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.SegmentedListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.VerticalFloatingToolbar
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import dev.kurokawa.localsend.expressive.LocalDevice
import dev.kurokawa.localsend.expressive.app.AppSettings
import dev.kurokawa.localsend.expressive.app.FavoriteDevice
import dev.kurokawa.localsend.expressive.app.FileProgress
import dev.kurokawa.localsend.expressive.app.HistoryEntry
import dev.kurokawa.localsend.expressive.app.IncomingOffer
import dev.kurokawa.localsend.expressive.app.LocalSendController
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
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.graphics.shapes.Morph
import dev.kurokawa.localsend.expressive.platform.hotspotConfigEditable
import dev.kurokawa.localsend.expressive.theme.DarkScheme
import dev.kurokawa.localsend.expressive.theme.LsexCornerCard
import dev.kurokawa.localsend.expressive.theme.LsexCornerSegment
import dev.kurokawa.localsend.expressive.theme.LsexCornerSeam
import dev.kurokawa.localsend.expressive.theme.lsexInnerCorner
import dev.kurokawa.localsend.expressive.theme.wordmarkFamily
import dev.kurokawa.localsend.expressive.theme.wordmarkItalicFamily
import dev.kurokawa.localsend.expressive.theme.LightScheme
import dev.kurokawa.localsend.expressive.theme.MinusColorSchemeIds
import dev.kurokawa.localsend.expressive.theme.MonoDarkScheme
import dev.kurokawa.localsend.expressive.theme.MonoLightScheme
import dev.kurokawa.localsend.expressive.theme.minusColorScheme
import dev.kurokawa.localsend.expressive.theme.LocalSendExpressiveTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.coroutineScope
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
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.ui.platform.LocalDensity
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
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.window.Dialog
import top.yukonga.miuix.kmp.nav.core.NavDisplay
import top.yukonga.miuix.kmp.nav.core.NavDisplayEffects
import top.yukonga.miuix.kmp.nav.core.rememberNavBackStack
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import dev.kurokawa.localsend.expressive.platform.platformDeviceModel
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.unit.IntOffset

internal enum class MainTab { Home, Share, Settings }

// ── UI strings (language setting: system / English / Español) ──────────────

// ── Root + splash ──────────────────────────────────────────────────────────

@Composable
fun AppRoot(controller: LocalSendController, onReady: () -> Unit = {}) {
    // v0.8.0 REGRESSION FIX: the v0.6.0 rewrite of this root dropped the
    // start() call entirely — nothing ever started the receive server,
    // multicast discovery or the multicast lock, so the app discovered
    // nobody and nobody discovered it, on Android and desktop alike.
    // start() is idempotent; the engine lives for the app's lifetime.
    LaunchedEffect(controller) { controller.start() }
    val settings by controller.settings.collectAsState()
    // The back-event source has to sit ABOVE every NavDisplay: MiUIX looks
    // its dispatcher up in the composition, and without one the back handler
    // is never registered (system back then closes the app from any subpage).
    LsexNavigationEventHost {
        LocalSendExpressiveTheme(settings) {
            CompositionLocalProvider(LocalStrings provides stringsFor(settings.language)) {
                var showSplash by rememberSaveable { mutableStateOf(true) }
                AppScaffold(controller, settings)
                // ONE splash per platform (v0.10.0, Ernest's verdict on
                // the v0.9.0 double splash): Android shows ONLY its system
                // splash (animated icon, dynamic-colored since v0.10.0) —
                // the Compose overlay is desktop-only, where there is no
                // system splash. v0.8.0 behaved exactly like this and he
                // liked that splash.
                if (showSplash && settings.enableAnimations && !platformHasSystemSplash()) {
                    SplashOverlay { showSplash = false }
                }
                LaunchedEffect(Unit) { onReady() }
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
                    // Ernest's mockup: the wordmark is ALL Google
                    // Sans Flex CONDENSED (wdth 80) — "Ex" is the
                    // same condensed cut slanted (slnt axis), with a
                    // lowercase x. (v0.9.0 shipped a serif here; he
                    // circled it in red, and he was right.)
                    fontFamily = wordmarkItalicFamily(),
                    fontWeight = FontWeight.SemiBold,
                    color = scheme.primary,
                ),
            ) { append("Ex") }
        },
        // headlineSmall, the same style [LsexPageTitle] uses: the wordmark is
        // the title of the two main pages, and it used to sit one step larger
        // than every other page's title, so the header changed height as you
        // moved between tabs.
        style = MaterialTheme.typography.headlineSmall.copy(
            fontFamily = wordmarkFamily(),
        ),
        modifier = modifier,
    )
}

/**
 * The in-app splash (desktop; Android's ONE splash is the system one
 * with the same artwork and motion). v0.12.0 rework (Ernest): the old
 * flying-arrows artwork is gone — the splash is the CURRENT app logo,
 * the gradient radar mark, spinning one full turn while it bounces
 * in on springs, over the theme's surface color so the dynamic /
 * chosen theme colors carry the whole splash. The wordmark fades in
 * at the bottom. Hardened: the completion callback fires from a
 * finally block, so no animation failure can trap the user here.
 *
 * The two spring constants below are a DELIBERATE exception to the
 * "animation timing comes from the official motion scheme" rule: the
 * logo's bounce-in is brand motion, not a state transition, and the
 * two damping ratios (0.55 spin / 0.42 scale) were tuned to the
 * artwork. Do not swap them for `motionScheme.defaultSpatialSpec()`
 * without checking the splash against the reference video.
 */
@Composable
internal fun SplashOverlay(onDone: () -> Unit) {
    val rotation = remember { Animatable(0f) }
    val scale = remember { Animatable(0.45f) }
    val fade = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        try {
            coroutineScope {
                launch {
                    rotation.animateTo(
                        360f,
                        spring(
                            dampingRatio = 0.55f,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    )
                }
                launch {
                    scale.animateTo(
                        1f,
                        spring(
                            dampingRatio = 0.42f,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    )
                }
                launch { fade.animateTo(1f, tween(350)) }
            }
            delay(300)
        } finally {
            onDone()
        }
    }
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Box(Modifier.fillMaxSize()) {
            AppLogo(
                Modifier
                    .align(Alignment.Center)
                    .size(156.dp)
                    .graphicsLayer {
                        rotationZ = rotation.value
                        scaleX = scale.value
                        scaleY = scale.value
                        alpha = fade.value
                    },
            )
            Box(
                Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 64.dp)
                    .graphicsLayer { alpha = fade.value },
            ) {
                LsexWordmark()
            }
        }
    }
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

    // The pages live in a HorizontalPager (Ernest, 2026-11-15:
    // "the app feels specially slow while sliding between pages").
    // The pager tracks the finger and only draws the pages actually
    // on screen; the old AnimatedContent crossfaded TWO full pages
    // through an offscreen layer on every switch, taps included,
    // and the swipe only fired after the finger lifted. `tab` stays
    // the logical selection (the QS tile and share intents set it);
    // the two are kept in sync both ways.
    // Hoisted so the Settings page keeps its scroll position when
    // the pager disposes and recreates it across tab switches.
    val settingsListState = rememberLazyListState()
    // How deep the Settings page stack currently is (reported by
    // SettingsScreen). The pager below is a horizontal scrollable, and
    // MiUIX's back gesture yields to any descendant that consumes the
    // drag first (it watches movement on the Final pass, after children
    // had the Main pass). Inside a freely swipeable pager that means the
    // edge-swipe back could never engage — the pager flipped tabs
    // instead. The pager gives up horizontal drags while a subpage is
    // open; the tab bar still switches tabs, and the swipe goes to the
    // navigation runtime.
    var settingsStackDepth by remember { mutableIntStateOf(1) }
    val pagerState = rememberPagerState(initialPage = tab.ordinal) {
        MainTab.entries.size
    }
    val pagerScrollEnabled = rootStack.size <= 1 && !(
        pagerState.currentPage == MainTab.Settings.ordinal &&
            settingsStackDepth > 1
        )
    // A tab tap can travel more than one page — Home to Settings is 0 -> 2.
    // While that animation runs the pager reports the pages it crosses as
    // `currentPage`/`settledPage`, and `isScrollInProgress` is not a reliable
    // "this is mine" flag either: it drops to false between the internal
    // settle steps of a multi-page scroll. The old write-back then read the
    // MIDDLE page as a user selection, put it in `tab`, cancelled the scroll
    // and left the user on the second tab. `pendingTab` is that missing
    // ownership marker: while it is set, no pager value may change `tab`, and
    // it is cleared only once the pager has actually arrived.
    var pendingTab by remember { mutableStateOf<MainTab?>(null) }
    LaunchedEffect(pagerState) {
        // A swipe becomes the selection only once the pager has come to rest,
        // so a half-swipe that springs back does not change tabs on the way.
        snapshotFlow { pagerState.isScrollInProgress to pagerState.settledPage }
            .collect { (scrolling, page) ->
                val pending = pendingTab
                when {
                    // Own scroll still in flight (or interrupted mid-way by a
                    // newer tap that replaced the marker): leave `tab` alone.
                    pending != null ->
                        if (!scrolling && page == pending.ordinal) pendingTab = null
                    !scrolling -> {
                        val newTab = MainTab.entries[page]
                        if (newTab != tab) tab = newTab
                        // Leaving the Settings page retires its depth
                        // report: a share intent or the QS tile can move
                        // the pager while a subpage is open, and the pager
                        // disposes SettingsScreen — nothing else would
                        // reset the depth, and the floating bar would stay
                        // collapsed on the other tabs. Coming back,
                        // SettingsScreen re-fires the report from its
                        // (persisted) back stack.
                        if (newTab != MainTab.Settings && settingsStackDepth > 1) {
                            settingsStackDepth = 1
                        }
                    }
                }
            }
    }
    LaunchedEffect(tab) {
        val target = tab.ordinal
        // `settledPage`, never `currentPage`: `currentPage` is the page the
        // pager is heading for, and after a multi-step scroll it can already
        // read the NEXT tab while the pager is still resting on this one. An
        // early return on that value skipped the scroll, and the collector
        // then wrote the resting page straight back into `tab` — which is
        // exactly what a dead tab tap looked like.
        if (pagerState.settledPage == target) {
            // Already there — this `tab` came FROM the pager (a swipe), so
            // there is no scroll to own and nothing to wait for.
            if (pendingTab == tab) pendingTab = null
            return@LaunchedEffect
        }
        pendingTab = tab
        // Walk one page at a time and keep walking until the pager reports
        // the target. A single `animateScrollToPage(2)` from page 0 does
        // not survive the trip: the pager's own settle takes the scroll
        // mutex part-way and cancels the caller, which parked a Home ->
        // Settings tap on Send. Stepping is never more than one page from
        // where the pager actually is, and a step that gets cancelled is
        // simply retried from the page it did reach.
        var guard = 0
        while (isActive && pagerState.settledPage != target && guard++ < 12) {
            val from = pagerState.settledPage
            val step = if (from < target) from + 1 else from - 1
            try {
                pagerState.animateScrollToPage(
                    step,
                    animationSpec = tween(170, easing = LsexEmphasizedEasing),
                )
            } catch (e: kotlinx.coroutines.CancellationException) {
                // The scope being gone means the effect was replaced by a
                // newer tab, which owns `pendingTab` from here on — leave
                // the marker alone so the pager cannot rewrite `tab` on its
                // way out. Otherwise the scroll itself was pre-empted; the
                // loop retries from wherever the pager stopped.
                if (!isActive) throw e
            }
        }
        if (pendingTab == tab) pendingTab = null
    }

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
        val content: @Composable () -> Unit = {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize(),
                userScrollEnabled = pagerScrollEnabled,
            ) { page ->
                when (MainTab.entries[page]) {
                MainTab.Home -> HomeScreen(
                    controller = controller,
                    settings = settings,
                    local = local,
                    connectivity = connectivity,
                    onReceiveViaLink = { openRoute(AppRoute.LinkShare) },
                    onGoToShare = { tab = MainTab.Share },
                )
                MainTab.Share -> ShareScreen(
                    controller = controller,
                    settings = settings,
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
                MainTab.Settings -> SettingsScreen(
                    controller = controller,
                    settings = settings,
                    listState = settingsListState,
                    onStackDepthChange = { settingsStackDepth = it },
                )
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
                            onSelect = { tab = it },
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
                            .padding(20.dp),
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
            Box(Modifier.fillMaxSize()) {
                CompositionLocalProvider(
                    LocalPageBackground provides MaterialTheme.colorScheme.background,
                ) {
                    content()
                }
                Column(
                    Modifier
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    // The transfer pill tracks the improvised
                    // navbar's measured width — the pill stays
                    // exactly as wide as the bar under it (Ernest's
                    // pill rule, carried over to the new bar).
                    var navWidthPx by remember { mutableIntStateOf(0) }
                    val pillWidth by animateDpAsState(
                        targetValue = with(LocalDensity.current) { navWidthPx.toDp() },
                        animationSpec = bouncyDpSpring(),
                        label = "pillWidth",
                    )
                    GlobalTransferPillHost(
                        controller = controller,
                        modifier = if (navWidthPx > 0) {
                            Modifier.width(pillWidth)
                        } else {
                            Modifier
                        },
                        onClick = {
                            sheetDevice = null
                            showTransfers = true
                        },
                        onResumeDevice = { identity, alias ->
                            sheetDevice = identity to alias
                            showTransfers = true
                        },
                    )
                    // The improvised navbar (Ernest, 2026-11-15 —
                    // UDYAT's design, replacing the
                    // ShortNavigationBar): the official
                    // HorizontalFloatingToolbar, Google Photos style —
                    // the selected destination is a pill carrying its
                    // filled icon + Medium label; the others are
                    // plain Regular labels.
                    //
                    // It collapses while a Settings subpage is open
                    // (Ernest, 2026-11-18): a subpage owns the whole
                    // screen — its back arrow / edge swipe returns, and
                    // the bar rises again at the stack root. Same voice
                    // as the transfer pill above: the bouncy spring for
                    // the size, the 160ms fade for alpha. Shrinking
                    // (not just sliding out) is what lets the pill glide
                    // down with the bar instead of jumping when the
                    // space goes away; both edges stay pinned to the
                    // bottom so the bar reads as sinking away and
                    // growing back out of the bottom edge.
                    AnimatedVisibility(
                        visible = settingsStackDepth <= 1,
                        enter = expandVertically(
                            animationSpec = bouncySizeSpring(),
                        ) + fadeIn(tween(160)),
                        exit = shrinkVertically(
                            animationSpec = bouncySizeSpring(),
                        ) + fadeOut(tween(160)),
                    ) {
                        LsexFloatingNavBar(
                            tab = tab,
                            sendLabel = strings.send,
                            settingsLabel = strings.settings,
                            onSelect = { tab = it },
                            modifier = Modifier.onSizeChanged { navWidthPx = it.width },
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
 * One destination inside the floating pill. Ernest's icon rule: outlined
 * at rest, animating to filled when selected (the FILL axis of Material
 * Symbols, crossfaded here).
 */
@Composable
private fun PillNavItem(
    icon: ImageVector,
    selectedIcon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val fill by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = tween(250),
        label = "navFill",
    )
    // The indicator rides the SAME progress as the icon fill —
    // `animateValueAsState` (compose 1.13.0-alpha01) freezes at its
    // first composition value, so a pill that started transparent
    // never lit up when its tab became the selected one.
    val indicator = lerp(
        Color.Transparent,
        MaterialTheme.colorScheme.secondaryContainer,
        fill,
    )
    Column(
        Modifier
            .clip(RoundedCornerShape(LsexCornerSegment))
            .clickable { onClick() }
            .padding(horizontal = 6.dp, vertical = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Surface(shape = CircleShape, color = indicator) {
            Box(
                Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    icon,
                    contentDescription = label,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(24.dp).alpha(1f - fill),
                )
                Icon(
                    selectedIcon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.size(24.dp).alpha(fill),
                )
            }
        }
        Text(
            label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = if (selected) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
        )
    }
}

/**
 * One destination inside the improvised navbar (UDYAT's item,
 * Ernest 2026-11-15): the selected destination is a pill segment
 * carrying its filled icon + label; the others are plain labels,
 * exactly like Google Photos.
 *
 * The pill CHOP fix (Ernest's v0.12.1 / UDYAT -7 verdict: "while
 * the selected pill transitions between sections it chops part of
 * the pill mid-animation"). Root cause: the old item swapped its
 * whole content structure on selection (pill Box vs plain Text)
 * inside an animateContentSize box CLIPPED to a pill — the
 * incoming content was laid out at its FINAL width from frame
 * zero while the box was still animating, so the clip sliced the
 * pill (and the label's tail) at the box's intermediate width;
 * the outgoing pill's background also popped off instantly while
 * its width was still animating down. The cure: ONE layout in
 * both states, no animateContentSize, no structural swap — a
 * single fraction (0 = unselected, 1 = selected) drives the
 * label's start padding (12 → 44, opening the icon slot), the
 * pill colour's alpha, the label colour and the overlaid icon's
 * alpha. The box wraps its content exactly at every frame, so
 * there is never anything to chop.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LsexNavToolbarItem(
    selected: Boolean,
    selectedIcon: ImageVector,
    label: String,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val fraction by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        // A selection cross-fade is an "effects" motion: the official
        // effects spec is critically damped, so the pill fades in
        // without the slight overshoot a hand-picked spring would add.
        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
        label = "navItemSelectedFraction",
    )
    val f = fraction.coerceIn(0f, 1f)
    Box(
        Modifier
            .clip(RoundedCornerShape(50))
            .background(
                scheme.secondaryContainer.copy(alpha = f),
                RoundedCornerShape(50),
            )
            .clickable(onClick = onClick),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = if (f >= 0.5f) {
                FontWeight.Medium
            } else {
                FontWeight.Normal
            },
            color = lerp(scheme.onSurface, scheme.onSecondaryContainer, f),
            maxLines = 1,
            modifier = Modifier.padding(
                start = lerp(12.dp, 44.dp, f),
                end = 12.dp,
                top = 10.dp,
                bottom = 10.dp,
            ),
        )
        if (f > 0.01f) {
            Box(
                Modifier.align(Alignment.CenterStart).padding(start = 16.dp),
            ) {
                Icon(
                    selectedIcon,
                    contentDescription = null,
                    tint = scheme.onSecondaryContainer.copy(alpha = f),
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

/**
 * The improvised navbar, portrait (Ernest, 2026-11-15 — UDYAT's
 * design): the OFFICIAL MD3 Expressive HorizontalFloatingToolbar,
 * Google Photos style. The 4dp end spacers keep the selected pill's
 * breathing room at the bar's ends equal to its y-axis gaps.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun LsexFloatingNavBar(
    tab: MainTab,
    sendLabel: String,
    settingsLabel: String,
    onSelect: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    HorizontalFloatingToolbar(
        expanded = true,
        colors = FloatingToolbarDefaults.standardFloatingToolbarColors(),
        // M3 Expressive lifts surfaces with tonal color, not drop shadows —
        // the library's default is already Level0 (a flat pill; the Level3
        // token is still a TODO upstream). Pin it explicitly on both states
        // so the TalkBack force-collapse doesn't pop a shadow mid-state;
        // the bar's SurfaceContainer fill separates it from the page.
        expandedShadowElevation = 0.dp,
        collapsedShadowElevation = 0.dp,
        modifier = modifier,
    ) {
        Spacer(Modifier.width(4.dp))
        LsexNavToolbarItem(
            selected = tab == MainTab.Home,
            selectedIcon = MaterialSymbols.OutlinedFilled.Home,
            label = "Home",
            onClick = { onSelect(MainTab.Home) },
        )
        LsexNavToolbarItem(
            selected = tab == MainTab.Share,
            selectedIcon = MaterialSymbols.OutlinedFilled.Compare_arrows,
            label = sendLabel,
            onClick = { onSelect(MainTab.Share) },
        )
        LsexNavToolbarItem(
            selected = tab == MainTab.Settings,
            selectedIcon = MaterialSymbols.OutlinedFilled.Settings,
            label = settingsLabel,
            onClick = { onSelect(MainTab.Settings) },
        )
        Spacer(Modifier.width(4.dp))
    }
}

/**
 * The improvised navbar, landscape / wide windows (Ernest,
 * 2026-11-15 — UDYAT's design): the same floating toolbar stood
 * upright (VerticalFloatingToolbar), but ICONS ONLY — no labels, so
 * the rail stays slim — and the selected icon sits in a CIRCLE of
 * secondaryContainer instead of a pill segment.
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
                MainTab.Settings,
                MaterialSymbols.Outlined.Settings,
                MaterialSymbols.OutlinedFilled.Settings,
            ),
        )
        for ((target, icon, selectedIcon) in items) {
            val selected = tab == target
            val circle by animateColorAsState(
                targetValue = if (selected) {
                    MaterialTheme.colorScheme.secondaryContainer
                } else {
                    Color.Transparent
                },
                label = "sideNavCircle",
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
                        MaterialTheme.colorScheme.onSecondaryContainer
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
                    checkedContainerColor = MaterialTheme.colorScheme.primary,
                    checkedContentColor = MaterialTheme.colorScheme.onPrimary,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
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
                    Text(label, maxLines = 1, softWrap = false)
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
) {
    val strings = LocalStrings.current
    val connState by connectivity.state.collectAsState()
    val localIp by controller.localIpAddress.collectAsState()
    val history by controller.history.collectAsState()
    val devices by controller.devices.collectAsState()
    val outbox by controller.outbox.collectAsState()
    var historyExpanded by rememberSaveable { mutableStateOf(true) }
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
    val pageListState = rememberLazyListState()
    Column(Modifier.fillMaxSize()) {
        LsexPageHeader(
            scrolled = pageListState.canScrollBackward,
            containerColor = pageBackground(),
        ) { LsexWordmark() }
        LazyColumn(
            Modifier.fillMaxWidth().weight(1f),
            state = pageListState,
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
                shape = RoundedCornerShape(LsexCornerCard),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        // Concentric with the card's 36dp top-left corner arc:
                        // the arc's center sits at (36, 36) from the card edge.
                        // The avatar is 52dp (radius 26), so shifting it
                        // left/up 8dp moves its center from (18+26, 18+26)=(44,44)
                        // to (36, 36) — exactly on the corner arc's center.
                        modifier = Modifier.offset(x = (-8).dp, y = (-8).dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(52.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    avatarIcon(settings.avatar)
                                        ?: deviceIcon(local.deviceType),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(26.dp),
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
                    // Ernest (2026-11-13): the chips read (IP) (Port)
                    // (Protocol) — the current IP replaces the HTTPS
                    // chip in this view.
                    // Concentric with the card's 36dp bottom-left corner arc:
                    // the leading chip is a 24dp pill (radius 12), so its
                    // left arc center must sit at (36, 36) from the card
                    // corner to share the card arc's center. The column's
                    // 18dp padding puts the row's origin at (18, ...); the
                    // chips' natural bottom-left lands the leading arc center
                    // at (10+12, bottom-inset+12) = (22, ...) — 14dp short
                    // horizontally and 6dp low vertically. Shift right 14dp
                    // + up 6dp so the leading chip's arc center lands on
                    // (36, 36), concentric with the card's bottom-left arc
                    // (the same rule the avatar above follows).
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.offset(x = 14.dp, y = (-6).dp),
                    ) {
                        InfoChip(localIp ?: "No IP")
                        InfoChip("Port ${local.port}")
                        InfoChip("Protocol 2.2")
                    }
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
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    modifier = Modifier.size(40.dp),
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            MaterialSymbols.Outlined.Wifi,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        )
                                    }
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        when (connState.wifiEnabled) {
                                            true -> "Wi-Fi is on"
                                            false -> "Wi-Fi is off"
                                            null -> "Wi-Fi"
                                        },
                                        style = MaterialTheme.typography.bodyLarge,
                                    )
                                    Text(strings.devicesFindEachOther,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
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
                                                color = MaterialTheme.colorScheme.primary,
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
                                Text(
                                    strings.startHotspotNote,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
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
                                Text(strings.networkName.fill(hotspot.ssid), style = MaterialTheme.typography.bodyLarge)
                                if (hotspot.password.isNotEmpty()) {
                                    Text(strings.passwordValue.fill(hotspot.password), style = MaterialTheme.typography.bodyLarge)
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
                                Text(
                                    "Wi-Fi Direct connects two devices without any network. Start a group here, or join from the other device.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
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
                                Text(strings.networkName.fill(direct.ssid), style = MaterialTheme.typography.bodyLarge)
                                if (direct.password.isNotEmpty()) {
                                    Text(strings.passwordValue.fill(direct.password), style = MaterialTheme.typography.bodyLarge)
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
                        LinearProgressIndicator(Modifier.fillMaxWidth())
                    }
                }
            }
        }

        // ── History ──
        // The list pattern UDYAT nailed and Ernest pointed at
        // (v0.10.0): ONE segmented Minus-style group directly on the
        // page background — header is the group's first tile, the
        // expand chevron rides in the vertical pill, rows are the
        // remaining tiles with 3dp seams. (Earlier sin: the whole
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
                    onClick = { historyExpanded = !historyExpanded },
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
                                    modifier = Modifier.padding(
                                        horizontal = 16.dp, vertical = 4.dp,
                                    ),
                                )
                            }
                        } else {
                            Text(strings.nothingYetFinished,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 16.dp),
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
                Box(Modifier.fillMaxWidth().height(320.dp)) {
                    QrScannerView(modifier = Modifier.fillMaxSize(), onCode = { code ->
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
                            else -> homeNote = "That code isn't a Wi-Fi or link code"
                        }
                    })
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
        title = { Text(if (isHotspot) "Hotspot settings" else "Wi-Fi Direct settings") },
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
                LoadingIndicator(Modifier.size(40.dp))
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
                    LsexSegmentedItem(
                        index = index,
                        count = visible.size,
                        selected = checked,
                        onClick = { toggleApp(app) },
                        leading = {
                            AppIcon(app.packageName, Modifier.size(42.dp))
                        },
                        supporting = { Text(formatSize(app.apkSize)) },
                        trailing = {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { toggleApp(app) },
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
            LsexMenuGroup(selectable = true) {
                options.forEachIndexed { index, label ->
                    LsexMenuItem(
                        text = label,
                        onClick = { onSelect(index); open = false },
                        index = index,
                        count = options.size,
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
                LsexSegmentedItem(
                    index = index,
                    count = visible.size,
                    selected = checked,
                    onClick = { onToggleItem(item) },
                    leading = {
                        BrowserThumbnail(
                            item,
                            Modifier.size(42.dp)
                                .clip(RoundedCornerShape(ThumbnailCorner)),
                        )
                    },
                    supporting = { Text(formatSize(item.size)) },
                    trailing = {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { onToggleItem(item) },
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
            LoadingIndicator(Modifier.size(44.dp))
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
                        LsexSegmentedItem(
                            index = index,
                            count = loaded.size,
                            selected = checked,
                            onClick = { onToggleItem(item) },
                            leading = {
                                BrowserThumbnail(
                                    item,
                                    Modifier.size(42.dp)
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
                                    Checkbox(
                                        checked = checked,
                                        onCheckedChange = { onToggleItem(item) },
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
                        Box(
                            Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(LsexCornerCard))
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
                                            MaterialTheme.colorScheme.primary.copy(alpha = 0.35f),
                                        ),
                                )
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(6.dp)
                                        .size(22.dp),
                                ) {
                                    Icon(
                                        MaterialSymbols.Outlined.Check,
                                        contentDescription = strings.selected,
                                        tint = MaterialTheme.colorScheme.onPrimary,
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
        Row(verticalAlignment = Alignment.CenterVertically) {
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
                modifier = Modifier.weight(1f),
            ) {}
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
                                    settings.copy(folderSorts = settings.folderSorts - currentPath)
                                },
                            )
                        }
                    }
                } else {
                    null
                },
            )
        }
        val loaded = entries
        when {
            loaded == null -> Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                LoadingIndicator(Modifier.size(44.dp))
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
                            leading = {
                                if (item.isFolder) {
                                    Icon(
                                        MaterialSymbols.Outlined.Folder,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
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
                                        tint = MaterialTheme.colorScheme.primary,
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
                                        Checkbox(
                                            checked = if (item.isFolder) {
                                                folderChecked
                                            } else {
                                                fileChecked
                                            },
                                            onCheckedChange = {
                                                if (item.isFolder) {
                                                    onToggleFolder(item)
                                                } else {
                                                    onToggleFile(item)
                                                }
                                            },
                                        )
                                    }
                                    if (item.isFolder) {
                                        Icon(
                                            MaterialSymbols.Outlined.Chevron_right,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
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
            tint = MaterialTheme.colorScheme.primary,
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
        Text(strings.textStagedNote,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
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
                horizontalArrangement = Arrangement.spacedBy(2.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
            if (item !is StagedItem.FolderItem) {
                // Open — the door glyph from the mockup (v0.11.0: this
                // is its own action again, distinct from Edit).
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.secondaryContainer,
                    content = MaterialTheme.colorScheme.onSecondaryContainer,
                    icon = MaterialSymbols.Outlined.Logout,
                    description = "Open",
                ) {
                    scope.launch { state.snapTo(0) }
                    onOpen()
                }
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.secondaryContainer,
                    content = MaterialTheme.colorScheme.onSecondaryContainer,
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
                color = MaterialTheme.colorScheme.secondaryContainer,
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
                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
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
 * Where a device card sits in the Nearby-devices list. STANDALONE is a
 * one-device list and keeps the selected-state pill morph; the Group*
 * positions are segments of the JOINED multi-device group (Ernest,
 * 2026-11-19: same 3dp-seam grouping as the Settings lists), where the
 * selection is a color change only — a 50dp pill mid-group would tear
 * the joined silhouette apart.
 */
private enum class DeviceGroupPosition {
    Standalone,
    GroupFirst,
    GroupMiddle,
    GroupLast,
}

/**
 * Device row, Ernest's mockup anatomy: unselected = pale card with a
 * primary avatar circle; selected = the whole card turns into a
 * saturated full pill (background color AND shape change — no check
 * icon; STANDALONE lists only — group rows change color only), with
 * platform + IP chips and info / favorite actions.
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
    // ONE 0..1 progress drives EVERY selected-state visual — shape and
    // all colors — so no property can end up on the wrong side of the
    // transition. The previous per-property `animateValueAsState`
    // (compose 1.13.0-alpha01) never updates after its first
    // composition: the card's container froze on the unselected color
    // while the content snapped to the selected palette — onPrimary on
    // surfaceContainer, i.e. the "selected but unselected colors" mess.
    val selectedProgress by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0f,
        animationSpec = tween(250),
        label = "deviceSelect",
    )
    val shape = when (position) {
        // Standalone cards keep the selected-state pill morph; a row
        // inside a joined group keeps its segment silhouette and lets
        // the selection be a COLOR change only (the way the Settings
        // rows do it).
        DeviceGroupPosition.Standalone ->
            RoundedCornerShape(lerp(LsexCornerSegment, 50.dp, selectedProgress))
        DeviceGroupPosition.GroupFirst -> minusSegmentShape(first = true, last = false)
        DeviceGroupPosition.GroupMiddle -> minusSegmentShape(first = false, last = false)
        DeviceGroupPosition.GroupLast -> minusSegmentShape(first = false, last = true)
    }
    val container = lerp(scheme.surfaceContainer, scheme.primary, selectedProgress)
    val content = lerp(scheme.onSurface, scheme.onPrimary, selectedProgress)
    val subdued = lerp(
        scheme.onSurfaceVariant,
        scheme.onPrimary.copy(alpha = 0.85f),
        selectedProgress,
    )
    // Ernest's mockup, measured from his Share design (2026-11-13):
    // NO progress fill inside the card. The solid bar floats a few
    // px BEHIND/BELOW the card — not stuck to it (a real gap) — and
    // its ends line up with the END OF THE CARD'S BOTTOM CURVE on
    // each side: inset = the card's corner radius. Selected cards
    // are near-pills (wide inset), unselected cards use their
    // normal-state radius (narrower inset) — his addition.
    Column(Modifier.fillMaxWidth()) {
        Card(
            onClick = onClick,
            colors = CardDefaults.cardColors(containerColor = container, contentColor = content),
            shape = shape,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column {
        Row(
            // LEFT padding is 0 on purpose: the avatar is 56dp, so its
            // circle's center lands exactly at LsexCornerSegment (28dp)
            // from the row's edge — the center of the card's large corner
            // arc. That is the SAME concentric rule the Settings rows use
            // (MinusLeadingChipInset: 28 − 40/2 = 8dp inset for a 40dp
            // chip), generalized to this bigger avatar: inset = corner −
            // diameter/2 = 28 − 56/2 = 0. Only the right inset is kept,
            // to breathe next to the trailing action icons.
            Modifier.padding(
                start = 0.dp,
                end = 12.dp,
                top = 14.dp,
                bottom = 14.dp,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Surface(
                shape = CircleShape,
                color = lerp(scheme.primary, scheme.onPrimary, selectedProgress),
                modifier = Modifier.size(56.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        // A peer's custom avatar (LSEx-only field) wins
                        // over the generic type glyph.
                        avatarIcon(device.avatar)
                            ?: deviceIcon(device.info.deviceType),
                        contentDescription = null,
                        tint = lerp(scheme.onPrimary, scheme.primary, selectedProgress),
                        modifier = Modifier.size(26.dp),
                    )
                }
            }
            Spacer(Modifier.width(DeviceCardAvatarGap))
            Text(
                device.info.alias,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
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
                        lerp(scheme.primary, scheme.onPrimary.copy(alpha = 0.85f), selectedProgress)
                    } else {
                        subdued
                    },
                )
            }
        }
        // The model / IP / port chips live on their own line under the
        // header row, aligned with the name column (avatar + gap in) so
        // they read as metadata, not as part of the tappable header.
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = DeviceCardAvatarGap + 56.dp, end = 12.dp, bottom = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            DeviceInfoChip(
                text = device.info.deviceModel ?: device.info.deviceType?.name ?: "device",
                container = lerp(
                    scheme.surfaceContainerHighest,
                    scheme.onPrimary.copy(alpha = 0.22f),
                    selectedProgress,
                ),
                content = content,
            )
            DeviceInfoChip(
                text = device.ip,
                container = lerp(
                    scheme.surfaceContainerHighest,
                    scheme.onPrimary.copy(alpha = 0.22f),
                    selectedProgress,
                ),
                content = content,
            )
            DeviceInfoChip(
                text = "Port ${device.info.port}",
                container = lerp(
                    scheme.surfaceContainerHighest,
                    scheme.onPrimary.copy(alpha = 0.22f),
                    selectedProgress,
                ),
                content = content,
            )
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
                        // The bar's ends follow the row's own bottom curve:
                        // the standalone card's animated 28→36dp, a group
                        // row's outer 28dp — its seam corners (4dp) are too
                        // small to line a floating bar up with.
                        horizontal = if (position == DeviceGroupPosition.Standalone) {
                            lerp(LsexCornerSegment, 36.dp, selectedProgress)
                        } else {
                            MinusGroupOuterCorner
                        },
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
                tint = MaterialTheme.colorScheme.primary,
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
            Text(url, style = MaterialTheme.typography.titleMedium)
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
        color = MaterialTheme.colorScheme.primary,
    )
}

// ── Settings: Minus-faithful segmented lists ──────────────────────────────
//
// Copied from Minus's settings (Ernest's main MD3E reference): a group is
// a column of individual surfaceContainer tiles separated by 3dp gaps,
// position corners 28dp outer / 4dp inner, group headers in the
// emphasized label style in primary, a 40dp icon circle per row
// (surfaceContainerHighest + primary glyph; active swaps to
// onSecondaryContainer + secondaryContainer), whole-row switch targets
// with a divider and a decorative switch, and selectable rows that light
// up in secondaryContainer. Everything is scheme tokens, so monochrome
// stays legible by construction — no fixed hues anywhere.

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusGroupHeader(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelLargeEmphasized,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = 4.dp, bottom = 10.dp),
    )
}

/**
 * One settings group: optional header + tiles spaced 3dp. Each row
 * receives its index, the row count, and its position shape.
 */
@Composable
private fun MinusGroup(
    title: String?,
    rows: List<@Composable (Int, Int, RoundedCornerShape) -> Unit>,
) {
    Column {
        if (title != null) MinusGroupHeader(title)
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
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
    val bg = lerp(scheme.surfaceContainerHighest, scheme.onSecondaryContainer, activeProgress)
    val fg = lerp(scheme.primary, scheme.secondaryContainer, activeProgress)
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
 * The seam between two rows of a Minus group.
 *
 * The upstream `minusGroupItems` spaced its rows 3dp apart; the
 * official segmented list's own gap token (`ListItemDefaults.
 * SegmentedGap`) is 2dp. The upstream value is kept — the groups
 * should still look the way the author drew them.
 */
private val MinusGroupRowGap = 3.dp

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
 * [LsexCornerSegment] — the app's list tier, and the same corner Material 3
 * Expressive gives a segmented list's group ends
 * (`ListTokens.ContainerShape = CornerLarge` → `shapes.large` = 28dp). This
 * is deliberately large: the whole design language is "soft, round, big
 * radius", and shrinking the group ends to 20dp left the lists looking like
 * a different app than the 36dp cards sitting next to them.
 */
private val MinusGroupOuterCorner = LsexCornerSegment

/** The corner where two segments of one group meet. */
private val MinusGroupInnerCorner = LsexCornerSeam

/** The circular chip a row's leading slot carries ([MinusLeadingIcon]). */
private val MinusLeadingChipDiameter = 40.dp

/**
 * The avatar→text gap in [DeviceCard], kept a named constant so the first
 * info pill's leading corner can be derived from it instead of a parallel
 * magic number.
 */
private val DeviceCardAvatarGap = 14.dp

/**
 * One metadata chip (model / IP / port) on the DeviceCard's info line — a
 * stadium label that sits under the header row, aligned with the name column.
 */
@Composable
private fun DeviceInfoChip(
    text: String,
    container: Color,
    content: Color,
) {
    Surface(
        shape = CircleShape,
        color = container,
    ) {
        Text(
            text,
            style = MaterialTheme.typography.labelMedium,
            color = content,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            maxLines = 1,
        )
    }
}

/**
 * The leading inset that puts the chip's circle CONCENTRIC with the row's
 * large corner.
 *
 * The cap arc (radius [LsexCornerSegment]) is centered `LsexCornerSegment`
 * in from the row's edge, so the 40dp chip centers on the same point:
 * 28 − 20 = 8dp of row background stays as a ring around the chip
 * (Ernest, 2026-11-19 — single-line rows measure 2× the corner, 56dp, and
 * the chip sits on the cap arc's center). A multi-line row is taller than
 * the cap, so there its chip only keeps this X and centers vertically.
 */
private val MinusLeadingChipInset = LsexCornerSegment - MinusLeadingChipDiameter / 2

/**
 * A 40–42dp thumbnail in a row's leading slot.
 *
 * Concentric with the row it sits in: the row rounds at
 * [LsexCornerSegment] and the leading slot now sits at
 * [MinusLeadingChipInset] from the edge (the same inset that puts the
 * circular chips concentric), so the thumbnail that lines up with them
 * rounds by `28 − 8 = 20`. Written as the formula rather than the number
 * so it follows if either side moves — the row's vertical padding is 0dp
 * (the height comes from the container token), so only the horizontal
 * inset can be the reference: there is no radius that is concentric with
 * two different insets at once.
 */
private val ThumbnailCorner = lsexInnerCorner(LsexCornerSegment, MinusLeadingChipInset)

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
 * The shape of option [index] of [count] inside an expanded panel.
 *
 * The panel's option list continues the SAME group, so an option's
 * outer corners only round when it is the group's last segment —
 * [endsGroup] says whether the header owning the panel is the group's
 * last row.
 */
private fun minusPanelOptionShape(
    index: Int,
    count: Int,
    endsGroup: Boolean,
): RoundedCornerShape = minusSegmentShape(
    first = false,
    last = endsGroup && index == count - 1,
)

/**
 * [MinusGroup] flattened into the Settings LazyColumn (Ernest,
 * 2026-11-15: "slow while scrolling the settings"). A group used to
 * be ONE lazy item, so a whole group — up to ~15 rows — composed in
 * a single frame when it scrolled in. Here every row is its own
 * lazy item and composes individually. The spacing reproduces
 * MinusGroup's exactly: the header keeps its own 10dp below it,
 * rows sit 3dp apart, and the list's 22dp group gap rides as the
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
                bottom = if (index == rows.lastIndex) MinusGroupGap else MinusGroupRowGap,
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
 * tile fills with secondaryContainer and its corners morph toward
 * extraLarge (28dp), and the icon circle goes active. The Switch itself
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
    // uses: 28dp at the group ends, 4dp in the middle. This row used
    // to compute its own (16dp) ends, one more corner scale on the page.
    val resting = historyTileShape(index, count)
    // The official selectable list item carries BOTH the selected
    // shape and the press shape, and animates between them on the
    // library's motion tokens. The earlier hand-rolled version
    // interpolated the corner radius with a private spring and had
    // no press morph at all.
    LsexSegmentedItem(
        index = index,
        count = count,
        selected = checked,
        modifier = Modifier.fillMaxWidth(),
        shapesOverride = ListItemDefaults.shapes(
            shape = resting,
            // Selected: the corners round out to 28dp, the way the
            // tile used to morph by hand.
            selectedShape = RoundedCornerShape(LsexCornerSegment),
            pressedShape = RoundedCornerShape(LsexCornerSegment),
            focusedShape = resting,
            hoveredShape = resting,
            draggedShape = resting,
        ),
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
                        scheme.onSecondaryContainer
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
                Switch(checked = checked, onCheckedChange = null)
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
 * Figma design kit, not the code library — so it is built here to
 * the kit's geometry: 24x40dp pill, fully rounded,
 * surfaceContainerHighest, 20dp glyph in onSurfaceVariant.
 */
@Composable
internal fun PillChevron(
    icon: androidx.compose.ui.graphics.vector.ImageVector =
        MaterialSymbols.Outlined.Chevron_right,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    Surface(
        shape = RoundedCornerShape(LsexCornerSegment),
        color = scheme.secondaryContainer,
        modifier = modifier.size(width = 30.dp, height = 42.dp),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                icon,
                contentDescription = null,
                tint = scheme.onSecondaryContainer,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

/**
 * The segmented-list colours for every app list (material3 1.11's
 * segmentedColors() defaults the container to a near-transparent
 * tone, so it is pinned to the M3 segmented-list tokens:
 * surfaceContainer, secondaryContainer when selected).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun lsexSegmentedColors(): ListItemColors =
    ListItemDefaults.segmentedColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
    )

/**
 * The content padding of EVERY row in the app.
 *
 * The upstream rows were hand-written: a `Surface` carrying
 * `padding(horizontal = 16.dp, vertical = 12.dp)`. The library's list
 * item ships 10dp top and bottom, so a row that moved onto
 * [SegmentedListItem] silently became 4dp shorter — and the rows that
 * stayed hand-written kept their 12dp. Two row heights on one page,
 * which is exactly the "the rows are spaced differently" complaint.
 * One padding for every row now, the upstream one.
 */
private val MinusRowContentPadding = PaddingValues(
    start = 16.dp,
    end = 16.dp,
    top = 12.dp,
    bottom = 12.dp,
)

/**
 * The list item's content padding. Zero vertical: the row heights come
 * from the library's container tokens exactly (one line 56dp = 2× the
 * corner, two lines 72dp, three 88dp) — the default 10dp top/bottom here
 * would ride on top of the token height and push a single-line row to
 * 60dp, past the concentric geometry, while squashing the 40dp chip into
 * what's left.
 */
private val LsexRowContentPaddingWithLeading = PaddingValues(
    start = MinusLeadingChipInset,
    end = 16.dp,
)

/** Same, for rows with no leading slot: the text keeps the 16dp inset
 * (the chip's 8dp would hug the cap). */
private val LsexRowContentPaddingNoLeading = PaddingValues(
    start = 16.dp,
    end = 16.dp,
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
 * group's first row rounds at the top (28dp), the rows in between keep
 * the small corner (4dp), the last row rounds at the bottom, and a
 * lone item is 28dp all round. The library's own `segmentedShapes()`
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
    // ([historyTileShape]): the group's first row rounds at the top,
    // the rows in between keep the small 4dp corner, the last row
    // rounds at the bottom.
    //
    // The library's own `segmentedShapes` would give 16dp here while
    // the Minus groups give 20dp — two scales for the same visual
    // job, which is what made the page look assembled from two
    // different apps. One scale now: the Minus one, because that is
    // the app's own drawing.
    val resting = historyTileShape(index, count)
    // The pressed state rounds out further, matching the library's
    // own motion (resting corner -> a roomier corner under the
    // finger). Every shape in the set is a `RoundedCornerShape`, so
    // the library interpolates the corner radii.
    val pressed = RoundedCornerShape(LsexCornerSegment)
    return ListItemDefaults.shapes(
        shape = resting,
        selectedShape = resting,
        pressedShape = pressed,
        focusedShape = resting,
        hoveredShape = resting,
        draggedShape = resting,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun LsexSegmentedItem(
    index: Int,
    count: Int,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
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
    SegmentedListItem(
        selected = selected,
        onClick = onClick ?: {},
        modifier = modifier.fillMaxWidth(),
        shapes = shapesOverride ?: lsexSegmentedShapes(index, count),
        colors = lsexSegmentedColors(),
        // The library's default (`ListItemDefaults.verticalAlignment()`) is
        // only CenterVertically while the row is SHORT — past
        // `InteractiveListVerticalAlignmentBreakpoint` it flips to Top, so
        // a wrapped two-line subtitle pushes the text down and the leading
        // icon floats high of the text block's center. The Minus look pins
        // icon + text + trailing to one centered group at any row height.
        verticalAlignment = Alignment.CenterVertically,
        // Concentric leading chip + token-exact row heights; rows without
        // a leading slot keep the text at the standard 16dp inset.
        contentPadding =
            if (leading == null) {
                LsexRowContentPaddingNoLeading
            } else {
                LsexRowContentPaddingWithLeading
            },
        leadingContent = leading,
        supportingContent = supporting,
        trailingContent = trailing,
        content = content,
    )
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
    leading: @Composable (() -> Unit)? = null,
    trailing: @Composable (() -> Unit)? = null,
    onClick: (() -> Unit)? = null,
) {
    LsexSegmentedItem(
        index = index,
        count = count,
        modifier = modifier,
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
    // The rows sit at 20dp (group ends) or 4dp (group middles); the
    // pressed corner is one step rounder in every case.
    val pressed = RoundedCornerShape(LsexCornerSegment)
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
                expanded != null -> Icon(
                    if (expanded) {
                        MaterialSymbols.Outlined.Expand_less
                    } else {
                        MaterialSymbols.Outlined.Expand_more
                    },
                    contentDescription = null,
                    tint = scheme.onSurfaceVariant,
                )
                value != null -> Text(
                    value,
                    style = MaterialTheme.typography.labelLarge,
                    color = scheme.primary,
                )
                else -> Icon(
                    MaterialSymbols.Outlined.Chevron_right,
                    contentDescription = null,
                    tint = scheme.onSurfaceVariant,
                )
            }
        },
    ) {
        Text(title, style = MaterialTheme.typography.bodyMediumEmphasized)
    }
}

/** One option inside an expanded accordion (Minus selectable row). */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusSelectableRow(
    shape: RoundedCornerShape,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val strings = LocalStrings.current
    val scheme = MaterialTheme.colorScheme
    // A checked option rounds out to the group's own outer corner; it
    // used to use 16dp, a third corner scale nobody else in the app
    // draws with.
    val resting = if (selected) RoundedCornerShape(MinusGroupOuterCorner) else shape
    LsexSegmentedItem(
        index = 0,
        count = 1,
        selected = selected,
        modifier = Modifier.fillMaxWidth(),
        shapesOverride = minusRowShapes(resting = resting),
        onClick = onClick,
        trailing = {
            if (selected) {
                Icon(
                    MaterialSymbols.Outlined.Check,
                    contentDescription = strings.selected,
                    tint = scheme.primary,
                )
            }
        },
        content = {
            Text(
                label,
                style = MaterialTheme.typography.bodyMedium,
                color = if (selected) {
                    scheme.onSecondaryContainer
                } else {
                    scheme.onSurface
                },
            )
        },
    )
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
 * The gap above the panel is [MinusGroupRowGap] — the same 3dp seam
 * every other pair of rows in the group uses, so opening a picker does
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
            Column(Modifier.padding(top = MinusGroupRowGap)) {
                panel(index == count - 1)
            }
        }
    }
}

/**
 * A picker row: a group row that unfolds its options underneath.
 *
 * The options are segments of the same group, not a nested card — the
 * expanded block therefore ends exactly where the group ends, with the
 * group's own 20dp corner, and the seams between options stay at the
 * group's 3dp.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MinusPickerRow(
    index: Int,
    count: Int,
    expanded: Boolean,
    icon: ImageVector,
    title: String,
    value: String,
    onClick: () -> Unit,
    options: List<Pair<String, String>>,
    selectedValue: String,
    onSelect: (String) -> Unit,
) {
    MinusExpandableRow(
        index = index,
        count = count,
        expanded = expanded,
        header = { shape ->
            MinusNavRow(
                shape = shape,
                icon = icon,
                title = title,
                value = value,
                expanded = expanded,
                onClick = onClick,
            )
        },
    ) { groupEnd ->
        Column(verticalArrangement = Arrangement.spacedBy(MinusGroupRowGap)) {
            options.forEachIndexed { optionIndex, (optionValue, label) ->
                MinusSelectableRow(
                    shape = minusPanelOptionShape(
                        index = optionIndex,
                        count = options.size,
                        endsGroup = groupEnd,
                    ),
                    label = label,
                    selected = selectedValue == optionValue,
                    onClick = { onSelect(optionValue) },
                )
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
    val options = listOf(
        MaterialSymbols.OutlinedFilled.Brightness_4 to "System",
        MaterialSymbols.OutlinedFilled.Light_mode to "Light",
        MaterialSymbols.OutlinedFilled.Dark_mode to "Dark",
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
                Text(label, maxLines = 1)
            }
        }
    }
}
/** Copy-to-clipboard button with a brief check-mark confirmation. */
@Composable
private fun CopyButton(text: String) {
    val strings = LocalStrings.current
    val scheme = MaterialTheme.colorScheme
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    LaunchedEffect(copied) {
        if (copied) {
            delay(1200)
            copied = false
        }
    }
    LsexIconButton(
        onClick = {
            clipboard.setText(AnnotatedString(text))
            copied = true
        },
        // Not flat: the same 40dp chip the leading icons use, so the
        // button reads as a button (surfaceContainerHighest circle)
        // instead of a bare glyph floating in the row.
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = scheme.surfaceContainerHighest,
        ),
    ) {
        Icon(
            if (copied) {
                MaterialSymbols.Outlined.Check
            } else {
                MaterialSymbols.Outlined.Content_copy
            },
            contentDescription = strings.copyAddress,
            tint = if (copied) scheme.primary else scheme.onSurfaceVariant,
        )
    }
}


/** Where LSEx releases live — the link the Share page hands out. */
private const val LSEX_RELEASES_URL =
    "https://github.com/kurokawaerne/localsend-expressive/releases"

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
    val scheme = MaterialTheme.colorScheme
    val clipboard = LocalClipboardManager.current
    var copied by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().background(pageBackground())) {
        LsexPageHeader(
            scrolled = false,
            containerColor = pageBackground(),
            onBack = onDismiss,
        ) {
            LsexPageTitle(strings.shareLsex)
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
        ) {
            Text(
                strings.shareAppIntro,
                style = MaterialTheme.typography.bodyMedium,
                color = scheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(20.dp))
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(3.dp),
                // The 16dp page padding already sits between the list and
                // the screen edge, so only the remainder is needed here.
                contentPadding = PaddingValues(
                    bottom = LsexFloatingBarClearance - 16.dp,
                ),
            ) {
                item {
                    MinusNavRow(
                        shape = RoundedCornerShape(LsexCornerSegment),
                        icon = MaterialSymbols.OutlinedFilled.Link,
                        title = strings.copyDownloadLink,
                        subtitle = if (copied) "Copied" else LSEX_RELEASES_URL,
                        onClick = {
                            clipboard.setText(AnnotatedString(LSEX_RELEASES_URL))
                            copied = true
                        },
                    )
                }
                item {
                    MinusNavRow(
                        shape = RoundedCornerShape(LsexCornerSegment),
                        icon = MaterialSymbols.OutlinedFilled.Bluetooth,
                        title = strings.shareViaBluetooth,
                        subtitle = strings.opensShareSheetBluetooth,
                        onClick = { shareText(LSEX_RELEASES_URL) },
                    )
                }
                item {
                    MinusNavRow(
                        shape = RoundedCornerShape(LsexCornerSegment),
                        icon = MaterialSymbols.OutlinedFilled.Open_in_new,
                        title = strings.openReleasesPage,
                        subtitle = strings.everyVersionWithNotes,
                        onClick = { openUrl(LSEX_RELEASES_URL) },
                    )
                }
                item {
                    // Quick Share joins when the protocol lands (its own
                    // release after v0.12.4 — see the research notes).
                    MinusNavRow(
                        shape = RoundedCornerShape(LsexCornerSegment),
                        icon = MaterialSymbols.OutlinedFilled.Share,
                        title = strings.quickShare,
                        subtitle = strings.comingInFutureUpdate,
                        onClick = {},
                    )
                }
            }
        }
    }
}

/**
 * The Donate page (Ernest, 2026-11-13): ONE section reached from a
 * single Settings entry — his words and wallets, every address with
 * a copy button.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun DonateContent(onDismiss: () -> Unit) {
    val strings = LocalStrings.current
    val scheme = MaterialTheme.colorScheme
    val ltcAddress = "ltc1q2t7pg8xyyqvu2cm2jxpxtqcxr5layxztf32q5g"
    val wallets = listOf(
        "Bitcoin (BTC)" to "bc1qvfr0kk56lhjn72fklaeg83flq3tjapls6gtpmy",
        "Bitcoin Cash (BCH)" to
            "qpg572zm69ln9tskesg4lptqjdde29260uqqvg4zpk",
        "TON" to "UQAOQmzcUNKFfyvKMr8z5dTK1rBdj1D4uopw0G9Lxnpp6lw3",
        "USDT (TRC20 · Tron)" to "TVfwxMMa4dsAsRmd6VNkV1sUcGFK8TKwSA",
        "USDT (ERC20 · Ethereum)" to
            "0x796759d5c38fF7CF1b452b8AB92a5ec23f16CC66",
        "Tron (TRX)" to "TVfwxMMa4dsAsRmd6VNkV1sUcGFK8TKwSA",
        "Ethereum (ETH)" to
            "0x796759d5c38fF7CF1b452b8AB92a5ec23f16CC66",
    )
    val scrollState = rememberScrollState()
    Column(Modifier.fillMaxSize().background(pageBackground())) {
        LsexPageHeader(
            scrolled = scrollState.value > 0,
            containerColor = pageBackground(),
            onBack = onDismiss,
        ) {
            LsexPageTitle(strings.donate)
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp)
                .padding(top = 8.dp, bottom = LsexFloatingBarClearance),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
                Surface(
                    shape = RoundedCornerShape(LsexCornerCard),
                    color = scheme.surfaceContainer,
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        horizontalAlignment =
                            Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            "😺 The QR code is my 🪙Litecoin wallet, " +
                                "which is the preferred coin.",
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                        )
                        QrCode(ltcAddress)
                        Text(strings.litecoin,
                            style = MaterialTheme.typography
                                .bodyMediumEmphasized,
                        )
                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically,
                        ) {
                            Text(
                                ltcAddress,
                                style = MaterialTheme.typography.bodySmall,
                                color = scheme.onSurfaceVariant,
                                fontFamily = FontFamily.Monospace,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(1f),
                            )
                            CopyButton(ltcAddress)
                        }
                    }
                }
                Column(
                    verticalArrangement =
                        Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
                ) {
                    wallets.forEachIndexed { index, (label, address) ->
                        LsexSegmentedItem(
                            index = index,
                            count = wallets.size,
                            supporting = {
                                Text(
                                    address,
                                    fontFamily = FontFamily.Monospace,
                                )
                            },
                            trailing = { CopyButton(address) },
                        ) {
                            Text(label)
                        }
                    }
                }
                Surface(
                    shape = RoundedCornerShape(LsexCornerCard),
                    color = scheme.surfaceContainer,
                ) {
                    Column(
                        Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            "Huge thanks for the support 🙂! ✨",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        Text(
                            "print(\"You're helping me get done " +
                                "with my studies, pay internet and " +
                                "get some snacks\")",
                            style = MaterialTheme.typography.bodySmall,
                            color = scheme.onSurfaceVariant,
                            fontFamily = FontFamily.Monospace,
                        )
                    }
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
 * [header] is what the page is TITLED with, and it sits OUTSIDE the
 * list: the title used to be the list's first item, so it scrolled away
 * with the content and a subpage lost its back arrow the moment you
 * scrolled. The band gets the list's scroll state so it can raise its
 * hairline once content has slid underneath.
 *
 * The padding is the same on every page: 16dp sides, 12dp under the
 * title band, 128dp at the bottom so the last group clears the gesture
 * bar.
 */
@Composable
private fun SettingsPage(
    listState: LazyListState = rememberLazyListState(),
    header: (@Composable (scrolled: Boolean) -> Unit)? = null,
    content: LazyListScope.() -> Unit,
) {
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

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalComposeUiApi::class)
@Composable
internal fun SettingsScreen(
    controller: LocalSendController,
    settings: AppSettings,
    listState: LazyListState = rememberLazyListState(),
    onStackDepthChange: (Int) -> Unit = {},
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

    // Every language the official LocalSend ships (UiStrings.kt).
    val languageOptions = listOf("system" to "System") + UiLanguageOptions
    val deviceTypeOptions = listOf(
        "" to "Automatic",
        "mobile" to "Mobile",
        "desktop" to "Desktop",
        "web" to "Web",
        "headless" to "Headless",
        "server" to "Server",
    )
    val orderOptions = listOf(
        "smallest" to "Smallest files first",
        "arrival" to "Arrival order",
        "largest" to "Largest files first",
        "name" to "By name",
    )

    // ── The page stack ─────────────────────────────────────────────
    //
    // MiUIX's navigation runtime drives the page transition and the
    // edge-swipe back gesture. The pages themselves stay Material 3 —
    // the library is used for the navigation ANIMATION only.
    val backStack = rememberNavBackStack<SettingsRoute>(SettingsRoute.Root)

    // Pushing the same route twice is rejected by the runtime (duplicate
    // contentKey), so every "open a page" call goes through this.
    fun openSettingsPage(route: SettingsRoute) {
        if (backStack.lastOrNull() != route) backStack.add(route)
    }

    // The tab pager gives up horizontal drags while a subpage is open so
    // the edge-swipe back can reach the navigation runtime (see the
    // pager in AppScaffold).
    LaunchedEffect(backStack.size) { onStackDepthChange(backStack.size) }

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
                                        Modifier.padding(18.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier
                                                .size(60.dp)
                                                .clip(CircleShape)
                                                .clickable { showAvatarPicker = true },
                                        ) {
                                            Box(contentAlignment = Alignment.Center) {
                                                Icon(
                                                    avatarIcon(settings.avatar)
                                                        ?: deviceIcon(local.deviceType),
                                                    contentDescription = strings.changeAvatar,
                                                    tint = MaterialTheme.colorScheme.onPrimary,
                                                    modifier = Modifier.size(30.dp),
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
                                                "${local.deviceModel ?: strings.thisDevice} · " +
                                                    strings.tapAvatarToChange,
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
                            // One expandable section holds the whole option
                            // list: the options are the group's next segments,
                            // so they follow its seams and its end corner
                            // instead of forming a card of their own.
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    expanded = expandedPicker == "type",
                                    icon = MaterialSymbols.OutlinedFilled.Info,
                                    title = strings.deviceType,
                                    value = deviceTypeOptions
                                        .firstOrNull { it.first == settings.deviceType }
                                        ?.second ?: "Automatic",
                                    onClick = { togglePicker("type") },
                                    options = deviceTypeOptions,
                                    selectedValue = settings.deviceType,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(deviceType = value),
                                        )
                                        expandedPicker = null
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
                                            Modifier.padding(16.dp),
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
                                icon = MaterialSymbols.OutlinedFilled
                                    .Volunteer_activism,
                                title = strings.donate,
                                subtitle = strings.supportProject,
                                onClick = { openSettingsPage(SettingsRoute.Donate) },
                            )
                        },
                        keyPrefix = "s9",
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
                header = { scrolled ->
                    PageHeader(strings.general, scrolled) { backStack.removeLastOrNull() }
                },
            ) {
                minusGroupItems(
                        title = strings.general,
                        rows = buildList {
                            add { _, _, shape ->
                                // Appearance, laid out like Minus's appearance
                                // screen: mode group, then the "Color scheme"
                                // header over the morphing swatch row.
                                MinusTile(shape) {
                                    Column(
                                        Modifier.padding(vertical = 16.dp),
                                        verticalArrangement =
                                            Arrangement.spacedBy(16.dp),
                                    ) {
                                        Row(
                                            Modifier.padding(horizontal = 16.dp),
                                            verticalAlignment =
                                                Alignment.CenterVertically,
                                        ) {
                                            MinusLeadingIcon(
                                                MaterialSymbols.OutlinedFilled
                                                    .Palette,
                                                false,
                                            )
                                            Spacer(Modifier.width(16.dp))
                                            Text(strings.appearance,
                                                style = MaterialTheme.typography
                                                    .bodyMediumEmphasized,
                                            )
                                        }
                                        Column(
                                            Modifier.padding(horizontal = 16.dp),
                                        ) {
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
                                        }
                                        Column(
                                            verticalArrangement =
                                                Arrangement.spacedBy(8.dp),
                                        ) {
                                            Text(strings.colorScheme,
                                                style = MaterialTheme.typography
                                                    .labelMedium,
                                                color = MaterialTheme.colorScheme
                                                    .onSurfaceVariant,
                                                modifier = Modifier.padding(
                                                    horizontal = 16.dp,
                                                ),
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
                                    subtitle = strings.inFileBrowser,
                                    checked = settings.showHiddenFiles,
                                    onCheckedChange = { on ->
                                        controller.updateSettings(
                                            settings.copy(showHiddenFiles = on),
                                        )
                                    },
                                )
                            }
                            // The options are the group's next segments; see
                            // the "Device type" picker above.
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    expanded = expandedPicker == "language",
                                    icon = MaterialSymbols.OutlinedFilled.Language,
                                    title = strings.language,
                                    value = languageOptions
                                        .firstOrNull { it.first == settings.language }
                                        ?.second ?: "System",
                                    onClick = { togglePicker("language") },
                                    options = languageOptions,
                                    selectedValue = settings.language,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(language = value),
                                        )
                                        expandedPicker = null
                                    },
                                )
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Animation,
                                    title = strings.animations,
                                    subtitle = strings.splashAndMotion,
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
                                    MinusTile(shape) {
                                        Row(
                                            Modifier.padding(
                                                horizontal = 16.dp, vertical = 12.dp,
                                            ),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            MinusLeadingIcon(
                                                MaterialSymbols.OutlinedFilled.Share,
                                                false,
                                            )
                                            Spacer(Modifier.width(16.dp))
                                            Column(Modifier.weight(1f)) {
                                                Text(strings.quickShareTile,
                                                    style = MaterialTheme.typography
                                                        .bodyMediumEmphasized,
                                                )
                                                Text(
                                                    strings.quickTileNote,
                                                    style = MaterialTheme.typography
                                                        .bodySmall,
                                                    color = MaterialTheme.colorScheme
                                                        .onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            add { index, count, _ ->
                                MinusSwitchRow(
                                    index = index,
                                    count = count,
                                    icon = MaterialSymbols.OutlinedFilled.Tune,
                                    title = strings.advancedSettings,
                                    subtitle = strings.advancedSectionsNote,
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
                header = { scrolled ->
                    PageHeader(strings.desktop, scrolled) { backStack.removeLastOrNull() }
                },
            ) {
                if (platformDeviceType() == DeviceType.desktop) {
                minusGroupItems(
                        title = strings.desktop,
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
                header = { scrolled ->
                    PageHeader(strings.receive, scrolled) { backStack.removeLastOrNull() }
                },
            ) {
                minusGroupItems(
                        title = strings.receive,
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
                                        Modifier.padding(16.dp),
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
                header = { scrolled ->
                    PageHeader(strings.sending, scrolled) { backStack.removeLastOrNull() }
                },
            ) {
                if (advanced) {
                minusGroupItems(
                        title = strings.sending,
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
                header = { scrolled ->
                    PageHeader(strings.connection, scrolled) { backStack.removeLastOrNull() }
                },
            ) {
                minusGroupItems(
                        title = strings.connection,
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
                            // The options are the group's next segments; see
                            // the "Device type" picker above.
                            add { index, count, _ ->
                                MinusPickerRow(
                                    index = index,
                                    count = count,
                                    expanded = expandedPicker == "order",
                                    icon = MaterialSymbols.OutlinedFilled.Sort,
                                    title = strings.receiveQueueOrder,
                                    value = orderOptions
                                        .firstOrNull { it.first == settings.receiveOrder }
                                        ?.second ?: "Smallest files first",
                                    onClick = { togglePicker("order") },
                                    options = orderOptions,
                                    selectedValue = settings.receiveOrder,
                                    onSelect = { value ->
                                        controller.updateSettings(
                                            settings.copy(receiveOrder = value),
                                        )
                                        expandedPicker = null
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
                header = { scrolled ->
                    PageHeader(strings.network, scrolled) { backStack.removeLastOrNull() }
                },
            ) {
                minusGroupItems(
                        title = strings.network,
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
                                            Modifier.padding(16.dp),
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
                header = { scrolled ->
                    PageHeader(strings.favorites, scrolled) { backStack.removeLastOrNull() }
                },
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
                            Arrangement.spacedBy(MinusGroupRowGap),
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
                                        MinusGroupRowGap,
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
                                            Modifier.padding(
                                                horizontal = 16.dp,
                                                vertical = 10.dp,
                                            ),
                                            verticalAlignment =
                                                Alignment.CenterVertically,
                                        ) {
                                            Surface(
                                                shape = CircleShape,
                                                color = MaterialTheme.colorScheme
                                                    .secondaryContainer,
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
                                                            .onSecondaryContainer,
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
                                            Modifier.padding(
                                                horizontal = 16.dp,
                                                vertical = 10.dp,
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
        // About → donate / share: pages of THIS stack, so they get the same
        // push transition and the same back handling as every other
        // Settings page. They used to be dialogs with their own slide.
        entry<SettingsRoute.Donate>(swipeDismiss = navSwipeDismiss) {
            DonateContent(onDismiss = { backStack.removeLastOrNull() })
        }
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
 * A page title band: the app's single header, with the page background as
 * its resting colour.
 *
 * It is [LsexPageHeader] plus the one thing every page in this app agrees on
 * (its own background), and [LsexPageTitle] for the text so all levels share
 * one type style. The back arrow and the status bar strip come from the
 * shared component — no page draws its own.
 */
@Composable
private fun PageHeader(
    title: String,
    scrolled: Boolean = false,
    onBack: (() -> Unit)? = null,
) {
    LsexPageHeader(
        scrolled = scrolled,
        containerColor = pageBackground(),
        onBack = onBack,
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
/** Position corners for a segmented list (Minus anatomy): 28dp outer, 4dp inner. */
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
    // UDYAT's list fix, ported (Ernest, 2026-11-14): the swipe buttons
    // are 48dp-wide stadiums as tall as the list item itself — the
    // height arrives through fillMaxHeight() against the reveal row's
    // EXPLICIT measured height (inside a LazyColumn the constraint is
    // unbounded, so an unmeasured fillMaxHeight collapses to the
    // content, ~29dp). The resting corner is the row's own 28dp so the
    // button reads as part of the tile it hides behind; press/hover
    // rounds it out to a full stadium, the same near-pill a selected
    // DeviceCard takes.
    //
    // This one row cannot use the official IconButton: the library's
    // IconButtonImpl pins its own size (`size(smallContainerSize())`)
    // and would squash the stadium into a fixed 40dp square, so the
    // swipe action has to keep a Surface. What is NOT hand-rolled is
    // the timing: the corner travel runs on the official motion
    // scheme's spatial spring instead of a locally chosen one.
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val hovered by interaction.collectIsHoveredAsState()
    val corner by animateDpAsState(
        targetValue = if (pressed || hovered) 50.dp else LsexCornerSegment,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec(),
        label = "swipeButtonShape",
    )
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(corner),
        color = container,
        interactionSource = interaction,
        modifier = Modifier.width(48.dp).fillMaxHeight(),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                icon,
                contentDescription = description,
                tint = content,
                modifier = Modifier.size(24.dp),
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
                container = MaterialTheme.colorScheme.secondaryContainer,
                content = MaterialTheme.colorScheme.onSecondaryContainer,
                icon = MaterialSymbols.Outlined.Close,
                description = "Remove from history",
            ) {
                scope.launch { state.snapTo(0) }
                onRemove()
            }
            if (hasPrimary) {
                SwipeActionButton(
                    container = MaterialTheme.colorScheme.secondaryContainer,
                    content = MaterialTheme.colorScheme.onSecondaryContainer,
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
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                    if (onOpen != null) {
                        LsexIconButton(onClick = onOpen) {
                            Icon(
                                MaterialSymbols.Outlined.Open_in_new,
                                contentDescription = strings.openFile,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                    if (onResend != null) {
                        LsexIconButton(onClick = onResend) {
                            Icon(
                                MaterialSymbols.Outlined.Send,
                                contentDescription = strings.stageForResending,
                                tint = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }
                    if (onCopy != null) {
                        LsexIconButton(onClick = onCopy) {
                            Icon(
                                MaterialSymbols.Outlined.Content_copy,
                                contentDescription = strings.copyText,
                                tint = MaterialTheme.colorScheme.primary,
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
                        MaterialTheme.colorScheme.primary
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
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun OutboxJobCard(
    controller: LocalSendController,
    job: OutboxJob,
    grouped: Boolean = false,
) {
    val strings = LocalStrings.current
    var pin by remember(job.id) { mutableStateOf("") }
    val isActiveJob = job.files.any { it.status == TransferStatus.ACTIVE }
    val doneCount = job.files.count { it.status == TransferStatus.DONE }
    val failedCount = job.files.count { it.status == TransferStatus.FAILED }
    val summary = when {
        job.finished -> "Sent ${formatSize(job.files.sumOf { it.size })}"
        failedCount > 0 -> "$doneCount of ${job.files.size} sent · $failedCount failed"
        else -> "$doneCount of ${job.files.size} sent"
    }
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(LsexCornerSegment),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        ),
    ) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    if (!grouped) {
                        Text(
                            strings.toDevice.fill(job.targetAlias),
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Text(
                        summary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (job.chunked) InfoChip("Resumable")
            }
            job.files.forEach { file ->
                OutboxFileRow(controller, job, file, enabled = !isActiveJob)
            }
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
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (isActiveJob) {
                    LsexOutlinedButton(onClick = { controller.cancelSend() }) {
                        Text(strings.cancelSend)
                    }
                } else {
                    if (!job.finished &&
                        job.files.any { it.status != TransferStatus.DONE }
                    ) {
                        LsexOutlinedButton(onClick = { controller.retryOutboxJob(job.id) }) {
                            Icon(MaterialSymbols.Outlined.Replay, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(strings.retry)
                        }
                    }
                    TextButton(onClick = { controller.dismissOutboxJob(job.id) }) {
                        Text(if (job.finished) "Dismiss" else "Remove")
                    }
                }
            }
        }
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
) {
    val strings = LocalStrings.current
    Surface(
        shape = RoundedCornerShape(LsexCornerSegment),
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
                            TransferStatus.WAITING -> "Waiting · ${formatSize(file.size)}"
                            TransferStatus.CANCELLED -> "Cancelled · ${formatSize(file.size)}"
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
                        tint = MaterialTheme.colorScheme.primary,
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
                        LoadingIndicator(Modifier.size(20.dp))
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
                InfoRow(strings.type, info.deviceType?.name ?: "—")
                InfoRow(strings.address, "${device.ip}:${info.port}")
                InfoRow("Protocol", "${info.version} (${info.protocol})")
                InfoRow("Web share", if (info.download) "Available" else "Off")
                Text(strings.fingerprint,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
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
            color = MaterialTheme.colorScheme.primary,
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
                    tint = MaterialTheme.colorScheme.primary,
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
        shape = RoundedCornerShape(LsexCornerSegment),
        colors = CardDefaults.cardColors(
            containerColor = if (active) scheme.primaryContainer else scheme.surfaceContainerHigh,
            contentColor = if (active) scheme.onPrimaryContainer else scheme.onSurface,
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
                tint = if (active) scheme.onPrimaryContainer else scheme.primary,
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

@OptIn(ExperimentalMaterial3ExpressiveApi::class, ExperimentalMaterial3Api::class)
@Composable
internal fun ShareScreen(
    controller: LocalSendController,
    settings: AppSettings,
    staged: List<StagedItem>,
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
    // with the official indicator, UDYAT-style.
    val ptrState = rememberPullToRefreshState()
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
        isRefreshing = scanning,
        onRefresh = { controller.refreshDiscovery() },
        state = ptrState,
        indicator = {
            PullToRefreshDefaults.Indicator(
                state = ptrState,
                isRefreshing = scanning,
                modifier = Modifier.align(Alignment.TopCenter),
            )
        },
    ) {
    // The wordmark is this page's title band: pinned above the list
    // rather than riding in it, so it holds its place while the page
    // scrolls and only raises a hairline once content moves under it.
    val pageListState = rememberLazyListState()
    Column(Modifier.fillMaxSize()) {
        LsexPageHeader(
            scrolled = pageListState.canScrollBackward,
            containerColor = pageBackground(),
        ) { LsexWordmark() }
        LazyColumn(
            Modifier.fillMaxWidth().weight(1f),
            state = pageListState,
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 12.dp, bottom = 140.dp,
            ),
            // spacedBy(0) like the Settings list: every item carries its
            // own bottom padding, so the device group's 3dp seams and the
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
                // opens and whose shape morphs to a full pill.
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
                                            tint = MaterialTheme.colorScheme.primary,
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

        if (scanning) {
            item {
                Row(
                    Modifier.padding(bottom = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    LoadingIndicator(Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Text(
                        strings.searching,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        if (devices.isEmpty()) {
            item {
                Column(Modifier.padding(bottom = 16.dp)) {
                    Text(
                        "No devices yet. Both devices need the app open on the same network — or start a hotspot / Wi-Fi Direct group on the Home page.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LsexOutlinedButton(onClick = { controller.refreshDiscovery() }) {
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
        // 3dp seams between the cards, seam corners inside, 28dp group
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
                        bottom = if (index == deviceCount - 1) 16.dp else MinusGroupRowGap,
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
                            .clip(RoundedCornerShape(LsexCornerSegment))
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
            Column(
                Modifier.padding(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                tiles.chunked(3).forEach { rowTiles ->
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        rowTiles.forEach { (label, icon, action) ->
                            Surface(
                                shape = RoundedCornerShape(LsexCornerCard),
                                color = MaterialTheme.colorScheme.surfaceContainer,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(92.dp)
                                    .clip(RoundedCornerShape(LsexCornerCard))
                                    .clickable { action() },
                            ) {
                                Column(
                                    Modifier.fillMaxSize(),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center,
                                ) {
                                    Icon(icon, contentDescription = label, modifier = Modifier.size(28.dp))
                                    Spacer(Modifier.height(6.dp))
                                    Text(label, style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }
                        repeat(3 - rowTiles.size) { Spacer(Modifier.weight(1f)) }
                    }
                }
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
        // background, header tile first, pill chevron, 3dp seams.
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
                                    modifier = Modifier.padding(
                                        horizontal = 16.dp, vertical = 4.dp,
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
    Column(
        Modifier
            .fillMaxSize()
            .background(pageBackground()),
    ) {
        // Same header as every other page — the back arrow and the status
        // bar strip come from the shared component, and the "Done" count
        // lives in its trailing actions slot instead of a hand-rolled row.
        LsexPageHeader(
            scrolled = false,
            containerColor = pageBackground(),
            onBack = onDismiss,
            actions = {
                LsexButton(onClick = onDismiss) {
                    Text(strings.doneCount.fill(stagedCount))
                }
            },
        ) {
            LsexPageTitle(strings.addFiles)
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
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
                    CircularProgressIndicator(Modifier.size(20.dp))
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

    // Aggregate for the summary pill at the sheet's bottom (mockup):
    // "Transfer · N/M files · speed · ETA" over everything in flight.
    val scopedIncoming = if (receiving) incoming else emptyList()
    val sendFiles = activeJobs.flatMap { it.files }
    val totalFiles = sendFiles.size + scopedIncoming.size
    val doneFiles = sendFiles.count { it.status == TransferStatus.DONE } +
        scopedIncoming.count { it.status == TransferStatus.DONE }
    val totalBytes = sendFiles.sumOf { it.size } + scopedIncoming.sumOf { it.total }
    val doneBytes = sendFiles.sumOf { it.confirmedBytes } + scopedIncoming.sumOf { it.done }
    val rate = rememberTransferRate(doneBytes)
    val etaSeconds = if (rate > 1 && totalBytes > doneBytes) {
        ((totalBytes - doneBytes) / rate).toLong()
    } else {
        null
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
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        deviceLabel ?: strings.transfers,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f),
                    )
                    if (queuedOffers > 0) {
                        InfoChip("$queuedOffers waiting to send")
                    }
                }
            }
            if (!receiving && activeJobs.isEmpty() && textSend == null && finishedJobs.isEmpty()) {
                item {
                    Text(strings.nothingTransferring,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LsexButton(onClick = onGoToShare) { Text(strings.pickFilesToSend) }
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
                        shape = RoundedCornerShape(LsexCornerSegment),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                strings.textTo.fill(textSend.target.info.alias),
                                style = MaterialTheme.typography.titleMedium,
                            )
                            if (textSend.active) {
                                LinearProgressIndicator(Modifier.fillMaxWidth())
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
            if (activeJobs.isNotEmpty() || finishedJobs.isNotEmpty()) {
                item { SectionTitle(strings.sending) }
                items(activeJobs + finishedJobs, key = { it.id }) { job ->
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        OutboxJobCard(controller, job)
                        if (!job.finished) {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                val stalled = !job.paused &&
                                    job.files.none { it.status == TransferStatus.ACTIVE } &&
                                    job.files.any { it.status == TransferStatus.WAITING }
                                if (job.paused || stalled) {
                                    LsexButton(onClick = { controller.resumeOutboxJob(job.id) }) {
                                        Icon(MaterialSymbols.Outlined.Play_arrow, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text(strings.resume)
                                    }
                                } else if (job.files.any { it.status == TransferStatus.ACTIVE }) {
                                    LsexOutlinedButton(onClick = { controller.pauseOutboxJob(job.id) }) {
                                        Icon(MaterialSymbols.Outlined.Pause, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text(strings.pause)
                                    }
                                }
                                if (job.paused) {
                                    Text(strings.pausedChunkedNote,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(top = 8.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        if (totalFiles > 0) {
            // The summary bar is FIXED at the sheet's bottom (v0.12.4,
            // Ernest: it must not change size and must be visible without
            // scrolling to the end of the list). Same content as the old
            // last lazy item: label + chips + overall progress.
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
                            Text(strings.transfer,
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f),
                            )
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primary,
                            ) {
                                Text(
                                    strings.filesProgress.fill(doneFiles, totalFiles),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            if (rate > 1) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                ) {
                                    Text(
                                        "${formatSize(rate.toLong())}/s",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                            }
                            if (etaSeconds != null) {
                                Surface(
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.tertiaryContainer,
                                ) {
                                    Text(
                                        strings.etaLabel.fill(formatEta(etaSeconds)),
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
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
        color = MaterialTheme.colorScheme.primary,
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
        shape = RoundedCornerShape(LsexCornerSegment),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.size(36.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            fileTypeIcon(file.fileName),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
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
                        tint = MaterialTheme.colorScheme.primary,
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
        shape = CircleShape,
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        shadowElevation = 6.dp,
        modifier = modifier,
    ) {
        Row(
            Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                when {
                    sending && receiving -> MaterialSymbols.Outlined.Compare_arrows
                    receiving -> MaterialSymbols.Outlined.Download
                    else -> MaterialSymbols.Outlined.Send
                },
                contentDescription = null,
                modifier = Modifier.size(24.dp),
            )
            Column(
                Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    "$label · " + strings.filesProgress.fill(doneCount + activeReceiveCount + sendFiles.count { it.status == TransferStatus.ACTIVE }, activeSendCount + activeReceiveCount + doneCount),
                    style = MaterialTheme.typography.titleSmall,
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
 * A page of the ROOT navigation stack: it draws the app's shared header (so
 * its title band matches every other page) and lets the runtime animate it in
 * and out, instead of being a dialog with its own slide.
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
    Column(
        Modifier
            .fillMaxSize()
            .background(pageBackground()),
    ) {
        LsexPageHeader(
            scrolled = scrollState.value > 0,
            containerColor = pageBackground(),
            onBack = onBack,
        ) {
            LsexPageTitle(strings.linkSharing)
        }
        Column(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp),
        ) {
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
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerHighest
                            },
                            modifier = Modifier.size(52.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    avatarIcon(id) ?: MaterialSymbols.Outlined.Devices,
                                    contentDescription = label,
                                    tint = if (selected) {
                                        MaterialTheme.colorScheme.onPrimary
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
