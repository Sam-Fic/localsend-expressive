package dev.kurokawa.localsend.expressive.ui

import com.composables.icons.materialsymbols.MaterialSymbols
import com.composables.icons.materialsymbols.outlined.*
import com.composables.icons.materialsymbols.outlinedfilled.*

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.DropdownMenuGroup
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.DropdownMenuPopup
import androidx.compose.material3.DropdownMenuPopupPositionProvider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDropdownMenuItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import dev.kurokawa.localsend.expressive.theme.LsexCornerCard
import dev.kurokawa.localsend.expressive.theme.lsexInnerCorner

/**
 * The newest official MD3 Expressive components, isolated in one file:
 * if a future material3 bump renames an API, this is the only file that
 * changes. Ernest's rule: official components first, custom only where
 * Google ships nothing.
 *
 * (v0.8.0: the FAB connection fan that used to live here is gone —
 * Ernest ordered it removed: it duplicated the connection actions and
 * never collapsed. Connection setup lives on the Home page now.)
 *
 * ── The component layer ────────────────────────────────────────────
 *
 * Everything below the Quick Save group is the app's wrapper layer:
 * thin wrappers whose only job is to make the OFFICIAL component the
 * easy one to reach. Each one exists because the library's plain
 * overload is the wrong one:
 *
 *  1. Menus — `DropdownMenuPopup` + `DropdownMenuGroup`, so the
 *     container shape, the tonal/shadow elevation and the per-item
 *     corner geometry come from the library's tokens instead of
 *     hand-written `RoundedCornerShape` values.
 *  2. Press morph — the library's `shape: Shape` overloads are STATIC:
 *     they ripple, they do not morph. Only the `shapes: …Shapes`
 *     overloads interpolate the resting shape into the pressed one, so
 *     the button wrappers below pass the official shapes pairs.
 *  3. Expand / collapse — `AnimatedVisibility` driven by the app's
 *     bounce spec, so an accordion section actually animates.
 *
 * API surface is verified against the resolved Compose Multiplatform
 * `org.jetbrains.compose.material3:material3` version in
 * `gradle/libs.versions.toml` (currently `1.13.0-alpha02`). CMP and
 * androidx material3 can differ — re-check the sources jar after every
 * bump instead of assuming an androidx API detail:
 *
 *  - `DropdownMenuGroup` / `DropdownMenuPopup` / `DropdownMenuItem(shape = …)`
 *    are still `@ExperimentalMaterial3ExpressiveApi` here.
 *  - Selectable menu items use `SelectableDropdownMenuItem`; the
 *    selected container/content come from its defaults and the check
 *    glyph is rendered by the caller through the leading/trailing slots.
 *  - Menu popups in this layer anchor below the anchor box.
 */

/**
 * Quick Save as ONE connected button group (MD3 Expressive): a row of
 * ToggleButtons with connected shapes — the selected one is a full pill,
 * inner corners tighten, exactly per the button-group spec.
 *
 * No check icon inside the segments: with three options ("Off",
 * "Favorites", "Everyone") the icon + label overflowed the segment and
 * the label wrapped mid-word (Ernest's v0.6.0 screenshot). The filled
 * selected shape already communicates the choice.
 */
/**
 * Single-line label for segmented buttons: fits normally when there is
 * room, scrolls continuously on one line when the segment is too narrow.
 * `TextOverflow.Marquee` no longer exists in ui-text 1.13 — use
 * `Modifier.basicMarquee` instead, with Clip overflow and softWrap off.
 */
@Composable
fun LsexMarqueeText(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier.basicMarquee(iterations = Int.MAX_VALUE),
        maxLines = 1,
        softWrap = false,
        overflow = TextOverflow.Clip,
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun QuickSaveConnectedGroup(
    options: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier.fillMaxWidth()) {
        options.forEachIndexed { index, label ->
            val shapes = when {
                options.size == 1 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                index == 0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                index == options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
            }
            ToggleButton(
                checked = index == selectedIndex,
                onCheckedChange = { if (it) onSelect(index) },
                shapes = shapes,
                // Explicit colors: the tile behind this group is
                // surfaceContainer, so the unchecked segments take
                // surfaceContainerHighest — one step was not enough to
                // separate them from the tile (they read flat).
                colors = ToggleButtonDefaults.colors(
                    checkedContainerColor = MaterialTheme.colorScheme.tertiary,
                    checkedContentColor = MaterialTheme.colorScheme.onTertiary,
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                ),
                modifier = Modifier.weight(1f).padding(horizontal = 1.dp),
            ) {
                LsexMarqueeText(label)
            }
        }
    }
}

