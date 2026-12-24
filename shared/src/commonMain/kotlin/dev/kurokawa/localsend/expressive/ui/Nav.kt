package dev.kurokawa.localsend.expressive.ui

import kotlinx.serialization.Serializable
import top.yukonga.miuix.kmp.nav.core.NavKey

/**
 * The app's outer page stack: the tabbed root and every page that covers it.
 *
 * The full-screen subpages (the link-sharing page, the content picker) used to
 * be `Dialog`s — separate windows with a hand-written slide-in animation, so
 * their motion had nothing in common with the Settings stack's MiUIX
 * transition, and their back handling was whatever each dialog wired up.
 * They are routes here instead: one [top.yukonga.miuix.kmp.nav.core.NavDisplay]
 * drives every transition, and the system back button pops them (see
 * `platform/NavBack.kt` for the back-event source).
 *
 * `@Serializable` is a hard requirement of the runtime: the back stack is
 * persisted across configuration changes and process death.
 */
@Serializable
sealed interface AppRoute : NavKey {
    /** The three tabs in their pager, with the floating nav bar. */
    @Serializable
    data object Root : AppRoute

    /** Share / receive through the local web page (Home and Share both reach it). */
    @Serializable
    data object LinkShare : AppRoute

    /** The full-screen content picker behind "add files". */
    @Serializable
    data object Picker : AppRoute

    /**
     * Phone-only input page: text typed (or dictated) here is sent straight
     * to the PC's input-from-web server, which does the keystroke injection.
     */
    @Serializable
    data object Input : AppRoute
}

/**
 * The Settings pages as a MiUIX navigation stack.
 *
 * The Settings screen used to keep a `subpage` string and switch the
 * content of ONE LazyColumn with `if (subpage == …)` blocks. The pages
 * are routes now: MiUIX's navigation runtime owns the transition
 * between them and the edge-swipe back gesture, and every page scrolls
 * on its own.
 *
 * `@Serializable` is a hard requirement of the runtime — the back
 * stack is persisted across configuration changes and process death,
 * so the route hierarchy has to be encodable.
 */
@Serializable
sealed interface SettingsRoute : NavKey {
    /** The list of sections. */
    @Serializable
    data object Root : SettingsRoute

    @Serializable
    data object General : SettingsRoute

    @Serializable
    data object Receive : SettingsRoute

    @Serializable
    data object Sending : SettingsRoute

    @Serializable
    data object Connection : SettingsRoute

    @Serializable
    data object Network : SettingsRoute

    @Serializable
    data object Favorites : SettingsRoute

    @Serializable
    data object Desktop : SettingsRoute

    /** About → share the app. */
    @Serializable
    data object ShareApp : SettingsRoute
}