/**
 * The MD3 Expressive bounce: one spring voice for the places
 * where content pops in or resizes by hand. Stock components already
 * follow MotionScheme.expressive(); these specs cover tab switches,
 * the transfer pill, expanding sections and list placement — a
 * visible single overshoot, never silly.
 *
 * These constants ARE the official Material 3 Expressive spring tokens
 * (`ExpressiveMotionTokens.SpringFastSpatial*` = damping 0.6 / stiffness
 * 800): the scheme's fastest, bounciest spatial spring. Grounding the
 * house bounce on a real token (instead of hand-tuned 0.62/0.72 @ 400)
 * keeps it on the official motion scale — same discipline as the corner
 * tiers. These functions stay non-composable on purpose: call sites
 * include default params and `Modifier.animateContentSize` where
 * `MaterialTheme.motionScheme` isn't reachable, so the token values are
 * mirrored here rather than read off the scheme.
 */
fun bouncyFloatSpring(): SpringSpec<Float> =
    spring(dampingRatio = M3ESpringFastSpatialDamping, stiffness = M3ESpringFastSpatialStiffness)

fun bouncySizeSpring(): SpringSpec<IntSize> =
    spring(dampingRatio = M3ESpringFastSpatialDamping, stiffness = M3ESpringFastSpatialStiffness)

fun bouncyOffsetSpring(): SpringSpec<IntOffset> =
    spring(dampingRatio = M3ESpringFastSpatialDamping, stiffness = M3ESpringFastSpatialStiffness)

fun bouncyDpSpring(): SpringSpec<Dp> =
    spring(dampingRatio = M3ESpringFastSpatialDamping, stiffness = M3ESpringFastSpatialStiffness)

/** Official M3E `ExpressiveMotionTokens.SpringFastSpatialDamping` (0.6). */
private const val M3ESpringFastSpatialDamping = 0.6f

/** Official M3E `ExpressiveMotionTokens.SpringFastSpatialStiffness` (800). */
private const val M3ESpringFastSpatialStiffness = 800f

// ── Menus ───────────────────────────────────────────────────────────

/**
 * The menu bubble's corner radius.
 *
 * This app's surfaces are round, and they are all round by the SAME
 * amount: [LsexCornerCard] (36dp) — the one big corner the whole app
 * draws with (rows, groups, cards, and now the menu bubble). The
 * library's own menu bubble is 16dp
 * (`SegmentedMenuTokens.ContainerShape`), which reads as a small, tight
 * bubble next to a 36dp row. The bubble takes the app's large corner
 * instead, and every corner inside it is derived from this one number
 * (see [LsexMenuItemOuterCorner]).
 */
private val LsexMenuContainerCorner = LsexCornerCard

/**
 * The gap between the bubble and the item inside it.
 *
 * The library insets every menu item by 4dp HORIZONTALLY
 * (`DropdownMenuSelectableItemPadding`; the group's own padding is
 * `horizontal = 0.dp`), so an item's corner and the bubble's corner
 * share one centre when the item's radius is the bubble's radius minus
 * this inset. That is the concentric rule:
 * inner radius + gap = outer radius. 36dp − 4dp = 32dp.
 *
 * The library's vertical gap is 2dp (`DropdownMenuGroupVerticalPadding`),
 * which would need a 34dp item corner to be concentric vertically — a
 * different number than the horizontal one. A shape has ONE radius, so
 * the horizontal rule wins (32dp) and the group adds 2dp of vertical
 * compensation ([LsexMenuVerticalCompensation]) instead, landing the
 * vertical gap on 4dp so items are concentric on BOTH axes.
 */
private val LsexMenuItemInset = 4.dp

/**
 * The corner of an item that faces the bubble's edge.
 *
 * Concentric with the bubble (see [LsexMenuItemInset]).
 */
private val LsexMenuItemOuterCorner = lsexInnerCorner(LsexMenuContainerCorner, LsexMenuItemInset)

/**
 * The corner of an item that faces the NEXT item.
 *
 * The library uses 4dp here — the "square inside a round bubble" look
 * of M3 Expressive menus. This app rounds everything, so the break
 * between two items is 12dp (the library's CornerMedium) instead: a
 * soft notch rather than a hard one.
 */
private val LsexMenuItemInnerCorner = 12.dp

/**
 * Extra vertical breathing room on top of the group's official 2dp.
 *
 * The library's `DropdownMenuGroupVerticalPadding` is 2dp top and
 * bottom. With the bubble at 36dp and the item's outer corner at 32dp
 * (bubble minus [LsexMenuItemInset]), a 2dp gap leaves the two arcs 2dp
 * off-centre vertically: the pill hugs the bubble's top/bottom edge
 * while its sides sit 4dp in. Adding 2dp lands the vertical gap on 4dp,
 * matching the horizontal inset, so items are concentric with the
 * bubble on BOTH axes — for selectable menus too, not just action ones.
 */
private val LsexMenuVerticalCompensation = 2.dp

/** The group's content padding: official horizontally, +2dp vertically so the inset is 4dp on both axes. */
@Composable
private fun lsexMenuGroupPadding(): PaddingValues {
    val base = MenuDefaults.DropdownMenuGroupContentPadding
    return PaddingValues(
        start = base.calculateLeftPadding(androidx.compose.ui.platform.LocalLayoutDirection.current),
        top = base.calculateTopPadding() + LsexMenuVerticalCompensation,
        end = base.calculateRightPadding(androidx.compose.ui.platform.LocalLayoutDirection.current),
        bottom = base.calculateBottomPadding() + LsexMenuVerticalCompensation,
    )
}

/**
 * The menu group surface.
 *
 * Wraps the official `DropdownMenuGroup` so every menu in the app gets
 * the same container: the library's standalone-group shape, the
 * standard (non-vibrant) container colour and the library's own
 * elevations. The vibrant variant tints the whole group
 * `tertiaryContainer`, which is too loud for the dense menus in this
 * app.
 *
 * [scrollable] is for long menus (e.g. the language picker): the
 * official group's modifier sits on its outer Surface, so scrolling
 * there would scroll the rounded background too. The scrollable path
 * keeps the same Surface config outside and puts `verticalScroll` on
 * the inner Column, so the 36dp bubble stays intact while the items
 * scroll.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexMenuGroup(
    modifier: Modifier = Modifier,
    scrollable: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    if (!scrollable) {
        DropdownMenuGroup(
            shapes = MenuDefaults.groupShapes(
                shape = RoundedCornerShape(LsexMenuContainerCorner),
                // The library's inactive shape is 8dp smaller than the
                // active one (16dp -> 8dp); the same step, on the app's
                // scale. NOTE: this is a pressed/unpressed state delta, not
                // a nested inset, so lsexInnerCorner does not apply here.
                inactiveShape = RoundedCornerShape(LsexMenuContainerCorner - 8.dp),
            ),
            modifier = modifier,
            containerColor = MenuDefaults.groupStandardContainerColor,
            contentPadding = lsexMenuGroupPadding(),
            content = content,
        )
        return
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(LsexMenuContainerCorner),
        color = MenuDefaults.groupStandardContainerColor,
        // Official MenuDefaults.TonalElevation / ShadowElevation (0dp / 3dp).
        tonalElevation = 0.dp,
        shadowElevation = 3.dp,
    ) {
        Column(
            modifier = Modifier
                .padding(lsexMenuGroupPadding())
                .verticalScroll(rememberScrollState()),
            content = content,
        )
    }
}

/** A divider between menu sections, with the official menu padding. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexMenuDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier.padding(MenuDefaults.HorizontalDividerPadding),
    )
}

/**
 * The shape of the menu item at [index] out of [count].
 *
 * This is the shape the library draws the item with — and therefore
 * the shape the press highlight and the ripple are clipped to (the
 * item is a `Surface` inside `DropdownMenuItemContent`). So this is
 * where the app's "everything is round" look has to be enforced.
 *
 * The library's own geometry is the opposite: the bubble is 16dp and
 * the items inside it are 4dp squares ("round bubble, square
 * content"). Here the bubble is [LsexMenuContainerCorner] and the
 * item corners are concentric with it:
 *
 *  - the corner that faces the bubble's edge is
 *    [LsexMenuItemOuterCorner] (bubble minus the 4dp inset),
 *  - the corner that faces the next item is
 *    [LsexMenuItemInnerCorner],
 *  - a lone item is entirely concentric, all four corners.
 */
private fun lsexMenuItemShape(index: Int, count: Int): Shape = when {
    count <= 1 -> RoundedCornerShape(LsexMenuItemOuterCorner)
    index == 0 -> RoundedCornerShape(
        topStart = LsexMenuItemOuterCorner,
        topEnd = LsexMenuItemOuterCorner,
        bottomStart = LsexMenuItemInnerCorner,
        bottomEnd = LsexMenuItemInnerCorner,
    )
    index == count - 1 -> RoundedCornerShape(
        topStart = LsexMenuItemInnerCorner,
        topEnd = LsexMenuItemInnerCorner,
        bottomStart = LsexMenuItemOuterCorner,
        bottomEnd = LsexMenuItemOuterCorner,
    )
    else -> RoundedCornerShape(LsexMenuItemInnerCorner)
}

/**
 * Minimum width of a menu bubble: enough for a leading icon plus four
 * CJK glyphs. The official popup sizes itself to its content, so a
 * two-glyph menu would otherwise collapse into a slit.
 */
private val LsexMenuMinWidth: Dp = 140.dp

/** Maximum width of a menu bubble: a long label must not reach the screen edge. */
private val LsexMenuMaxWidth: Dp = 280.dp

/**
 * Air between the trigger's bottom edge and the bubble's top edge.
 *
 * Zero gap read as a glitch: the bubble's 36dp corner arc sat flush on the
 * button and the two surfaces merged into one shape.
 */
private val LsexMenuAnchorGap: Dp = 8.dp

/** Minimum distance kept between the bubble and the window edge. */
private val LsexMenuWindowMargin: Dp = 8.dp

/**
 * How far an open menu dims the page behind it.
 *
 * Deliberately the same as the platform dialog dim: Compose dialogs run on
 * `FloatingDialogWindowTheme`, which only flips `backgroundDimEnabled` on
 * and keeps the framework `backgroundDimAmount` of 0.6. A menu and an
 * AlertDialog must darken the page by the same amount, otherwise opening a
 * picker bubble reads as "the app forgot to block the content".
 */
private const val LsexMenuScrimDim = 0.6f

/**
 * Counts the menus that are currently open, so the app root can paint ONE
 * scrim for all of them.
 *
 * Why it lives at the root: a menu is a Popup **window**. It has no scrim
 * of its own, and a scrim drawn next to the bubble would be clipped to the
 * bubble's parent — every anchor here sits inside a list row or a top bar,
 * so that scrim would cover a 72dp row, not the screen. The only surface
 * that is guaranteed to cover the whole window and still sit BELOW the
 * popup window is the app root, hence [LsexMenuScrimLayer] + this counter.
 */
@Stable
class LsexMenuScrimState {
    private val openCount = mutableIntStateOf(0)

    /** True while at least one menu is open. */
    val active: Boolean get() = openCount.intValue > 0

    internal fun onMenuOpened() {
        openCount.intValue++
    }

    internal fun onMenuClosed() {
        openCount.intValue = (openCount.intValue - 1).coerceAtLeast(0)
    }
}

/**
 * The menu scrim controller, provided by the app root. `null` — the
 * default — means "this host paints no menu scrim": previews and isolated
 * hosts keep working, the menu just opens without a dim.
 */
val LocalLsexMenuScrim = staticCompositionLocalOf<LsexMenuScrimState?> { null }

/**
 * Places a menu bubble against its trigger BOX, not against the finger.
 *
 * Anchoring at the press point put the bubble's top-left corner inside the
 * button that opened it: the bubble's top edge landed 1px inside the
 * button's bottom edge (no air) and, because the bubble is wider than a
 * trailing chevron button, its right edge ran 11px past the button
 * (Ernest's Send-menu report). The library's default provider also
 * start-aligns the bubble to the anchor, which is wrong for any trigger
 * that sits on the screen's trailing edge.
 *
 * The rules here:
 *  - the bubble hangs [LsexMenuAnchorGap] below the trigger, flipping
 *    above it when it would not fit and the other side has room;
 *  - the bubble's END edge lines up with the trigger's END edge, so a
 *    trailing button's menu grows inward instead of off the screen;
 *  - everything stays [LsexMenuWindowMargin] clear of the window edges;
 *  - the scale-in origin points at the edge facing the trigger.
 *
 * The anchor is whatever box wraps the trigger — this popup must be the
 * trigger box's direct child for the anchor bounds to be the button's
 * bounds.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private class LsexMenuPositionProvider(
    private val density: Density,
) : DropdownMenuPopupPositionProvider {
    private var origin by mutableStateOf(TransformOrigin.Center)

    override val transformOrigin: TransformOrigin get() = origin

    override fun calculatePosition(
        anchorBounds: IntRect,
        windowSize: IntSize,
        layoutDirection: LayoutDirection,
        popupContentSize: IntSize,
    ): IntOffset {
        val gap = with(density) { LsexMenuAnchorGap.roundToPx() }
        val margin = with(density) { LsexMenuWindowMargin.roundToPx() }

        val endAligned =
            if (layoutDirection == LayoutDirection.Ltr) {
                anchorBounds.right - popupContentSize.width
            } else {
                anchorBounds.left
            }
        val x = endAligned.coerceIn(
            margin,
            (windowSize.width - margin - popupContentSize.width).coerceAtLeast(margin),
        )

        val below = anchorBounds.bottom + gap
        val above = anchorBounds.top - gap - popupContentSize.height
        val y = when {
            below + popupContentSize.height <= windowSize.height - margin -> below
            above >= margin -> above
            else -> below
        }.coerceIn(
            margin,
            (windowSize.height - margin - popupContentSize.height).coerceAtLeast(margin),
        )

        // Scale out of the corner that touches the trigger.
        val facingY = if (y >= anchorBounds.bottom) anchorBounds.bottom else anchorBounds.top
        val pivotX =
            if (popupContentSize.width > 0) {
                (anchorBounds.center.x - x).toFloat() / popupContentSize.width
            } else {
                0.5f
            }
        val pivotY =
            if (popupContentSize.height > 0) {
                (facingY - y).toFloat() / popupContentSize.height
            } else {
                0.5f
            }
        origin = TransformOrigin(pivotX.coerceIn(0f, 1f), pivotY.coerceIn(0f, 1f))

        return IntOffset(x, y)
    }
}

/**
 * The official MD3 Expressive menu popup.
 *
 * The library's `DropdownMenuPopup` has no platform-default width, so
 * the bubble is exactly as wide as its content. The min/max width
 * constraints below restore a sane bubble size.
 *
 * Compose it INSIDE the box that wraps the trigger: the popup anchors to
 * its parent's bounds, and [LsexMenuPositionProvider] hangs the bubble
 * under that box with a gap, end-aligned to it.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexMenuPopup(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    maxHeight: Dp? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    // The bubble is a window of its own; the dim behind it is painted by
    // the root ([LsexMenuScrimLayer]). Register on open, release on close
    // so the root never keeps a scrim after the menu is gone.
    val scrim = LocalLsexMenuScrim.current
    DisposableEffect(expanded) {
        if (expanded) scrim?.onMenuOpened()
        onDispose { if (expanded) scrim?.onMenuClosed() }
    }
    val density = LocalDensity.current
    val positionProvider = remember(density) { LsexMenuPositionProvider(density) }
    DropdownMenuPopup(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
        popupPositionProvider = positionProvider,
        modifier = modifier
            .widthIn(min = LsexMenuMinWidth, max = LsexMenuMaxWidth)
            .then(maxHeight?.let { height -> Modifier.heightIn(max = height) } ?: Modifier),
        content = content,
    )
}

/**
 * The full-screen scrim behind open menus.
 *
 * Compose this as the LAST child of the app root: that is what puts it
 * over every page, the bottom bar and the transfer pill, while the menu's
 * own popup window still draws on top of it. It never takes touches — the
 * menu popup is focusable, so outside taps arrive there as ACTION_OUTSIDE
 * and dismiss the menu; the scrim only has to darken.
 */
@Composable
fun LsexMenuScrimLayer(state: LsexMenuScrimState) {
    val active = state.active
    val progress by animateFloatAsState(
        targetValue = if (active) 1f else 0f,
        // Fast enough to be in place before the bubble finishes its scale,
        // slow enough that dismissing does not flash the page back.
        animationSpec = tween(durationMillis = if (active) 120 else 160),
        label = "lsexMenuScrim",
    )
    if (progress <= 0f) return
    Box(
        Modifier
            .fillMaxSize()
            .graphicsLayer { alpha = progress }
            .background(MaterialTheme.colorScheme.scrim.copy(alpha = LsexMenuScrimDim)),
    )
}

/**
 * A text menu item with the library's shape morph.
 *
 * `shape` must be a `RoundedCornerShape`: the library only animates
 * between corner radii when every shape in the set is one (see
 * `ListItemShapes.shapeForInteraction` in material3 1.11.0-alpha07).
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexMenuItem(
    text: String,
    onClick: () -> Unit,
    index: Int,
    count: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    /**
     * Non-null turns the row into a selectable menu item: the selected
     * row is painted with the library's `SelectableDropdownMenuItem`
     * defaults (tertiaryContainer container / onTertiaryContainer
     * content — the app's selected family), instead of a plain action
     * row that merely carries a check icon.
     */
    selected: Boolean? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,
) {
    val shape = lsexMenuItemShape(index = index, count = count)
    if (selected != null) {
        SelectableDropdownMenuItem(
            selected = selected,
            onClick = onClick,
            text = { Text(text) },
            // Same concentric geometry in both states: a selected row
            // must not switch to a different corner scale.
            shapes = MenuDefaults.itemShapes(shape = shape, selectedShape = shape),
            modifier = modifier,
            leadingIcon = leadingIcon,
            trailingContent = trailingIcon,
            enabled = enabled,
        )
    } else {
        DropdownMenuItem(
            onClick = onClick,
            text = { Text(text) },
            shape = shape,
            modifier = modifier,
            leadingIcon = leadingIcon,
            // 1.13 renamed the morph overload's trailing slot: the plain item
            // still calls it `trailingIcon`, the shaped one `trailingContent`.
            trailingContent = trailingIcon,
            enabled = enabled,
        )
    }
}

// ── Expand / collapse ───────────────────────────────────────────────

/**
 * The collapse / expand animation for an accordion section.
 *
 * The height runs on the app's own MD3E bounce spec (`bouncySizeSpring`
 * — the same voice as the `animateContentSize` calls elsewhere), because
 * a section that grows IS a size change and the stock components do not
 * cover that case. The alpha runs on the library's effects spec, which
 * is critically damped: a cross-fade should not overshoot.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexExpandableSection(
    expanded: Boolean,
    modifier: Modifier = Modifier,
    enterSpec: FiniteAnimationSpec<IntSize> = bouncySizeSpring(),
    exitSpec: FiniteAnimationSpec<IntSize> = bouncySizeSpring(),
    content: @Composable () -> Unit,
) {
    AnimatedVisibility(
        visible = expanded,
        modifier = modifier,
        enter = fadeIn(animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec()) +
            expandVertically(animationSpec = enterSpec),
        exit = fadeOut(animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec()) +
            shrinkVertically(animationSpec = exitSpec),
    ) {
        Column(Modifier.fillMaxWidth()) {
            content()
        }
    }
}

// ── Buttons ─────────────────────────────────────────────────────────

/**
 * The official MD3 Expressive filled button, with the press morph on.
 *
 * The library's plain `Button` has two overloads: the one that takes
 * a single `shape: Shape` and the one that takes a `shapes:
 * ButtonShapes` pair. Only the second one morphs — it interpolates the
 * resting shape into the pressed one on the effects motion token. The
 * one-`shape` overload is static: it only ripples.
 *
 * The resting shape is unchanged by the switch: both overloads read the
 * same token (`ButtonSmallTokens.ContainerShapeRound`), and this wrapper
 * pins `contentPadding` to the same value the static overload used, so
 * the label does not move. What changes is that pressing the button now
 * travels to the official pressed corner.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(),
    content: @Composable RowScope.() -> Unit,
) {
    Button(
        onClick = onClick,
        shapes = ButtonDefaults.shapes(),
        modifier = modifier,
        enabled = enabled,
        colors = colors,
        contentPadding = ButtonDefaults.ContentPadding,
        content = content,
    )
}

/**
 * The official MD3 Expressive outlined button, with the press morph
 * on. See [LsexButton] for why the `shapes` overload is the one that
 * counts.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexOutlinedButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    /** Default is the full-size button padding; compact header actions pass a smaller token. */
    contentPadding: PaddingValues = ButtonDefaults.ContentPadding,
    content: @Composable RowScope.() -> Unit,
) {
    OutlinedButton(
        onClick = onClick,
        shapes = ButtonDefaults.shapes(),
        modifier = modifier,
        enabled = enabled,
        contentPadding = contentPadding,
        content = content,
    )
}

/**
 * The official MD3 Expressive icon button, with the press morph on.
 *
 * `IconButtonDefaults.shapes()` resolves to the same resting shape the
 * static overload uses (`SmallIconButtonTokens.ContainerShapeRound`),
 * so the icon does not move — only the press now travels to the
 * official pressed corner.
 */
@Composable
fun LsexIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: IconButtonColors = IconButtonDefaults.iconButtonColors(),
    content: @Composable () -> Unit,
) {
    IconButton(
        onClick = onClick,
        shapes = IconButtonDefaults.shapes(),
        modifier = modifier,
        enabled = enabled,
        colors = colors,
        content = content,
    )
}

// ── Page chrome ─────────────────────────────────────────────────────

/**
 * A page title that stays at the top while the page scrolls under it.
 *
 * Every page used to put its heading in the FIRST list item, so the
 * title slid away with the content — on a long Settings page there was
 * no anchor left at all, and on a subpage the back arrow scrolled out of
 * reach. This is the pinned band instead: an opaque strip in the page's
 * own colour, the title row, and a hairline that fades in once content
 * has moved underneath (the MD3 "scrolled" state).
 *
 * [scrolled] is passed in — the caller reads it off its own
 * `LazyListState` — so this band stays stateless and the same component
 * serves the root pages (the main tabs and Settings root). Subpages use
 * [LsexSubPageScaffold]'s large collapsing bar instead.
 *
 * The band also OWNS the status bar strip. The app runs edge-to-edge, so
 * whatever sits above the title is painted by the page — and while the
 * page used to start below the inset, the strip above it kept the page
 * colour while the scrolled band turned `surfaceContainer`, leaving a
 * hard seam across the status bar. Painting the band from y = 0 puts the
 * clock on the band it belongs to. The inset is applied here and not by
 * the caller, and `windowInsetsPadding` consumes it, so a parent that
 * already made room (the wide layout's sheet) gets no double padding.
 */
@Composable
fun LsexPinnedTopBar(
    scrolled: Boolean,
    containerColor: Color,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    // The MD3 "scrolled" state, in this app's tokens: the band takes one
    // container step and grows a hairline, so the content that slides
    // under it is visibly cut off rather than just disappearing. Float
    // progress + lerp, not animateColorAsState — the Color converter behind
    // that API freezes at its first-composition value on
    // compose 1.13.0-alpha01 (DESIGN_SPEC §3.3).
    val bandProgress by animateFloatAsState(
        targetValue = if (scrolled) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "pinnedTopBarBand",
    )
    val bandColor = lerp(
        containerColor,
        MaterialTheme.colorScheme.surfaceContainer,
        bandProgress,
    )
    val dividerAlpha by animateFloatAsState(
        targetValue = if (scrolled) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "pinnedTopBarDivider",
    )
    Column(
        modifier
            .fillMaxWidth()
            .background(bandColor)
            // `safeDrawing`, not `statusBars`: a camera cutout can reach
            // below the status bar strip, and the band must clear both.
            .windowInsetsPadding(
                WindowInsets.safeDrawing.only(WindowInsetsSides.Top),
            ),
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
                .copy(alpha = dividerAlpha),
        )
    }
}

/**
 * The ROOT page header: a pinned band with the wordmark or the page title.
 *
 * Every page used to compose its own title row: Home and Share drew the
 * wordmark straight into [LsexPinnedTopBar], Settings drew a
 * `headlineMedium`, and each full-screen subpage hand-rolled a `Row` with a
 * back button, its own padding and its own `titleLarge`. Same job, four
 * different looks — and the hand-rolled ones did not reserve the status bar
 * the same way, so the title jumped a few pixels whenever a transition
 * landed.
 *
 * Root pages (Home, Send, Settings, Input) all use this single shape now:
 *
 *  - the title takes `weight(1f)`, so trailing [actions] sit at the end
 *    without any page computing its own spacer;
 *  - the band is [LsexPinnedTopBar], which owns the status bar strip, the
 *    scrolled tint and the hairline.
 *
 * Subpages with a back button use [LsexSubPageScaffold] instead: the same
 * large, collapsing MD3 top bar ETA's `EtaScaffoldPage` uses.
 *
 * [title] is a slot rather than a string because the two main pages show the
 * wordmark, not text; both are rendered at the same style by
 * [LsexPageTitle].
 */
@Composable
fun LsexPageHeader(
    scrolled: Boolean,
    containerColor: Color,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {},
    title: @Composable () -> Unit,
) {
    LsexPinnedTopBar(
        scrolled = scrolled,
        containerColor = containerColor,
        modifier = modifier,
    ) {
        // `heightIn(48.dp)` pins the band's height to the icon-button touch
        // target so every root page sits on a bar of exactly the same height.
        Box(
            Modifier.weight(1f).heightIn(min = 48.dp),
            contentAlignment = Alignment.CenterStart,
        ) {
            title()
        }
        actions()
    }
}

/**
 * The round back button for the subpage top bar.
 *
 * Ported from ETA's `EtaTopBarBackButton`: an [IconButton] whose container
 * is `surfaceContainerHighest` and whose glyph is `onSurfaceVariant`, so
 * the arrow sits on a circular plate instead of floating on the page.
 *
 * Geometry: [IconButton] draws a 40dp container inside its 48dp touch target
 * (4dp invisible on each side), and the M3 top-bar layout already pads the
 * navigation slot 4dp from the edge. The 8dp outer padding here puts the
 * visible circle's leading edge at 4 + 8 + 4 = 16dp — the same 16dp gutter
 * the expanded large title and every page row use.
 */
@Composable
fun LsexTopBarBackButton(
    onClick: () -> Unit,
    contentDescription: String?,
    modifier: Modifier = Modifier,
) {
    LsexIconButton(
        onClick = onClick,
        modifier = modifier.padding(horizontal = 8.dp),
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        ),
    ) {
        Icon(
            MaterialSymbols.Outlined.Arrow_back,
            contentDescription = contentDescription,
        )
    }
}

/**
 * The full-screen subpage skeleton: an official MD3 Expressive
 * [LargeFlexibleTopAppBar] — the same bar ETA's `EtaScaffoldPage` uses.
 *
 *  - The title starts in the library's expanded `displaySmall` (36sp) style
 *    and collapses into the small single-line bar as the page scrolls,
 *    driven by [TopAppBarDefaults.exitUntilCollapsedScrollBehavior].
 *  - The navigation slot is [LsexTopBarBackButton], a round-plate arrow
 *    placed on the row ABOVE the large title (expanded) and inline with it
 *    once collapsed.
 *  - Both container colours are the page's own [containerColor], mirroring
 *    ETA where page and bar share one surface. Keeping the two colours equal
 *    also keeps the bar off the `animateColorAsState` path that freezes on
 *    compose 1.13.0-alpha01 (DESIGN_SPEC §3.3).
 *  - `contentWindowInsets` is zero: the app bar owns the status bar / cutout
 *    inset itself, while the page keeps its own bottom clearance (floating
 *    nav bar / gesture bar), exactly as before.
 *
 * API verified against `org.jetbrains.compose.material3:material3:1.13.0-alpha02`
 * (desktop jar): `LargeFlexibleTopAppBar` uses
 * `AppBarLargeFlexibleTokens.TitleFont = DisplaySmall`, expanded height
 * `120.dp` without subtitle, and collapses to `64.dp`.
 *
 * [content] receives the scaffold's inner padding. Apply its top to the
 * scrollable content (a LazyColumn `contentPadding` top or a leading spacer)
 * so the content scrolls UNDER the bar and the bar collapses with it.
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LsexSubPageScaffold(
    title: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.background,
    actions: @Composable RowScope.() -> Unit = {},
    content: @Composable (PaddingValues) -> Unit,
) {
    val scrollBehavior =
        TopAppBarDefaults.exitUntilCollapsedScrollBehavior(rememberTopAppBarState())
    val strings = LocalStrings.current
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = containerColor,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            LargeFlexibleTopAppBar(
                title = {
                    Text(
                        text = title,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                navigationIcon = {
                    LsexTopBarBackButton(
                        onClick = onBack,
                        contentDescription = strings.back,
                    )
                },
                actions = actions,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = containerColor,
                    scrolledContainerColor = containerColor,
                ),
                scrollBehavior = scrollBehavior,
            )
        },
    ) { innerPadding ->
        content(innerPadding)
    }
}

/**
 * The text title inside [LsexPageHeader].
 *
 * Root pages share one style; subpages get the large collapsing title from
 * [LsexSubPageScaffold] instead. Pages that show the wordmark pass
 * [LsexWordmark] to the same slot instead.
 */
@Composable
fun LsexPageTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.headlineSmall,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier,
    )
}
