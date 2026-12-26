package dev.kurokawa.localsend.expressive.ui

import androidx.compose.runtime.staticCompositionLocalOf
import dev.kurokawa.localsend.expressive.platform.systemLanguageCode

/**
 * UI strings for the whole app (v0.12.4: every label, not just the
 * chrome).
 *
 * Covers EVERY language the official LocalSend app ships (verified
 * against localsend/localsend `app/assets/i18n`, 57 locale files).
 * English and Spanish carry full tables; the other locales translate
 * the chrome keys and fall back to English for the rest, the same way
 * upstream's partial locales behave.
 *
 * Implementation note: the table is a value MAP with one getter per
 * key, NOT a data class — at ~270 keys a data class's constructor /
 * copy() signature exceeds the JVM's 255-argument method limit and
 * the class fails to load (ClassFormatError). Do not convert back.
 */
internal class UiStrings(private val values: Map<String, String>) {
    private fun v(key: String, en: String): String = values[key] ?: en

    val send: String get() = v("send", "Send")
    val receive: String get() = v("receive", "Receive")
    val settings: String get() = v("settings", "Settings")
    val connect: String get() = v("connect", "Connect")
    val nearbyDevices: String get() = v("nearbyDevices", "Nearby devices")
    val selection: String get() = v("selection", "Selection")
    val readyToSend: String get() = v("readyToSend", "Ready to send")
    val history: String get() = v("history", "History")
    val searching: String get() = v("searching", "Searching for devices…")
    val troubleshoot: String get() = v("troubleshoot", "Troubleshoot")
    val accept: String get() = v("accept", "Accept")
    val add: String get() = v("add", "Add")
    val addIpAddress: String get() = v("addIpAddress", "Add IP address")
    val addDeviceByIp: String get() = v("addDeviceByIp", "Add device by IP")
    val addFiles: String get() = v("addFiles", "Add files")
    val addText: String get() = v("addText", "Add text")
    val advancedSettings: String get() = v("advancedSettings", "Advanced settings")
    val alwaysOnTop: String get() = v("alwaysOnTop", "Always on top")
    val animations: String get() = v("animations", "Animations")
    val appearance: String get() = v("appearance", "Appearance")
    val autoFinish: String get() = v("autoFinish", "Auto Finish")
    val autoAcceptWebUploads: String get() = v("autoAcceptWebUploads", "Auto-accept web uploads")
    val back: String get() = v("back", "Back")
    val band: String get() = v("band", "Band")
    val browseStorage: String get() = v("browseStorage", "Browse your storage")
    val browserDownloadRequest: String get() = v("browserDownloadRequest", "Browser download request")
    val browsersCanOpen: String get() = v("browsersCanOpen", "Browsers on your network can open:")
    val browseEllipsis: String get() = v("browseEllipsis", "Browse…")
    val cancel: String get() = v("cancel", "Cancel")
    val cancelSend: String get() = v("cancelSend", "Cancel send")
    val cancelThisSend: String get() = v("cancelThisSend", "Cancel this send")
    val cancelled: String get() = v("cancelled", "Cancelled")
    val changeAvatar: String get() = v("changeAvatar", "Change avatar")
    val chooseFiles: String get() = v("chooseFiles", "Choose files")
    val chooseFolder: String get() = v("chooseFolder", "Choose folder")
    val chooseYourAvatar: String get() = v("chooseYourAvatar", "Choose your avatar")
    val chunkedTransfers: String get() = v("chunkedTransfers", "Chunked transfers")
    val clear: String get() = v("clear", "Clear")
    val close: String get() = v("close", "Close")
    val colorScheme: String get() = v("colorScheme", "Color scheme")
    val completed: String get() = v("completed", "Completed")
    val connectLabel: String get() = v("connectLabel", "Connect")
    val connected: String get() = v("connected", "Connected")
    val connection: String get() = v("connection", "Connection")
    val copy: String get() = v("copy", "Copy")
    val copyDownloadLink: String get() = v("copyDownloadLink", "Copy download link")
    val copyText: String get() = v("copyText", "Copy text")
    val createChecksums: String get() = v("createChecksums", "Create checksums")
    val decline: String get() = v("decline", "Decline")
    val desktop: String get() = v("desktop", "Desktop")
    val destinationFolder: String get() = v("destinationFolder", "Destination folder")
    val destinationFolderPath: String get() = v("destinationFolderPath", "Destination folder path")
    val details: String get() = v("details", "Details")
    val deviceInfo: String get() = v("deviceInfo", "Device info")
    val deviceModel: String get() = v("deviceModel", "Device model")
    val deviceModelHint: String get() = v("deviceModelHint", "Device model (empty = automatic)")
    val deviceName: String get() = v("deviceName", "Device name")
    val deviceNameAlias: String get() = v("deviceNameAlias", "Device name (alias)")
    val deviceType: String get() = v("deviceType", "Device type")
    val discard: String get() = v("discard", "Discard")
    val discoveryTimeout: String get() = v("discoveryTimeout", "Discovery timeout (seconds)")
    val dismiss: String get() = v("dismiss", "Dismiss")
    val done: String get() = v("done", "Done")
    val downloadApi: String get() = v("downloadApi", "Download API")
    val editText: String get() = v("editText", "Edit text")
    val encryptionHttps: String get() = v("encryptionHttps", "Encryption (HTTPS)")
    val failed: String get() = v("failed", "Failed")
    val favorite: String get() = v("favorite", "Favorite")
    val favoriteDevices: String get() = v("favoriteDevices", "Favorite devices")
    val favorites: String get() = v("favorites", "Favorites")
    val filter: String get() = v("filter", "Filter")
    val fingerprint: String get() = v("fingerprint", "Fingerprint")
    val general: String get() = v("general", "General")
    val home: String get() = v("home", "Home")
    val grant: String get() = v("grant", "Grant")
    val groupNamePasswordBand: String get() = v("groupNamePasswordBand", "Group name, password and band")
    val hideSystem: String get() = v("hideSystem", "Hide system")
    val historyLabel: String get() = v("historyLabel", "History")
    val hotspot: String get() = v("hotspot", "Hotspot")
    val hotspotIsOn: String get() = v("hotspotIsOn", "Hotspot is on")
    val hotspotSettings: String get() = v("hotspotSettings", "Hotspot settings")
    val ipAddressHint: String get() = v("ipAddressHint", "IP address (optionally IP:port)")
    val installPackage: String get() = v("installPackage", "Install this package")
    val language: String get() = v("language", "Language")
    val linkSharing: String get() = v("linkSharing", "Link sharing")
    val shareAppSubtitle: String get() = v("shareAppSubtitle", "Link, Bluetooth or the releases page")
    val loading: String get() = v("loading", "Loading…")
    val materialYou: String get() = v("materialYou", "Material You")
    val mediaAccessNeeded: String get() = v("mediaAccessNeeded", "Media access needed")
    val message: String get() = v("message", "Message")
    val minimizeToTray: String get() = v("minimizeToTray", "Minimize to tray")
    val moreSendOptions: String get() = v("moreSendOptions", "More send options")
    val nearbyNetworks: String get() = v("nearbyNetworks", "Nearby networks")
    val network: String get() = v("network", "Network")
    val noFilesSharedYet: String get() = v("noFilesSharedYet", "No files are being shared yet.")
    val nothingHereYet: String get() = v("nothingHereYet", "Nothing here yet.")
    val nothingTransferring: String get() = v("nothingTransferring", "Nothing is transferring right now.")
    val nothingYetFinished: String get() = v("nothingYetFinished", "Nothing yet — finished transfers land here.")
    val ok: String get() = v("ok", "OK")
    val on: String get() = v("on", "On")
    val onlyForThisFolder: String get() = v("onlyForThisFolder", "Only for this folder")
    val open: String get() = v("open", "Open")
    val openFile: String get() = v("openFile", "Open file")
    val openReleasesPage: String get() = v("openReleasesPage", "Open the releases page")
    val otherDevicesCanFind: String get() = v("otherDevicesCanFind", "Other devices can find and send to you")
    val pin: String get() = v("pin", "PIN")
    val pinHint: String get() = v("pinHint", "PIN (empty = no PIN)")
    val password: String get() = v("password", "Password")
    val passwordHint: String get() = v("passwordHint", "Password (empty = none / system)")
    val paste: String get() = v("paste", "Paste")
    val pasteFromClipboard: String get() = v("pasteFromClipboard", "Paste from clipboard")
    val pause: String get() = v("pause", "Pause")
    val pausedChunkedNote: String get() = v("pausedChunkedNote", "Paused — chunked files continue where they stopped.")
    val photosVideosGalleryNote: String get() = v("photosVideosGalleryNote", "Photos and videos go to Pictures / Movies")
    val pickDeviceFirst: String get() = v("pickDeviceFirst", "Pick a device first.")
    val pickFilesToSend: String get() = v("pickFilesToSend", "Pick files to send")
    val pickFilesSystemPicker: String get() = v("pickFilesSystemPicker", "Pick files with the system picker")
    val playInSystemPlayer: String get() = v("playInSystemPlayer", "Play in the system player")
    val port: String get() = v("port", "Port")
    val preview: String get() = v("preview", "Preview")
    val quickSave: String get() = v("quickSave", "Quick Save")
    val quickShareTile: String get() = v("quickShareTile", "Quick share tile")
    val receiveQueueOrder: String get() = v("receiveQueueOrder", "Receive queue order")
    val receiveViaLink: String get() = v("receiveViaLink", "Receive via link")
    val recheck: String get() = v("recheck", "Recheck")
    val remove: String get() = v("remove", "Remove")
    val removeFavorite: String get() = v("removeFavorite", "Remove favorite")
    val removeFromHistory: String get() = v("removeFromHistory", "Remove from history")
    val rename: String get() = v("rename", "Rename")
    val renameEdit: String get() = v("renameEdit", "Rename / edit")
    val renameFile: String get() = v("renameFile", "Rename file")
    val reorder: String get() = v("reorder", "Reorder")
    val requirePin: String get() = v("requirePin", "Require PIN")
    val restart: String get() = v("restart", "Restart")
    val restartServerToApply: String get() = v("restartServerToApply", "Restart the server to apply")
    val resumable: String get() = v("resumable", "Resumable")
    val resume: String get() = v("resume", "Resume")
    val retry: String get() = v("retry", "Retry")
    val retryAutomatically: String get() = v("retryAutomatically", "Retry automatically")
    val retryThisFile: String get() = v("retryThisFile", "Retry this file")
    val retryWithPin: String get() = v("retryWithPin", "Retry with PIN")
    val reverseOrder: String get() = v("reverseOrder", "Reverse order")
    val save: String get() = v("save", "Save")
    val saveAdvancedNetwork: String get() = v("saveAdvancedNetwork", "Save advanced network settings")
    val saveDestination: String get() = v("saveDestination", "Save destination")
    val saveModel: String get() = v("saveModel", "Save model")
    val saveName: String get() = v("saveName", "Save name")
    val savePortAndPin: String get() = v("savePortAndPin", "Save port and PIN")
    val saveToGallery: String get() = v("saveToGallery", "Save to Gallery")
    val saveToHistory: String get() = v("saveToHistory", "Save to History")
    val saveWindowPlacement: String get() = v("saveWindowPlacement", "Save window placement")
    val scanCode: String get() = v("scanCode", "Scan a code")
    val scanCodeToJoin: String get() = v("scanCodeToJoin", "Scan a code to join a network")
    val scanAgain: String get() = v("scanAgain", "Scan again")
    val scanForNetworks: String get() = v("scanForNetworks", "Scan for networks")
    val searchAgain: String get() = v("searchAgain", "Search again")
    val searchApps: String get() = v("searchApps", "Search apps")
    val searchMusic: String get() = v("searchMusic", "Search music")
    val searchThisFolder: String get() = v("searchThisFolder", "Search this folder")
    val secured: String get() = v("secured", "Secured")
    val selected: String get() = v("selected", "Selected")
    val sendLabel: String get() = v("sendLabel", "Send")
    val sendText: String get() = v("sendText", "Send a text")
    val sendToMultiple: String get() = v("sendToMultiple", "Send to multiple devices")
    val sendViaLink: String get() = v("sendViaLink", "Send via link")
    val sending: String get() = v("sending", "Sending")
    val sentFilesSummary: String get() = v("sentFilesSummary", "Sent · %s files · %s")
    val sentProgress: String get() = v("sentProgress", "%s of %s sent")
    val sentProgressFailed: String get() = v("sentProgressFailed", "%s of %s sent · %s failed")
    val server: String get() = v("server", "Server")
    val setupConnection: String get() = v("setupConnection", "Setup your connection")
    val share: String get() = v("share", "Share")
    val shareLsex: String get() = v("shareLsex", "Share LSEx")
    val shareViaBluetooth: String get() = v("shareViaBluetooth", "Share via Bluetooth")
    val shareViaLink: String get() = v("shareViaLink", "Share via link")
    val shareViaLinkWebNote: String get() = v("shareViaLinkWebNote", "Share-via-link web page and uploads")
    val showHiddenFilesLabel: String get() = v("showHiddenFilesLabel", "Show hidden files")
    val skipPromptWebUploads: String get() = v("skipPromptWebUploads", "Skip the prompt for files uploaded from the web page")
    val someFilesNeedAttention: String get() = v("someFilesNeedAttention", "Some files need attention — tap to review")
    val sort: String get() = v("sort", "Sort")
    val stageForResending: String get() = v("stageForResending", "Stage for resending")
    val startWifiDirect: String get() = v("startWifiDirect", "Start Wi-Fi Direct")
    val startHotspot: String get() = v("startHotspot", "Start hotspot")
    val startupPage: String get() = v("startupPage", "Startup page")
    val startupPageNote: String get() = v("startupPageNote", "Which tab opens when the app starts")
    val stopWifiDirect: String get() = v("stopWifiDirect", "Stop Wi-Fi Direct")
    val stopHotspot: String get() = v("stopHotspot", "Stop hotspot")
    val storage: String get() = v("storage", "Storage")
    val deviceAppearsNote: String get() = v("deviceAppearsNote", "The device appears in the list once it answers.")
    val folderNoFiles: String get() = v("folderNoFiles", "This folder has no files to send.")
    val folderEmpty: String get() = v("folderEmpty", "This folder is empty.")
    val transfer: String get() = v("transfer", "Transfer")
    val transferComplete: String get() = v("transferComplete", "Transfer complete")
    val transfers: String get() = v("transfers", "Transfers")
    val troubleshootDiscovery: String get() = v("troubleshootDiscovery", "Troubleshoot discovery")
    val turnOn: String get() = v("turnOn", "Turn on")
    val turnOnWebSharing: String get() = v("turnOnWebSharing", "Turn on web sharing")
    val turnWebSharingOff: String get() = v("turnWebSharingOff", "Turn web sharing off")
    val unfavorite: String get() = v("unfavorite", "Unfavorite")
    val unknownDevice: String get() = v("unknownDevice", "Unknown device")
    val useDownloads: String get() = v("useDownloads", "Use Downloads")
    val verifyChecksums: String get() = v("verifyChecksums", "Verify checksums")
    val waiting: String get() = v("waiting", "Waiting")
    val wallpaperColorsNote: String get() = v("wallpaperColorsNote", "Wallpaper colors for the brand theme")
    val wifiDirect: String get() = v("wifiDirect", "Wi-Fi Direct")
    val wifiDirectGroupOn: String get() = v("wifiDirectGroupOn", "Wi-Fi Direct group is on")
    val wifiDirectSettings: String get() = v("wifiDirectSettings", "Wi-Fi Direct settings")
    val writeMessage: String get() = v("writeMessage", "Write a message")
    val yourDevice: String get() = v("yourDevice", "Your device")
    val model: String get() = v("model", "Model")
    val type: String get() = v("type", "Type")
    val lastSeen: String get() = v("lastSeen", "Last seen")
    val address: String get() = v("address", "Address")
    val copied: String get() = v("copied", "Copied")
    val active: String get() = v("active", "Active")
    val queued: String get() = v("queued", "Queued")
    val filesProgress: String get() = v("filesProgress", "%s/%s files")
    val filesSummary: String get() = v("filesSummary", "%s files · %s")
    val savedCount: String get() = v("savedCount", "%s saved")
    val itemsCount: String get() = v("itemsCount", "%s items")
    val wantsToSend: String get() = v("wantsToSend", "%s wants to send")
    val waitingToSend: String get() = v("waitingToSend", "%s waiting to send")
    val etaLabel: String get() = v("etaLabel", "ETA %s")
    val joinNetwork: String get() = v("joinNetwork", "Join “%s”")
    val messageFrom: String get() = v("messageFrom", "Message from %s")
    val musicCount: String get() = v("musicCount", "Music (%s)")
    val myAppsCount: String get() = v("myAppsCount", "My apps (%s)")
    val networkName: String get() = v("networkName", "Network: %s")
    val passwordValue: String get() = v("passwordValue", "Password: %s")
    val resumeTo: String get() = v("resumeTo", "Resume · %s to %s")
    val textTo: String get() = v("textTo", "Text to %s")
    val toDevice: String get() = v("toDevice", "To %s")
    val totalFrom: String get() = v("totalFrom", "Total %s · from %s")
    val doneCount: String get() = v("doneCount", "Done · %s")
    val networks: String get() = v("networks", "Networks")
    val hotspotGroupSubtitle: String get() = v("hotspotGroupSubtitle", "Name, password and band for your hotspot")
    val anyoneCanOffer: String get() = v("anyoneCanOffer", "Anyone on the network can offer files")
    val folderItems: String get() = v("folderItems", "Folder · %s items")
    val locationOffNote: String get() = v("locationOffNote", "Location is off — Android hides nearby networks and may block Wi-Fi Direct.")
    val hotspotAssignedNote: String get() = v("hotspotAssignedNote", "Android assigns the hotspot name and password itself — the connection card shows the ones that took effect.")
    val serveFilesNote: String get() = v("serveFilesNote", "Serve files to any browser on this network — no app needed on the other side.")
    val identityAnnouncedNote: String get() = v("identityAnnouncedNote", "Name, model and type are announced when the server starts")
    val quickTileNote: String get() = v("quickTileNote", "Add the LSEx tile from your Quick Settings panel editor to start a share in one tap.")
    val quickSaveNote: String get() = v("quickSaveNote", "Skip the accept prompt — for everyone, or only for favorites.")
    val autoFinishNote: String get() = v("autoFinishNote", "Close the receive progress when a transfer ends")
    val verifyChecksumsNote: String get() = v("verifyChecksumsNote", "Reject files whose SHA-256 doesn't match")
    val shareViaLinkAutoAcceptNote: String get() = v("shareViaLinkAutoAcceptNote", "Receive-via-link uploads skip the prompt")
    val createChecksumsNote: String get() = v("createChecksumsNote", "SHA-256 for every file sent (slower on huge files)")
    val autoRetryNote: String get() = v("autoRetryNote", "Failed sends back off and retry on their own")
    val chunkedNote: String get() = v("chunkedNote", "Resumable 1 MiB chunks between LSEx devices")
    val httpsNote: String get() = v("httpsNote", "Self-signed certificate, fingerprint-verified")
    val multicastGroupLabel: String get() = v("multicastGroupLabel", "Multicast group (empty = 224.0.0.167)")
    val wantsToDownloadFiles: String get() = v("wantsToDownloadFiles", "%s · %s wants to download the files you are sharing via link.")
    val bulletSameWifi: String get() = v("bulletSameWifi", "• Both devices must be on the same Wi-Fi / LAN (not a guest network).")
    val bulletVpn: String get() = v("bulletVpn", "• Turn off VPNs and \"AP isolation\" on the router — they block local discovery.")
    val bulletKeepAwake: String get() = v("bulletKeepAwake", "• Keep the other device awake with LocalSend open, then hit the refresh button.")
    val tourHint: String get() = v("tourHint", "Swipe to reveal actions · double-tap to dismiss")
    val clearHistoryTitle: String get() = v("clearHistoryTitle", "Clear history?")
    val clearHistoryText: String get() = v("clearHistoryText", "Every entry in the history will be removed. The files themselves stay where they are.")
    val clearSelectionTitle: String get() = v("clearSelectionTitle", "Clear the selection?")
    val clearSelectionText: String get() = v("clearSelectionText", "All staged files and text will be removed from the selection.")
    val clearWebShareTitle: String get() = v("clearWebShareTitle", "Stop sharing these files?")
    val clearWebShareText: String get() = v("clearWebShareText", "The web page will have no files to offer until you pick new ones.")
    val sendingTo: String get() = v("sendingTo", "Sending to %s")
    val transferring: String get() = v("transferring", "Transferring")
    val serviceRunning: String get() = v("serviceRunning", "LSEx is running")
    val serviceReady: String get() = v("serviceReady", "Ready to send and receive files on this network")
    val stop: String get() = v("stop", "Stop")
    val thisDevice: String get() = v("thisDevice", "This device")
    val receivingLabel: String get() = v("receivingLabel", "Receiving")

    // ── Input from web: phone text → the PC's input-from-web (direct HTTP) ──
    val inputTab: String get() = v("inputTab", "Type")
    val inputFromWeb: String get() = v("inputFromWeb", "Type to computer")
    val inputPlaceholder: String get() = v("inputPlaceholder", "Type or dictate here…")
    val inputSend: String get() = v("inputSend", "Type it")
    val inputSending: String get() = v("inputSending", "Sending…")
    val inputFailed: String get() = v("inputFailed", "Could not type into the computer")
    val inputClear: String get() = v("inputClear", "Clear text")
    val inputPrev: String get() = v("inputPrev", "Previous entry")
    val inputNext: String get() = v("inputNext", "Next entry")
    val inputCharCount: String get() = v("inputCharCount", "%s chars")
    val inputProbing: String get() = v("inputProbing", "Connecting…")
    val inputServer: String get() = v("inputServer", "input-from-web server")
    val inputServerNone: String get() = v("inputServerNone", "Not set up")
    val inputServerAddress: String get() = v("inputServerAddress", "Server address")
    val inputServerAddressHint: String get() = v(
        "inputServerAddressHint",
        "http://192.168.1.5:5123 — or paste the link it printed",
    )
    val inputServerToken: String get() = v("inputServerToken", "Security token")
    val inputServerTokenHint: String get() = v(
        "inputServerTokenHint",
        "Optional; taken from a pasted link",
    )
    val inputServerPasteNote: String get() = v(
        "inputServerPasteNote",
        "Pasting the full link from input-from-web fills both the address and the token.",
    )
    val inputServerSave: String get() = v("inputServerSave", "Save & connect")
    val inputServerSetupTitle: String get() = v("inputServerSetupTitle", "Connect to input-from-web")
    val inputServerSetupNote: String get() = v(
        "inputServerSetupNote",
        "1. Run input-from-web on the computer.\n" +
            "2. Scan the QR code in its terminal, or enter the link it prints.\n" +
            "3. Both devices on the same Wi-Fi.",
    )
    val inputScanQr: String get() = v("inputScanQr", "Scan the computer's QR code")
    val inputScanInvalid: String get() = v(
        "inputScanInvalid",
        "That QR code isn't an input-from-web address",
    )
    val inputServerConnect: String get() = v("inputServerConnect", "Set up server")
    val inputServerEdit: String get() = v("inputServerEdit", "Address & token")
    val inputServerUnreachable: String get() = v(
        "inputServerUnreachable",
        "Can't reach input-from-web — is it running on the computer, on the same network?",
    )
    val inputServerTokenRejected: String get() = v(
        "inputServerTokenRejected",
        "input-from-web rejected the token — check the address and token",
    )
    val inputSettings: String get() = v("inputSettings", "Input settings")
    val inputSettingsFailed: String get() = v(
        "inputSettingsFailed",
        "Couldn't read input-from-web's settings",
    )
    val inputMethod: String get() = v("inputMethod", "Input method")
    val inputMethodType: String get() = v("inputMethodType", "Type")
    val inputMethodClipboard: String get() = v("inputMethodClipboard", "Clipboard")
    val inputAutoPaste: String get() = v("inputAutoPaste", "Paste automatically")
    val inputPasteKey: String get() = v("inputPasteKey", "Paste shortcut")
    val inputAutoEnter: String get() = v("inputAutoEnter", "Press Enter after")
    val inputVoiceSend: String get() = v("inputVoiceSend", "Send when I say \"send\"")
    val inputSettingsRemoteNote: String get() = v(
        "inputSettingsRemoteNote",
        "These settings live on the computer; the web page and this screen share them.",
    )
    val scannerInvalidCode: String get() = v(
        "scannerInvalidCode",
        "That code isn't a Wi-Fi or link code",
    )
    val noIp: String get() = v("noIp", "No IP")
    val portChip: String get() = v("portChip", "Port %s")
    val protocolChip: String get() = v("protocolChip", "Protocol %s")
    val deviceFallback: String get() = v("deviceFallback", "Device")
    val themeSystem: String get() = v("themeSystem", "System")
    val themeLight: String get() = v("themeLight", "Light")
    val themeDark: String get() = v("themeDark", "Dark")
    val languageSystem: String get() = v("languageSystem", "System")
    val deviceTypeAuto: String get() = v("deviceTypeAuto", "Automatic")
    val deviceTypeMobile: String get() = v("deviceTypeMobile", "Mobile")
    val deviceTypeWeb: String get() = v("deviceTypeWeb", "Web")
    val deviceTypeHeadless: String get() = v("deviceTypeHeadless", "Headless")
    val orderSmallest: String get() = v("orderSmallest", "Smallest files first")
    val orderArrival: String get() = v("orderArrival", "Arrival order")
    val orderLargest: String get() = v("orderLargest", "Largest files first")
    val orderName: String get() = v("orderName", "By name")
}

internal val EnStrings = UiStrings(emptyMap())

internal val EsStrings = UiStrings(mapOf(
    "send" to "Enviar",
    "receive" to "Recibir",
    "settings" to "Ajustes",
    "connect" to "Conectar",
    "nearbyDevices" to "Dispositivos cercanos",
    "selection" to "Selección",
    "readyToSend" to "Listo para enviar",
    "history" to "Historial",
    "searching" to "Buscando dispositivos…",
    "troubleshoot" to "Solución de problemas",
    "accept" to "Aceptar",
    "add" to "Añadir",
    "addIpAddress" to "Añadir dirección IP",
    "addDeviceByIp" to "Añadir dispositivo por IP",
    "addFiles" to "Añadir archivos",
    "addText" to "Añadir texto",
    "advancedSettings" to "Ajustes avanzados",
    "alwaysOnTop" to "Siempre visible",
    "animations" to "Animaciones",
    "appearance" to "Apariencia",
    "autoFinish" to "Finalización automática",
    "autoAcceptWebUploads" to "Aceptar subidas web automáticamente",
    "back" to "Atrás",
    "band" to "Banda",
    "browseStorage" to "Explorar tu almacenamiento",
    "browserDownloadRequest" to "Solicitud de descarga del navegador",
    "browsersCanOpen" to "Los navegadores de tu red pueden abrir:",
    "browseEllipsis" to "Explorar…",
    "cancel" to "Cancelar",
    "cancelSend" to "Cancelar envío",
    "cancelThisSend" to "Cancelar este envío",
    "changeAvatar" to "Cambiar avatar",
    "chooseFiles" to "Elegir archivos",
    "chooseFolder" to "Elegir carpeta",
    "chooseYourAvatar" to "Elige tu avatar",
    "chunkedTransfers" to "Transferencias por partes",
    "clear" to "Borrar",
    "close" to "Cerrar",
    "colorScheme" to "Esquema de color",

    "connectLabel" to "Conectar",
    "connected" to "Conectado",
    "connection" to "Conexión",
    "copy" to "Copiar",
    "copyDownloadLink" to "Copiar enlace de descarga",
    "copyText" to "Copiar texto",
    "createChecksums" to "Crear sumas de verificación",
    "decline" to "Rechazar",
    "desktop" to "Escritorio",
    "destinationFolder" to "Carpeta de destino",
    "destinationFolderPath" to "Ruta de la carpeta de destino",
    "details" to "Detalles",
    "deviceInfo" to "Información del dispositivo",
    "deviceModel" to "Modelo del dispositivo",
    "deviceModelHint" to "Modelo del dispositivo (vacío = automático)",
    "deviceName" to "Nombre del dispositivo",
    "deviceNameAlias" to "Nombre del dispositivo (alias)",
    "deviceType" to "Tipo de dispositivo",

    "discard" to "Descartar",
    "discoveryTimeout" to "Tiempo de descubrimiento (segundos)",
    "dismiss" to "Descartar",
    "done" to "Listo",
    "downloadApi" to "API de descarga",
    "editText" to "Editar texto",
    "encryptionHttps" to "Cifrado (HTTPS)",

    "failed" to "Falló",
    "favorite" to "Favorito",
    "favoriteDevices" to "Dispositivos favoritos",
    "favorites" to "Favoritos",
    "filter" to "Filtrar",
    "fingerprint" to "Huella digital",
    "general" to "General",
    "home" to "Inicio",
    "grant" to "Conceder",
    "groupNamePasswordBand" to "Nombre del grupo, contraseña y banda",
    "hideSystem" to "Ocultar del sistema",
    "historyLabel" to "Historial",
    "hotspot" to "Punto de acceso",
    "hotspotIsOn" to "El punto de acceso está activo",
    "hotspotSettings" to "Ajustes del punto de acceso",
    "ipAddressHint" to "Dirección IP (opcionalmente IP:puerto)",

    "installPackage" to "Instalar este paquete",
    "language" to "Idioma",
    "linkSharing" to "Compartir por enlace",
    "shareAppSubtitle" to "Enlace, Bluetooth o la página de versiones",
    "loading" to "Cargando…",
    "materialYou" to "Material You",
    "mediaAccessNeeded" to "Se necesita acceso a los medios",
    "message" to "Mensaje",
    "minimizeToTray" to "Minimizar a la bandeja",
    "moreSendOptions" to "Más opciones de envío",
    "nearbyNetworks" to "Redes cercanas",
    "network" to "Red",
    "noFilesSharedYet" to "Aún no se comparte ningún archivo.",
    "nothingHereYet" to "Nada por aquí todavía.",
    "nothingTransferring" to "No se está transfiriendo nada ahora.",
    "nothingYetFinished" to "Nada todavía — las transferencias terminadas aparecen aquí.",
    "ok" to "Aceptar",
    "on" to "Activado",
    "onlyForThisFolder" to "Solo para esta carpeta",
    "open" to "Abrir",
    "openFile" to "Abrir archivo",
    "openReleasesPage" to "Abrir la página de versiones",

    "otherDevicesCanFind" to "Otros dispositivos pueden encontrarte y enviarte archivos",
    "pin" to "PIN",
    "pinHint" to "PIN (vacío = sin PIN)",
    "password" to "Contraseña",
    "passwordHint" to "Contraseña (vacío = ninguna / del sistema)",
    "paste" to "Pegar",
    "pasteFromClipboard" to "Pegar del portapapeles",
    "pause" to "Pausar",
    "pausedChunkedNote" to "En pausa — los archivos por partes continúan donde se detuvieron.",
    "photosVideosGalleryNote" to "Las fotos y videos van a Pictures / Movies",
    "pickDeviceFirst" to "Elige primero un dispositivo.",
    "pickFilesToSend" to "Elige archivos para enviar",
    "pickFilesSystemPicker" to "Elige archivos con el selector del sistema",
    "playInSystemPlayer" to "Reproducir en el reproductor del sistema",
    "port" to "Puerto",
    "preview" to "Vista previa",
    "quickSave" to "Guardado rápido",

    "quickShareTile" to "Mosaico de Quick Share",
    "receiveQueueOrder" to "Orden de la cola de recepción",
    "receiveViaLink" to "Recibir por enlace",
    "recheck" to "Volver a comprobar",
    "removeFavorite" to "Quitar de favoritos",
    "removeFromHistory" to "Quitar del historial",
    "rename" to "Renombrar",
    "renameEdit" to "Renombrar / editar",
    "renameFile" to "Renombrar archivo",
    "reorder" to "Reordenar",
    "requirePin" to "Requerir PIN",
    "restart" to "Reiniciar",
    "restartServerToApply" to "Reinicia el servidor para aplicar",
    "resume" to "Reanudar",
    "retry" to "Reintentar",
    "retryAutomatically" to "Reintentar automáticamente",
    "retryThisFile" to "Reintentar este archivo",
    "retryWithPin" to "Reintentar con PIN",
    "reverseOrder" to "Invertir orden",
    "save" to "Guardar",
    "saveAdvancedNetwork" to "Guardar ajustes avanzados de red",
    "saveDestination" to "Guardar destino",
    "saveModel" to "Guardar modelo",
    "saveName" to "Guardar nombre",
    "savePortAndPin" to "Guardar puerto y PIN",
    "saveToGallery" to "Guardar en la galería",
    "saveToHistory" to "Guardar en el historial",
    "saveWindowPlacement" to "Guardar la posición de la ventana",
    "scanCode" to "Escanear un código",
    "scanCodeToJoin" to "Escanea un código para unirte a una red",
    "scanAgain" to "Escanear de nuevo",
    "scanForNetworks" to "Buscar redes",
    "searchAgain" to "Buscar de nuevo",
    "searchApps" to "Buscar aplicaciones",
    "searchMusic" to "Buscar música",
    "searchThisFolder" to "Buscar en esta carpeta",
    "secured" to "Segura",
    "selected" to "Seleccionado",
    "sendLabel" to "Enviar",
    "sendText" to "Enviar un texto",
    "sendToMultiple" to "Enviar a varios dispositivos",
    "sendViaLink" to "Enviar por enlace",
    "sending" to "Enviando",
    "server" to "Servidor",
    "setupConnection" to "Configura tu conexión",
    "share" to "Compartir",
    "shareLsex" to "Compartir LSEx",
    "shareViaBluetooth" to "Compartir por Bluetooth",
    "shareViaLink" to "Compartir por enlace",
    "shareViaLinkWebNote" to "Página web y subidas por enlace",
    "showHiddenFilesLabel" to "Mostrar archivos ocultos",

    "skipPromptWebUploads" to "Saltar la confirmación para archivos subidos desde la web",
    "someFilesNeedAttention" to "Algunos archivos necesitan atención — toca para revisar",
    "sort" to "Ordenar",

    "stageForResending" to "Preparar para reenviar",
    "startWifiDirect" to "Iniciar Wi-Fi Direct",
    "startHotspot" to "Iniciar punto de acceso",
    "startupPage" to "Página de inicio",
    "startupPageNote" to "Qué pestaña se abre al iniciar la app",
    "stopWifiDirect" to "Detener Wi-Fi Direct",
    "stopHotspot" to "Detener punto de acceso",
    "storage" to "Almacenamiento",

    "deviceAppearsNote" to "El dispositivo aparece en la lista cuando responde.",
    "folderNoFiles" to "Esta carpeta no tiene archivos para enviar.",
    "folderEmpty" to "Esta carpeta está vacía.",
    "transfer" to "Transferir",
    "transfers" to "Transferencias",
    "troubleshootDiscovery" to "Solucionar el descubrimiento",
    "turnOn" to "Activar",
    "turnOnWebSharing" to "Activar el uso compartido web",
    "turnWebSharingOff" to "Desactivar el uso compartido web",
    "unfavorite" to "Quitar de favoritos",
    "unknownDevice" to "Dispositivo desconocido",
    "useDownloads" to "Usar Descargas",
    "verifyChecksums" to "Verificar sumas",
    "wallpaperColorsNote" to "Colores del fondo de pantalla para el tema de la marca",
    "wifiDirect" to "Wi-Fi Direct",
    "wifiDirectGroupOn" to "El grupo de Wi-Fi Direct está activo",
    "wifiDirectSettings" to "Ajustes de Wi-Fi Direct",
    "writeMessage" to "Escribe un mensaje",
    "yourDevice" to "Tu dispositivo",
    "model" to "Modelo",
    "type" to "Tipo",
    "lastSeen" to "Visto por última vez",
    "address" to "Dirección",

    "copied" to "Copiado",
    "active" to "Activos",
    "queued" to "En cola",
    "filesProgress" to "%s/%s archivos",
    "savedCount" to "%s guardados",
    "itemsCount" to "%s elementos",
    "wantsToSend" to "%s quiere enviar",
    "etaLabel" to "ETA %s",
    "joinNetwork" to "Unirse a “%s”",
    "messageFrom" to "Mensaje de %s",
    "musicCount" to "Música (%s)",
    "myAppsCount" to "Mis aplicaciones (%s)",
    "networkName" to "Red: %s",
    "passwordValue" to "Contraseña: %s",
    "resumeTo" to "Reanudar · %s a %s",
    "textTo" to "Texto para %s",
    "toDevice" to "Para %s",
    "totalFrom" to "Total %s · de %s",
    "doneCount" to "Listo · %s",
    "networks" to "Redes",
    "hotspotGroupSubtitle" to "Nombre, contraseña y banda de tu punto de acceso",
    "anyoneCanOffer" to "Cualquiera en la red puede ofrecer archivos",
    "folderItems" to "Carpeta · %s elementos",
    "locationOffNote" to "La ubicación está desactivada — Android oculta las redes cercanas y puede bloquear Wi-Fi Direct mientras está desactivada.",

    "hotspotAssignedNote" to "Android asigna el nombre y la contraseña del punto de acceso; la tarjeta de conexión muestra los que se aplicaron.",
    "serveFilesNote" to "Sirve archivos a cualquier navegador de esta red — no hace falta ninguna app en el otro lado.",
    "identityAnnouncedNote" to "El nombre, el modelo y el tipo se anuncian cuando el servidor se inicia",
    "quickTileNote" to "Añade el mosaico de LSEx desde el editor del panel de ajustes rápidos para compartir con un toque.",

    "quickSaveNote" to "Salta la confirmación de recepción — para todos, o solo para favoritos.",
    "autoFinishNote" to "Cierra el progreso de recepción cuando termina una transferencia",
    "verifyChecksumsNote" to "Rechaza archivos cuyo SHA-256 no coincida",
    "shareViaLinkAutoAcceptNote" to "Las subidas por enlace se saltan la confirmación",
    "createChecksumsNote" to "SHA-256 para cada archivo enviado (más lento con archivos enormes)",
    "autoRetryNote" to "Los envíos fallidos esperan y reintentan solos",
    "chunkedNote" to "Partes reanudables de 1 MiB entre dispositivos LSEx",
    "httpsNote" to "Certificado autofirmado, verificado por huella",
    "multicastGroupLabel" to "Grupo multicast (vacío = 224.0.0.167)",
    "wantsToDownloadFiles" to "%s · %s quiere descargar los archivos que compartes por enlace.",
    "bulletSameWifi" to "• Ambos dispositivos deben estar en la misma Wi-Fi / LAN (no en una red de invitados).",
    "bulletVpn" to "• Desactiva las VPN y el «aislamiento AP» del router — bloquean el descubrimiento local.",
    "bulletKeepAwake" to "• Mantén el otro dispositivo despierto con LocalSend abierto y pulsa el botón de actualizar.",
    "tourHint" to "Desliza para ver las acciones · toca dos veces para cerrar",
    "clearHistoryTitle" to "¿Borrar el historial?",
    "clearHistoryText" to "Se eliminarán todas las entradas del historial. Los archivos se quedan donde están.",
    "clearSelectionTitle" to "¿Vaciar la selección?",
    "clearSelectionText" to "Se quitarán todos los archivos y textos preparados de la selección.",
    "clearWebShareTitle" to "¿Dejar de compartir estos archivos?",
    "clearWebShareText" to "La página web no tendrá archivos para ofrecer hasta que elijas otros.",
    "sendingTo" to "Enviando a %s",
    "transferring" to "Transfiriendo",
    "serviceRunning" to "LSEx está en ejecución",
    "serviceReady" to "Listo para enviar y recibir archivos en esta red",
    "stop" to "Detener",
    "thisDevice" to "Este dispositivo",

    "receivingLabel" to "Recibiendo",
    "inputTab" to "Escribir",
    "inputFromWeb" to "Escribir al ordenador",
    "inputPlaceholder" to "Escribe o dicta aquí…",
    "inputSend" to "Escribir",
    "inputSending" to "Enviando…",
    "inputFailed" to "No se pudo escribir en el ordenador",
    "inputClear" to "Borrar texto",
    "inputPrev" to "Entrada anterior",
    "inputNext" to "Entrada siguiente",
    "inputCharCount" to "%s caracteres",
    "inputProbing" to "Conectando…",
    "inputServer" to "Servidor input-from-web",
    "inputServerNone" to "Sin configurar",
    "inputServerAddress" to "Dirección del servidor",
    "inputServerAddressHint" to "http://192.168.1.5:5123 — o pega el enlace que imprimió",
    "inputServerToken" to "Token de seguridad",
    "inputServerTokenHint" to "Opcional; se toma del enlace pegado",
    "inputServerPasteNote" to "Pegar el enlace completo de input-from-web rellena la dirección y el token.",
    "inputServerSave" to "Guardar y conectar",
    "inputServerSetupTitle" to "Conectar con input-from-web",
    "inputServerSetupNote" to "1. Ejecuta input-from-web en el ordenador.\n2. Escanea el código QR de la terminal o pega el enlace que imprime.\n3. Ambos dispositivos en la misma red Wi-Fi.",
    "inputScanQr" to "Escanear el código QR del ordenador",
    "inputScanInvalid" to "Ese código QR no es una dirección de input-from-web",
    "inputServerConnect" to "Configurar servidor",
    "inputServerEdit" to "Dirección y token",
    "inputServerUnreachable" to "No se puede acceder a input-from-web: ¿está en ejecución en el ordenador y en la misma red?",
    "inputServerTokenRejected" to "input-from-web rechazó el token: revisa la dirección y el token",
    "inputSettings" to "Ajustes de entrada",
    "inputSettingsFailed" to "No se pudo leer la configuración de input-from-web",
    "inputMethod" to "Método de entrada",
    "inputMethodType" to "Teclas",
    "inputMethodClipboard" to "Portapapeles",
    "inputAutoPaste" to "Pegar automáticamente",
    "inputPasteKey" to "Atajo de pegado",
    "inputAutoEnter" to "Pulsar Intro después",
    "inputVoiceSend" to "Enviar al decir «enviar»",
    "inputSettingsRemoteNote" to "Estos ajustes viven en el ordenador; la página web y esta pantalla los comparten.",
    "scannerInvalidCode" to "Ese código no es un código QR de Wi-Fi ni de enlace",
    "noIp" to "Sin IP",
    "portChip" to "Puerto %s",
    "protocolChip" to "Protocolo %s",
    "deviceFallback" to "Dispositivo",
    "themeSystem" to "Sistema",
    "themeLight" to "Claro",
    "themeDark" to "Oscuro",
    "languageSystem" to "Sistema",
    "deviceTypeAuto" to "Automático",
    "deviceTypeMobile" to "Móvil",
    "deviceTypeWeb" to "Web",
    "deviceTypeHeadless" to "Sin interfaz",
    "orderSmallest" to "Archivos más pequeños primero",
    "orderArrival" to "Orden de llegada",
    "orderLargest" to "Archivos más grandes primero",
    "orderName" to "Por nombre",
))

private val UiStringsByCode: Map<String, UiStrings> = mapOf(
    "en" to EnStrings,
    "es" to EsStrings,
    "ar" to UiStrings(mapOf("send" to "إرسال", "receive" to "استقبال", "settings" to "الإعدادات", "connect" to "اتصال", "nearbyDevices" to "الأجهزة القريبة", "selection" to "التحديد", "readyToSend" to "جاهز للإرسال", "history" to "السجل", "searching" to "البحث عن الأجهزة…", "troubleshoot" to "استكشاف الأخطاء وإصلاحها")),
    "az" to UiStrings(mapOf("send" to "Göndər", "receive" to "Qəbul et", "settings" to "Parametrlər", "connect" to "Qoşul", "nearbyDevices" to "Yaxınlıqdakı cihazlar", "selection" to "Seçim", "readyToSend" to "Göndərməyə hazırdır", "history" to "Tarixçə", "searching" to "Cihazlar axtarılır…", "troubleshoot" to "Problemlərin həlli")),
    "be" to UiStrings(mapOf("send" to "Адправіць", "receive" to "Прыняць", "settings" to "Налады", "connect" to "Падключыцца", "nearbyDevices" to "Блізкія прылады", "selection" to "Выбар", "readyToSend" to "Гатова да адпраўкі", "history" to "Гісторыя", "searching" to "Пошук прылад…", "troubleshoot" to "Усуненне непаладак")),
    "bg" to UiStrings(mapOf("send" to "Изпращане", "receive" to "Получаване", "settings" to "Настройки", "connect" to "Свързване", "nearbyDevices" to "Устройства наблизо", "selection" to "Избор", "readyToSend" to "Готово за изпращане", "history" to "История", "searching" to "Търсене на устройства…", "troubleshoot" to "Отстраняване на неизправности")),
    "bn" to UiStrings(mapOf("send" to "পাঠান", "receive" to "গ্রহণ করুন", "settings" to "সেটিংস", "connect" to "সংযোগ করুন", "nearbyDevices" to "কাছের ডিভাইস", "selection" to "নির্বাচন", "readyToSend" to "পাঠানোর জন্য প্রস্তুত", "history" to "ইতিহাস", "searching" to "ডিভাইস খোঁজা হচ্ছে…", "troubleshoot" to "সমস্যা সমাধান")),
    "ca" to UiStrings(mapOf("send" to "Envia", "receive" to "Rep", "settings" to "Configuració", "connect" to "Connecta", "nearbyDevices" to "Dispositius propers", "selection" to "Selecció", "readyToSend" to "A punt per enviar", "history" to "Historial", "searching" to "Cercant dispositius…", "troubleshoot" to "Resolució de problemes")),
    "cs" to UiStrings(mapOf("send" to "Odeslat", "receive" to "Přijmout", "settings" to "Nastavení", "connect" to "Připojit", "nearbyDevices" to "Zařízení v okolí", "selection" to "Výběr", "readyToSend" to "Připraveno k odeslání", "history" to "Historie", "searching" to "Hledání zařízení…", "troubleshoot" to "Řešení potíží")),
    "da" to UiStrings(mapOf("send" to "Send", "receive" to "Modtag", "settings" to "Indstillinger", "connect" to "Forbind", "nearbyDevices" to "Enheder i nærheden", "selection" to "Valg", "readyToSend" to "Klar til at sende", "history" to "Historik", "searching" to "Søger efter enheder…", "troubleshoot" to "Fejlfinding")),
    "de" to UiStrings(mapOf("send" to "Senden", "receive" to "Empfangen", "settings" to "Einstellungen", "connect" to "Verbinden", "nearbyDevices" to "Geräte in der Nähe", "selection" to "Auswahl", "readyToSend" to "Bereit zum Senden", "history" to "Verlauf", "searching" to "Geräte werden gesucht…", "troubleshoot" to "Fehlerbehebung")),
    "el" to UiStrings(mapOf("send" to "Αποστολή", "receive" to "Λήψη", "settings" to "Ρυθμίσεις", "connect" to "Σύνδεση", "nearbyDevices" to "Κοντινές συσκευές", "selection" to "Επιλογή", "readyToSend" to "Έτοιμο για αποστολή", "history" to "Ιστορικό", "searching" to "Αναζήτηση συσκευών…", "troubleshoot" to "Αντιμετώπιση προβλημάτων")),
    "et" to UiStrings(mapOf("send" to "Saada", "receive" to "Võta vastu", "settings" to "Seaded", "connect" to "Ühenda", "nearbyDevices" to "Läheduses olevad seadmed", "selection" to "Valik", "readyToSend" to "Saatmiseks valmis", "history" to "Ajalugu", "searching" to "Seadmete otsimine…", "troubleshoot" to "Tõrkeotsing")),
    "eu" to UiStrings(mapOf("send" to "Bidali", "receive" to "Jaso", "settings" to "Ezarpenak", "connect" to "Konektatu", "nearbyDevices" to "Inguruko gailuak", "selection" to "Hautaketa", "readyToSend" to "Bidaltzeko prest", "history" to "Historia", "searching" to "Gailuak bilatzen…", "troubleshoot" to "Arazoak konpontzea")),
    "fa" to UiStrings(mapOf("send" to "ارسال", "receive" to "دریافت", "settings" to "تنظیمات", "connect" to "اتصال", "nearbyDevices" to "دستگاه‌های نزدیک", "selection" to "انتخاب", "readyToSend" to "آماده ارسال", "history" to "تاریخچه", "searching" to "در حال جستجوی دستگاه‌ها…", "troubleshoot" to "عیب‌یابی")),
    "fi" to UiStrings(mapOf("send" to "Lähetä", "receive" to "Vastaanota", "settings" to "Asetukset", "connect" to "Yhdistä", "nearbyDevices" to "Lähellä olevat laitteet", "selection" to "Valinta", "readyToSend" to "Valmis lähetettäväksi", "history" to "Historia", "searching" to "Etsitään laitteita…", "troubleshoot" to "Vianmääritys")),
    "fil" to UiStrings(mapOf("send" to "Ipadala", "receive" to "Tanggapin", "settings" to "Mga Setting", "connect" to "Kumonekta", "nearbyDevices" to "Mga kalapit na device", "selection" to "Pinili", "readyToSend" to "Handang ipadala", "history" to "Kasaysayan", "searching" to "Naghahanap ng mga device…", "troubleshoot" to "Pag-troubleshoot")),
    "fr" to UiStrings(mapOf("send" to "Envoyer", "receive" to "Recevoir", "settings" to "Paramètres", "connect" to "Connecter", "nearbyDevices" to "Appareils à proximité", "selection" to "Sélection", "readyToSend" to "Prêt à envoyer", "history" to "Historique", "searching" to "Recherche d'appareils…", "troubleshoot" to "Dépannage")),
    "ga" to UiStrings(mapOf("send" to "Seol", "receive" to "Faigh", "settings" to "Socruithe", "connect" to "Ceangail", "nearbyDevices" to "Gléasanna in aice láimhe", "selection" to "Roghnúchán", "readyToSend" to "Réidh le seoladh", "history" to "Stair", "searching" to "Ag cuardach gléasanna…", "troubleshoot" to "Fabhtcheartú")),
    "gl" to UiStrings(mapOf("send" to "Enviar", "receive" to "Recibir", "settings" to "Axustes", "connect" to "Conectar", "nearbyDevices" to "Dispositivos próximos", "selection" to "Selección", "readyToSend" to "Listo para enviar", "history" to "Historial", "searching" to "Buscando dispositivos…", "troubleshoot" to "Resolución de problemas")),
    "gu" to UiStrings(mapOf("send" to "મોકલો", "receive" to "પ્રાપ્ત કરો", "settings" to "સેટિંગ્સ", "connect" to "કનેક્ટ કરો", "nearbyDevices" to "નજીકના ઉપકરણો", "selection" to "પસંદગી", "readyToSend" to "મોકલવા માટે તૈયાર", "history" to "ઇતિહાસ", "searching" to "ઉપકરણો શોધી રહ્યાં છે…", "troubleshoot" to "મુશ્કેલીનિવારણ")),
    "he" to UiStrings(mapOf("send" to "שליחה", "receive" to "קבלה", "settings" to "הגדרות", "connect" to "התחברות", "nearbyDevices" to "מכשירים בקרבת מקום", "selection" to "בחירה", "readyToSend" to "מוכן לשליחה", "history" to "היסטוריה", "searching" to "מחפש מכשירים…", "troubleshoot" to "פתרון בעיות")),
    "hi" to UiStrings(mapOf("send" to "भेजें", "receive" to "प्राप्त करें", "settings" to "सेटिंग्स", "connect" to "कनेक्ट करें", "nearbyDevices" to "आस-पास के डिवाइस", "selection" to "चयन", "readyToSend" to "भेजने के लिए तैयार", "history" to "इतिहास", "searching" to "डिवाइस खोजे जा रहे हैं…", "troubleshoot" to "समस्या निवारण")),
    "hu" to UiStrings(mapOf("send" to "Küldés", "receive" to "Fogadás", "settings" to "Beállítások", "connect" to "Csatlakozás", "nearbyDevices" to "Közeli eszközök", "selection" to "Kijelölés", "readyToSend" to "Küldésre kész", "history" to "Előzmények", "searching" to "Eszközök keresése…", "troubleshoot" to "Hibaelhárítás")),
    "hy" to UiStrings(mapOf("send" to "Ուղարկել", "receive" to "Ստանալ", "settings" to "Կարգավորումներ", "connect" to "Միանալ", "nearbyDevices" to "Մոտակա սարքեր", "selection" to "Ընտրություն", "readyToSend" to "Պատրաստ է ուղարկման", "history" to "Պատմություն", "searching" to "Սարքերի որոնում…", "troubleshoot" to "Խնդիրների լուծում")),
    "id" to UiStrings(mapOf("send" to "Kirim", "receive" to "Terima", "settings" to "Pengaturan", "connect" to "Hubungkan", "nearbyDevices" to "Perangkat di sekitar", "selection" to "Pilihan", "readyToSend" to "Siap dikirim", "history" to "Riwayat", "searching" to "Mencari perangkat…", "troubleshoot" to "Pemecahan masalah")),
    "it" to UiStrings(mapOf("send" to "Invia", "receive" to "Ricevi", "settings" to "Impostazioni", "connect" to "Connetti", "nearbyDevices" to "Dispositivi vicini", "selection" to "Selezione", "readyToSend" to "Pronto per l'invio", "history" to "Cronologia", "searching" to "Ricerca dispositivi…", "troubleshoot" to "Risoluzione dei problemi")),
    "ja" to UiStrings(mapOf("send" to "送信", "receive" to "受信", "settings" to "設定", "connect" to "接続", "nearbyDevices" to "近くのデバイス", "selection" to "選択", "readyToSend" to "送信の準備ができました", "history" to "履歴", "searching" to "デバイスを検索中…", "troubleshoot" to "トラブルシューティング")),
    "km" to UiStrings(mapOf("send" to "ផ្ញើ", "receive" to "ទទួល", "settings" to "ការកំណត់", "connect" to "ភ្ជាប់", "nearbyDevices" to "ឧបករណ៍នៅជិត", "selection" to "ការជ្រើសរើស", "readyToSend" to "រួចរាល់ដើម្បីផ្ញើ", "history" to "ប្រវត្តិ", "searching" to "កំពុងស្វែងរកឧបករណ៍…", "troubleshoot" to "ការដោះស្រាយបញ្ហា")),
    "ko" to UiStrings(mapOf("send" to "보내기", "receive" to "받기", "settings" to "설정", "connect" to "연결", "nearbyDevices" to "주변 기기", "selection" to "선택", "readyToSend" to "보낼 준비 완료", "history" to "기록", "searching" to "기기 검색 중…", "troubleshoot" to "문제 해결")),
    "ky" to UiStrings(mapOf("send" to "Жөнөтүү", "receive" to "Кабыл алуу", "settings" to "Орнотуулар", "connect" to "Туташуу", "nearbyDevices" to "Жакындагы түзмөктөр", "selection" to "Тандама", "readyToSend" to "Жөнөтүүгө даяр", "history" to "Тарых", "searching" to "Түзмөктөр изделип жатат…", "troubleshoot" to "Каталарды оңдоо")),
    "lo" to UiStrings(mapOf("send" to "ສົ່ງ", "receive" to "ຮັບ", "settings" to "ການຕັ້ງຄ່າ", "connect" to "ເຊື່ອມຕໍ່", "nearbyDevices" to "ອຸປະກອນໃກ້ຄຽງ", "selection" to "ການເລືອກ", "readyToSend" to "ພ້ອມສົ່ງ", "history" to "ປະຫວັດ", "searching" to "ກຳລັງຄົ້ນຫາອຸປະກອນ…", "troubleshoot" to "ການແກ້ໄຂບັນຫາ")),
    "ml" to UiStrings(mapOf("send" to "അയയ്ക്കുക", "receive" to "സ്വീകരിക്കുക", "settings" to "ക്രമീകരണങ്ങൾ", "connect" to "കണക്റ്റ് ചെയ്യുക", "nearbyDevices" to "സമീപത്തെ ഉപകരണങ്ങൾ", "selection" to "തിരഞ്ഞെടുപ്പ്", "readyToSend" to "അയയ്ക്കാൻ തയ്യാറാണ്", "history" to "ചരിത്രം", "searching" to "ഉപകരണങ്ങൾ തിരയുന്നു…", "troubleshoot" to "ട്രബിൾഷൂട്ടിംഗ്")),
    "mn" to UiStrings(mapOf("send" to "Илгээх", "receive" to "Хүлээн авах", "settings" to "Тохиргоо", "connect" to "Холбогдох", "nearbyDevices" to "Ойролцоох төхөөрөмжүүд", "selection" to "Сонголт", "readyToSend" to "Илгээхэд бэлэн", "history" to "Түүх", "searching" to "Төхөөрөмж хайж байна…", "troubleshoot" to "Алдаа засах")),
    "ms" to UiStrings(mapOf("send" to "Hantar", "receive" to "Terima", "settings" to "Tetapan", "connect" to "Sambung", "nearbyDevices" to "Peranti berdekatan", "selection" to "Pilihan", "readyToSend" to "Sedia untuk dihantar", "history" to "Sejarah", "searching" to "Mencari peranti…", "troubleshoot" to "Penyelesaian masalah")),
    "ne" to UiStrings(mapOf("send" to "पठाउनुहोस्", "receive" to "प्राप्त गर्नुहोस्", "settings" to "सेटिङहरू", "connect" to "जडान गर्नुहोस्", "nearbyDevices" to "नजिकका उपकरणहरू", "selection" to "चयन", "readyToSend" to "पठाउन तयार", "history" to "इतिहास", "searching" to "उपकरणहरू खोज्दै…", "troubleshoot" to "समस्या समाधान")),
    "nl" to UiStrings(mapOf("send" to "Verzenden", "receive" to "Ontvangen", "settings" to "Instellingen", "connect" to "Verbinden", "nearbyDevices" to "Apparaten in de buurt", "selection" to "Selectie", "readyToSend" to "Klaar om te verzenden", "history" to "Geschiedenis", "searching" to "Zoeken naar apparaten…", "troubleshoot" to "Probleemoplossing")),
    "pl" to UiStrings(mapOf("send" to "Wyślij", "receive" to "Odbierz", "settings" to "Ustawienia", "connect" to "Połącz", "nearbyDevices" to "Urządzenia w pobliżu", "selection" to "Wybór", "readyToSend" to "Gotowe do wysłania", "history" to "Historia", "searching" to "Wyszukiwanie urządzeń…", "troubleshoot" to "Rozwiązywanie problemów")),
    "pt-BR" to UiStrings(mapOf("send" to "Enviar", "receive" to "Receber", "settings" to "Configurações", "connect" to "Conectar", "nearbyDevices" to "Dispositivos próximos", "selection" to "Seleção", "readyToSend" to "Pronto para enviar", "history" to "Histórico", "searching" to "Procurando dispositivos…", "troubleshoot" to "Solução de problemas")),
    "pt-PT" to UiStrings(mapOf("send" to "Enviar", "receive" to "Receber", "settings" to "Definições", "connect" to "Ligar", "nearbyDevices" to "Dispositivos próximos", "selection" to "Seleção", "readyToSend" to "Pronto para enviar", "history" to "Histórico", "searching" to "A procurar dispositivos…", "troubleshoot" to "Resolução de problemas")),
    "ro" to UiStrings(mapOf("send" to "Trimite", "receive" to "Primește", "settings" to "Setări", "connect" to "Conectare", "nearbyDevices" to "Dispozitive din apropiere", "selection" to "Selecție", "readyToSend" to "Gata de trimis", "history" to "Istoric", "searching" to "Se caută dispozitive…", "troubleshoot" to "Depanare")),
    "ru" to UiStrings(mapOf("send" to "Отправить", "receive" to "Получить", "settings" to "Настройки", "connect" to "Подключиться", "nearbyDevices" to "Устройства рядом", "selection" to "Выбор", "readyToSend" to "Готово к отправке", "history" to "История", "searching" to "Поиск устройств…", "troubleshoot" to "Устранение неполадок")),
    "si" to UiStrings(mapOf("send" to "යවන්න", "receive" to "ලබාගන්න", "settings" to "සැකසීම්", "connect" to "සම්බන්ධ වන්න", "nearbyDevices" to "අසල උපාංග", "selection" to "තේරීම", "readyToSend" to "යැවීමට සූදානම්", "history" to "ඉතිහාසය", "searching" to "උපාංග සොයමින්…", "troubleshoot" to "දෝශ නිරාකරණය")),
    "sk" to UiStrings(mapOf("send" to "Odoslať", "receive" to "Prijať", "settings" to "Nastavenia", "connect" to "Pripojiť", "nearbyDevices" to "Zariadenia v okolí", "selection" to "Výber", "readyToSend" to "Pripravené na odoslanie", "history" to "História", "searching" to "Hľadanie zariadení…", "troubleshoot" to "Riešenie problémov")),
    "sl" to UiStrings(mapOf("send" to "Pošlji", "receive" to "Prejmi", "settings" to "Nastavitve", "connect" to "Poveži", "nearbyDevices" to "Naprave v bližini", "selection" to "Izbira", "readyToSend" to "Pripravljeno na pošiljanje", "history" to "Zgodovina", "searching" to "Iskanje naprav…", "troubleshoot" to "Odpravljanje težav")),
    "sr" to UiStrings(mapOf("send" to "Пошаљи", "receive" to "Прими", "settings" to "Подешавања", "connect" to "Повежи", "nearbyDevices" to "Уређаји у близини", "selection" to "Избор", "readyToSend" to "Спремно за слање", "history" to "Историја", "searching" to "Тражење уређаја…", "troubleshoot" to "Решавање проблема")),
    "sr-Cyrl" to UiStrings(mapOf("send" to "Пошаљи", "receive" to "Прими", "settings" to "Подешавања", "connect" to "Повежи", "nearbyDevices" to "Уређаји у близини", "selection" to "Избор", "readyToSend" to "Спремно за слање", "history" to "Историја", "searching" to "Тражење уређаја…", "troubleshoot" to "Решавање проблема")),
    "sv" to UiStrings(mapOf("send" to "Skicka", "receive" to "Ta emot", "settings" to "Inställningar", "connect" to "Anslut", "nearbyDevices" to "Enheter i närheten", "selection" to "Val", "readyToSend" to "Redo att skicka", "history" to "Historik", "searching" to "Söker efter enheter…", "troubleshoot" to "Felsökning")),
    "ta" to UiStrings(mapOf("send" to "அனுப்பு", "receive" to "பெறு", "settings" to "அமைப்புகள்", "connect" to "இணை", "nearbyDevices" to "அருகிலுள்ள சாதனங்கள்", "selection" to "தேர்வு", "readyToSend" to "அனுப்பத் தயார்", "history" to "வரலாறு", "searching" to "சாதனங்களைத் தேடுகிறது…", "troubleshoot" to "சரிசெய்தல்")),
    "th" to UiStrings(mapOf("send" to "ส่ง", "receive" to "รับ", "settings" to "การตั้งค่า", "connect" to "เชื่อมต่อ", "nearbyDevices" to "อุปกรณ์ใกล้เคียง", "selection" to "รายการที่เลือก", "readyToSend" to "พร้อมส่ง", "history" to "ประวัติ", "searching" to "กำลังค้นหาอุปกรณ์…", "troubleshoot" to "การแก้ปัญหา")),
    "tr" to UiStrings(mapOf("send" to "Gönder", "receive" to "Al", "settings" to "Ayarlar", "connect" to "Bağlan", "nearbyDevices" to "Yakındaki cihazlar", "selection" to "Seçim", "readyToSend" to "Göndermeye hazır", "history" to "Geçmiş", "searching" to "Cihazlar aranıyor…", "troubleshoot" to "Sorun giderme")),
    "uk" to UiStrings(mapOf("send" to "Надіслати", "receive" to "Отримати", "settings" to "Налаштування", "connect" to "Підключитися", "nearbyDevices" to "Пристрої поблизу", "selection" to "Вибір", "readyToSend" to "Готово до надсилання", "history" to "Історія", "searching" to "Пошук пристроїв…", "troubleshoot" to "Усунення несправностей")),
    "ur" to UiStrings(mapOf("send" to "بھیجیں", "receive" to "وصول کریں", "settings" to "ترتیبات", "connect" to "منسلک کریں", "nearbyDevices" to "قریبی آلات", "selection" to "انتخاب", "readyToSend" to "بھیجنے کے لیے تیار", "history" to "تاریخ", "searching" to "آلات تلاش کیے جا رہے ہیں…", "troubleshoot" to "خرابیوں کا ازالہ")),
    "uz" to UiStrings(mapOf("send" to "Yuborish", "receive" to "Qabul qilish", "settings" to "Sozlamalar", "connect" to "Ulanish", "nearbyDevices" to "Yaqin atrofdagi qurilmalar", "selection" to "Tanlov", "readyToSend" to "Yuborishga tayyor", "history" to "Tarix", "searching" to "Qurilmalar qidirilmoqda…", "troubleshoot" to "Muammolarni bartaraf etish")),
    "vi" to UiStrings(mapOf("send" to "Gửi", "receive" to "Nhận", "settings" to "Cài đặt", "connect" to "Kết nối", "nearbyDevices" to "Thiết bị lân cận", "selection" to "Đã chọn", "readyToSend" to "Sẵn sàng gửi", "history" to "Lịch sử", "searching" to "Đang tìm thiết bị…", "troubleshoot" to "Khắc phục sự cố")),
    "zh-CN" to UiStrings(mapOf(
        "send" to "发送", "receive" to "接收", "settings" to "设置", "connect" to "连接",
        "nearbyDevices" to "附近的设备", "selection" to "已选内容", "readyToSend" to "准备发送",
        "history" to "历史", "searching" to "正在搜索设备…", "troubleshoot" to "故障排除",
        "accept" to "接受", "add" to "添加", "addIpAddress" to "添加 IP 地址",
        "addDeviceByIp" to "按 IP 添加设备", "addFiles" to "添加文件", "addText" to "添加",
        "advancedSettings" to "高级设置", "alwaysOnTop" to "窗口置顶", "animations" to "动画",
        "appearance" to "外观", "autoFinish" to "自动完成", "autoAcceptWebUploads" to "自动接受网页上传",
        "back" to "返回", "band" to "频段", "browseStorage" to "浏览你的存储",
        "browserDownloadRequest" to "浏览器下载请求", "browsersCanOpen" to "网络中的浏览器可以打开：",
        "browseEllipsis" to "浏览…", "cancel" to "取消", "cancelSend" to "取消发送",
        "cancelThisSend" to "取消本次发送", "changeAvatar" to "更换头像", "chooseFiles" to "选择文件",
        "chooseFolder" to "选择文件夹", "chooseYourAvatar" to "选择你的头像",
        "chunkedTransfers" to "分块传输", "clear" to "清除", "close" to "关闭",
        "colorScheme" to "配色方案",
        "connectLabel" to "连接", "connected" to "已连接", "connection" to "连接",
        "copy" to "复制", "copyDownloadLink" to "复制下载链接",
        "copyText" to "复制文本", "createChecksums" to "创建校验和", "decline" to "拒绝",
        "desktop" to "桌面", "destinationFolder" to "目标文件夹", "destinationFolderPath" to "目标文件夹路径",
        "details" to "详细信息", "deviceInfo" to "设备信息", "deviceModel" to "设备型号",
        "deviceModelHint" to "设备型号（留空 = 自动）", "deviceName" to "设备名称",
        "deviceNameAlias" to "设备名称（别名）", "deviceType" to "设备类型",

        "discard" to "放弃", "discoveryTimeout" to "发现超时（秒）", "dismiss" to "关闭",
        "done" to "完成", "downloadApi" to "下载接口（API）",
        "editText" to "编辑文本", "encryptionHttps" to "加密（HTTPS）",
        "failed" to "失败",
        "favorite" to "收藏", "favoriteDevices" to "收藏的设备", "favorites" to "收藏",
        "filter" to "筛选", "fingerprint" to "指纹", "general" to "通用", "grant" to "授予",
        "home" to "主页",
        "groupNamePasswordBand" to "群组名称、密码和频段", "hideSystem" to "隐藏系统设备",
        "historyLabel" to "历史记录", "hotspot" to "热点", "hotspotIsOn" to "热点已开启",
        "hotspotSettings" to "热点设置", "ipAddressHint" to "IP 地址（可选 IP:端口）",
        "installPackage" to "安装此安装包",
        "language" to "语言", "linkSharing" to "链接共享",
        "shareAppSubtitle" to "链接、蓝牙或发布页面",
        "loading" to "加载中…", "materialYou" to "Material You", "mediaAccessNeeded" to "需要媒体访问权限",
        "message" to "消息", "minimizeToTray" to "最小化到托盘", "moreSendOptions" to "更多发送选项",
        "nearbyNetworks" to "附近的网络", "network" to "网络", "noFilesSharedYet" to "尚未共享任何文件。",
        "nothingHereYet" to "这里还没有内容。", "nothingTransferring" to "当前没有正在传输的任务。",
        "nothingYetFinished" to "暂无内容——已完成的传输会显示在这里。", "ok" to "确定",
        "on" to "开启", "onlyForThisFolder" to "仅限此文件夹", "open" to "打开",
        "openFile" to "打开文件", "openReleasesPage" to "打开发布页面",

        "otherDevicesCanFind" to "其他设备可以发现你并向你发送文件", "pin" to "PIN 码",
        "pinHint" to "PIN 码（留空 = 无 PIN）", "password" to "密码",
        "passwordHint" to "密码（留空 = 无 / 使用系统设置）", "paste" to "粘贴",
        "pasteFromClipboard" to "从剪贴板粘贴", "pause" to "暂停",
        "pausedChunkedNote" to "已暂停——分块文件会从停止处继续。",
        "photosVideosGalleryNote" to "照片和视频将保存到 Pictures / Movies",
        "pickDeviceFirst" to "请先选择一台设备",
        "pickFilesToSend" to "选择要发送的文件", "pickFilesSystemPicker" to "使用系统选择器选择文件",
        "playInSystemPlayer" to "在系统播放器中播放", "port" to "端口", "preview" to "预览",
        "quickSave" to "自动保存", "quickShareTile" to "快速共享磁贴",
        "receiveQueueOrder" to "接收队列顺序", "receiveViaLink" to "通过链接接收",
        "recheck" to "重新检查", "removeFavorite" to "取消收藏", "removeFromHistory" to "从历史记录中移除",
        "rename" to "重命名", "renameEdit" to "重命名 / 编辑", "renameFile" to "重命名文件",
        "reorder" to "重新排序", "requirePin" to "要求 PIN 码", "restart" to "重启",
        "restartServerToApply" to "重启服务器以应用更改", "resume" to "继续", "retry" to "重试",
        "retryAutomatically" to "自动重试", "retryThisFile" to "重试此文件", "retryWithPin" to "使用 PIN 码重试",
        "reverseOrder" to "倒序", "save" to "保存", "saveAdvancedNetwork" to "保存高级网络设置",
        "saveDestination" to "保存目标位置", "saveModel" to "保存型号", "saveName" to "保存名称",
        "savePortAndPin" to "保存端口和 PIN", "saveToGallery" to "保存到相册", "saveToHistory" to "保存到历史记录",
        "saveWindowPlacement" to "保存窗口位置", "scanCode" to "扫描二维码",
        "scanCodeToJoin" to "扫描二维码加入网络", "scanAgain" to "重新扫描", "scanForNetworks" to "扫描网络",
        "searchAgain" to "重新搜索", "searchApps" to "搜索应用", "searchMusic" to "搜索音乐",
        "searchThisFolder" to "在此文件夹中搜索", "secured" to "已加密", "selected" to "已选中",
        "sendLabel" to "发送", "sendText" to "发送文本", "sendToMultiple" to "发送到多台设备",
        "sendViaLink" to "通过链接发送", "sending" to "正在发送", "server" to "服务器",
        "setupConnection" to "配置你的连接", "share" to "共享", "shareLsex" to "共享 LSEx",
        "shareViaBluetooth" to "通过蓝牙共享", "shareViaLink" to "通过链接共享",
        "shareViaLinkWebNote" to "链接共享网页及上传", "showHiddenFilesLabel" to "显示隐藏文件",

        "skipPromptWebUploads" to "跳过网页上传文件的提示",
        "someFilesNeedAttention" to "部分文件需要处理——点击查看",
        "sort" to "排序", "stageForResending" to "准备重新发送",
        "startWifiDirect" to "开启 Wi-Fi 直连", "startHotspot" to "开启热点",
        "startupPage" to "启动页面", "startupPageNote" to "应用启动时打开的标签页",
        "stopWifiDirect" to "关闭 Wi-Fi 直连", "stopHotspot" to "关闭热点", "storage" to "存储",

        "deviceAppearsNote" to "设备响应后会出现在列表中。",
        "folderNoFiles" to "此文件夹没有可发送的文件。", "folderEmpty" to "此文件夹为空。",
        "transfer" to "传输", "transfers" to "传输", "troubleshootDiscovery" to "排查设备发现问题",
        "turnOn" to "开启", "turnOnWebSharing" to "开启网页共享", "turnWebSharingOff" to "关闭网页共享",
        "unfavorite" to "取消收藏", "unknownDevice" to "未知设备", "useDownloads" to "使用下载文件夹",
        "verifyChecksums" to "校验校验和", "wallpaperColorsNote" to "品牌主题的壁纸取色",
        "wifiDirect" to "Wi-Fi 直连", "wifiDirectGroupOn" to "Wi-Fi 直连群组已开启",
        "wifiDirectSettings" to "Wi-Fi 直连设置", "writeMessage" to "输入消息",
        "yourDevice" to "你的设备", "model" to "型号", "type" to "类型", "lastSeen" to "最近上线",
        "address" to "地址",

        "copied" to "已复制", "active" to "进行中", "queued" to "排队中",
        "filesProgress" to "%s/%s 个文件", "savedCount" to "已保存 %s 个",
        "itemsCount" to "%s 项", "wantsToSend" to "%s 想要发送", "etaLabel" to "预计 %s",
        "joinNetwork" to "加入“%s”", "messageFrom" to "来自 %s 的消息", "musicCount" to "音乐（%s）",
        "myAppsCount" to "我的应用（%s）", "networkName" to "网络：%s", "passwordValue" to "密码：%s",
        "resumeTo" to "继续 · %s 到 %s", "textTo" to "发送文本给 %s", "toDevice" to "发送给 %s",
        "totalFrom" to "共 %s · 来自 %s", "doneCount" to "已完成 · %s", "networks" to "网络",
        "hotspotGroupSubtitle" to "热点的名称、密码和频段", "anyoneCanOffer" to "网络中的任何人都可以提供文件",
        "folderItems" to "文件夹 · %s 项",
        "locationOffNote" to "定位已关闭——Android 会隐藏附近网络，并可能阻止 Wi-Fi 直连。",

        "hotspotAssignedNote" to "名称和密码由 Android 分配，连接卡片会显示实际生效的那一组。",
        "serveFilesNote" to "向此网络中的任意浏览器提供文件——对方无需安装应用。",
        "identityAnnouncedNote" to "服务器启动时会广播名称、型号和类型",
        "quickTileNote" to "在快捷设置面板编辑器中添加 LSEx 磁贴，一键发起共享。",

        "quickSaveNote" to "跳过接受提示——对所有设备，或仅对收藏设备。",
        "autoFinishNote" to "传输结束后关闭接收进度",
        "verifyChecksumsNote" to "拒绝 SHA-256 不匹配的文件",
        "shareViaLinkAutoAcceptNote" to "通过链接的上传会跳过接受提示",
        "createChecksumsNote" to "为每个发送的文件生成 SHA-256（大文件较慢）",
        "autoRetryNote" to "失败的发送会自动退避并重试",
        "chunkedNote" to "LSEx 设备之间以 1 MiB 分块传输，支持断点续传",
        "httpsNote" to "自签名证书，通过指纹校验",
        "multicastGroupLabel" to "组播组（留空 = 224.0.0.167）",
        "wantsToDownloadFiles" to "%s · %s 想要下载你通过链接共享的文件。",
        "bulletSameWifi" to "• 两台设备必须处于同一 Wi-Fi / 局域网（不能是访客网络）。",
        "bulletVpn" to "• 关闭 VPN 和路由器上的“AP 隔离”——它们会阻止本地发现。",
        "bulletKeepAwake" to "• 让另一台设备保持 LocalSend 打开并处于唤醒状态，然后点击刷新按钮。",
        "tourHint" to "滑动显示操作 · 双击移除",
        "clearHistoryTitle" to "清除历史记录？",
        "clearHistoryText" to "历史记录中的所有条目都将被移除。文件本身仍保留在原处。",
        "clearSelectionTitle" to "清空已选内容？",
        "clearSelectionText" to "所有暂存的文件和文本都将从已选内容中移除。",
        "clearWebShareTitle" to "停止共享这些文件？",
        "clearWebShareText" to "在你选择新文件之前，网页将没有可提供的文件。",
        "sendingTo" to "正在发送给 %s", "transferring" to "正在传输",
        "serviceRunning" to "LSEx 正在运行", "serviceReady" to "已就绪，可在此网络收发文件",
        "stop" to "停止", "thisDevice" to "本设备",
        "receivingLabel" to "正在接收",
        "inputTab" to "输入",
        "inputFromWeb" to "输入到电脑",
        "inputPlaceholder" to "在此输入或语音听写…",
        "inputSend" to "输入到电脑",
        "inputSending" to "发送中…",
        "inputFailed" to "无法输入到电脑",
        "inputClear" to "清除文本",
        "inputPrev" to "上一条",
        "inputNext" to "下一条",
        "inputCharCount" to "%s 字",
        "inputProbing" to "正在连接…",
        "inputServer" to "input-from-web 服务器",
        "inputServerNone" to "未配置",
        "inputServerAddress" to "服务器地址",
        "inputServerAddressHint" to "http://192.168.1.5:5123 —— 或粘贴程序打印的链接",
        "inputServerToken" to "安全令牌",
        "inputServerTokenHint" to "可留空；粘贴完整链接会自动填入",
        "inputServerPasteNote" to "粘贴 input-from-web 打印的完整链接，会自动拆分地址和令牌。",
        "inputServerSave" to "保存并连接",
        "inputServerSetupTitle" to "连接 input-from-web",
        "inputServerSetupNote" to "1. 在电脑上运行 input-from-web。\n2. 扫描终端里的二维码，或粘贴它打印的链接。\n3. 手机与电脑在同一 Wi-Fi。",
        "inputScanQr" to "扫描电脑上的二维码",
        "inputScanInvalid" to "这个二维码不是 input-from-web 的地址",
        "inputServerConnect" to "配置服务器",
        "inputServerEdit" to "地址与令牌",
        "inputServerUnreachable" to "无法连接 input-from-web——确认电脑上的程序在运行且在同一网络",
        "inputServerTokenRejected" to "input-from-web 拒绝了令牌——请检查地址和令牌",
        "inputSettings" to "输入设置",
        "inputSettingsFailed" to "读取 input-from-web 的设置失败",
        "inputMethod" to "输入方式",
        "inputMethodType" to "逐字键入",
        "inputMethodClipboard" to "剪贴板",
        "inputAutoPaste" to "自动粘贴",
        "inputPasteKey" to "粘贴快捷键",
        "inputAutoEnter" to "自动回车",
        "inputVoiceSend" to "说“发送”时自动发送",
        "inputSettingsRemoteNote" to "设置保存在电脑端，与网页共用同一份。",
        "cancelled" to "已取消", "completed" to "已完成", "filesSummary" to "%s 个文件 · %s",
        "remove" to "移除", "resumable" to "可续传",
        "sentFilesSummary" to "已发送 · %s 个文件 · %s",
        "sentProgress" to "已发送 %s/%s", "sentProgressFailed" to "已发送 %s/%s · %s 失败",
        "transferComplete" to "传输完成", "waiting" to "等待中", "waitingToSend" to "%s 个等待发送",
        "scannerInvalidCode" to "这不是 Wi-Fi 或链接二维码",
        "noIp" to "无 IP",
        "portChip" to "端口 %s",
        "protocolChip" to "协议 %s",
        "deviceFallback" to "设备",
        "themeSystem" to "跟随系统",
        "themeLight" to "浅色",
        "themeDark" to "深色",
        "languageSystem" to "跟随系统",
        "deviceTypeAuto" to "自动",
        "deviceTypeMobile" to "手机",
        "deviceTypeWeb" to "网页",
        "deviceTypeHeadless" to "无界面",
        "orderSmallest" to "最小文件优先",
        "orderArrival" to "按到达顺序",
        "orderLargest" to "最大文件优先",
        "orderName" to "按名称",
    )),
    "zh-HK" to UiStrings(mapOf(
        "accept" to "接受", "active" to "進行中", "add" to "新增",
        "addDeviceByIp" to "按 IP 新增裝置", "addFiles" to "新增檔案", "addIpAddress" to "新增 IP 地址",
        "addText" to "新增", "address" to "地址",
        "advancedSettings" to "高級設定", "alwaysOnTop" to "窗口置頂", "animations" to "動畫",
        "anyoneCanOffer" to "網絡中的任何人都可以提供檔案", "appearance" to "外觀", "autoAcceptWebUploads" to "自動接受網頁上傳",
        "autoFinish" to "自動完成", "autoFinishNote" to "傳輸結束後關閉接收進度", "autoRetryNote" to "失敗的傳送會自動退避並重試",
        "back" to "返回", "band" to "頻段", "browseEllipsis" to "瀏覽…",
        "browseStorage" to "瀏覽你的儲存", "browserDownloadRequest" to "瀏覽器下載請求", "browsersCanOpen" to "網絡中的瀏覽器可以開啟：",
        "bulletKeepAwake" to "• 讓另一台裝置保持 LocalSend 開啟並處於喚醒狀態，然後點擊刷新按鈕。", "bulletSameWifi" to "• 兩台裝置必須處於同一 Wi-Fi / 局域網（不能是訪客網絡）。", "bulletVpn" to "• 關閉 VPN 和路由器上的“AP 隔離”——它們會阻止本地發現。",
        "cancel" to "取消", "cancelSend" to "取消傳送", "cancelThisSend" to "取消本次傳送",
        "changeAvatar" to "更換頭像", "chooseFiles" to "選擇檔案", "chooseFolder" to "選擇資料夾",
        "chooseYourAvatar" to "選擇你的頭像", "chunkedNote" to "LSEx 裝置之間以 1 MiB 分塊傳輸，支援斷點續傳", "chunkedTransfers" to "分塊傳輸",
        "clear" to "清除", "clearHistoryText" to "歷史記錄中的所有條目都將被移除。檔案本身仍保留在原處。", "clearHistoryTitle" to "清除歷史記錄？",
        "clearSelectionText" to "所有暫存的檔案和文本都將從已選內容中移除。", "clearSelectionTitle" to "清空已選內容？", "clearWebShareText" to "在你選擇新檔案之前，網頁將沒有可提供的檔案。",
        "clearWebShareTitle" to "停止共享這些檔案？", "close" to "關閉", "colorScheme" to "配色方案",
        "connect" to "連接", "connectLabel" to "連接",
        "connected" to "已連接", "connection" to "連接", "copied" to "已複製",
        "copy" to "複製", "copyDownloadLink" to "複製下載連結",
        "copyText" to "複製文本", "createChecksums" to "創建校驗和", "createChecksumsNote" to "為每個傳送的檔案生成 SHA-256（大檔案較慢）",
        "decline" to "拒絕", "desktop" to "桌面", "destinationFolder" to "目標資料夾",
        "destinationFolderPath" to "目標資料夾路徑", "details" to "詳細資訊", "deviceAppearsNote" to "裝置回應後會出現在列表中。",
        "deviceInfo" to "裝置資訊", "deviceModel" to "裝置型號", "deviceModelHint" to "裝置型號（留空 = 自動）",
        "deviceName" to "裝置名稱", "deviceNameAlias" to "裝置名稱（別名）", "deviceType" to "裝置類型",
        "discard" to "放棄", "discoveryTimeout" to "發現超時（秒）",
        "dismiss" to "關閉", "done" to "完成",
        "doneCount" to "已完成 · %s", "downloadApi" to "下載接口（API）", "editText" to "編輯文本",
        "encryptionHttps" to "加密（HTTPS）", "etaLabel" to "預計 %s",
        "failed" to "失敗", "favorite" to "收藏", "favoriteDevices" to "收藏的裝置",
        "favorites" to "收藏", "filesProgress" to "%s/%s 個檔案", "filter" to "篩選",
        "fingerprint" to "指紋", "folderEmpty" to "此資料夾為空。", "folderItems" to "資料夾 · %s 項",
        "folderNoFiles" to "此資料夾沒有可傳送的檔案。", "general" to "通用", "grant" to "授予",
        "groupNamePasswordBand" to "群組名稱、密碼和頻段", "hideSystem" to "隱藏系統裝置", "history" to "歷史",
        "historyLabel" to "歷史記錄", "home" to "主頁", "hotspot" to "熱點",
        "hotspotAssignedNote" to "名稱和密碼由 Android 分配，連線卡片會顯示實際生效的那一組。", "hotspotGroupSubtitle" to "熱點的名稱、密碼和頻段", "hotspotIsOn" to "熱點已開啟",
        "hotspotSettings" to "熱點設定", "httpsNote" to "自簽名證書，通過指紋校驗", "identityAnnouncedNote" to "伺服器啟動時會廣播名稱、型號和類型",
        "installPackage" to "安裝此安裝包", "ipAddressHint" to "IP 地址（可選 IP:連接埠）",
        "itemsCount" to "%s 項", "joinNetwork" to "加入“%s”", "language" to "語言",
        "lastSeen" to "最近可見", "linkSharing" to "連結共享",
        "loading" to "載入中…", "locationOffNote" to "定位已關閉——Android 會在定位關閉時隱藏附近網絡，並可能阻止 Wi-Fi 直連。", "materialYou" to "Material You",
        "mediaAccessNeeded" to "需要媒體訪問權限", "message" to "消息", "messageFrom" to "來自 %s 的消息",
        "minimizeToTray" to "最小化到托盤", "model" to "型號", "moreSendOptions" to "更多傳送選項",
        "multicastGroupLabel" to "組播組（留空 = 224.0.0.167）", "musicCount" to "音樂（%s）", "myAppsCount" to "我的應用程式（%s）",
        "nearbyDevices" to "附近的裝置", "nearbyNetworks" to "附近的網絡", "network" to "網絡",
        "networkName" to "網絡：%s", "networks" to "網絡", "noFilesSharedYet" to "尚未共享任何檔案。",
        "nothingHereYet" to "這裏還沒有內容。", "nothingTransferring" to "當前沒有正在傳輸的任務。", "nothingYetFinished" to "暫無內容——已完成的傳輸會顯示在這裏。",
        "ok" to "確定", "on" to "開啟", "onlyForThisFolder" to "僅限此資料夾",
        "open" to "開啟", "openFile" to "開啟檔案", "openReleasesPage" to "開啟發布頁面",
        "otherDevicesCanFind" to "其他裝置可以發現你並向你傳送檔案", "password" to "密碼",
        "passwordHint" to "密碼（留空 = 無 / 使用系統設定）", "passwordValue" to "密碼：%s", "paste" to "粘貼",
        "pasteFromClipboard" to "從剪貼簿粘貼", "pause" to "暫停", "pausedChunkedNote" to "已暫停——分塊檔案會從停止處繼續。",
        "photosVideosGalleryNote" to "照片和影片將儲存到 Pictures / Movies", "pickDeviceFirst" to "請先選擇一台裝置", "pickFilesSystemPicker" to "使用系統選擇器選擇檔案",
        "pickFilesToSend" to "選擇要傳送的檔案", "pin" to "PIN 碼", "pinHint" to "PIN 碼（留空 = 無 PIN）",
        "playInSystemPlayer" to "在系統播放器中播放", "port" to "連接埠", "preview" to "預覽",
        "queued" to "排隊中", "quickSave" to "自動儲存", "quickSaveNote" to "跳過接受提示——對所有裝置，或僅對收藏裝置。",
        "quickShareTile" to "快速共享磁貼", "quickTileNote" to "在快捷設定面板編輯器中新增 LSEx 磁貼，一鍵發起共享。",
        "readyToSend" to "準備傳送", "receive" to "接收", "receiveQueueOrder" to "接收隊列順序",
        "receiveViaLink" to "通過連結接收", "receivingLabel" to "正在接收", "recheck" to "重新檢查",
        "removeFavorite" to "取消收藏", "removeFromHistory" to "從歷史記錄中移除", "rename" to "重命名",
        "renameEdit" to "重命名 / 編輯", "renameFile" to "重命名檔案", "reorder" to "重新排序",
        "requirePin" to "要求 PIN 碼", "restart" to "重啟", "restartServerToApply" to "重啟伺服器以應用程式更改",
        "resume" to "繼續", "resumeTo" to "繼續 · %s 到 %s", "retry" to "重試",
        "retryAutomatically" to "自動重試", "retryThisFile" to "重試此檔案", "retryWithPin" to "使用 PIN 碼重試",
        "reverseOrder" to "倒序", "save" to "儲存", "saveAdvancedNetwork" to "儲存高級網絡設定",
        "saveDestination" to "儲存目標位置", "saveModel" to "儲存型號", "saveName" to "儲存名稱",
        "savePortAndPin" to "儲存連接埠和 PIN", "saveToGallery" to "儲存到相冊", "saveToHistory" to "儲存到歷史記錄",
        "saveWindowPlacement" to "儲存窗口位置", "savedCount" to "已儲存 %s 個", "scanAgain" to "重新掃描",
        "scanCode" to "掃描二維碼", "scanCodeToJoin" to "掃描二維碼加入網絡", "scanForNetworks" to "掃描網絡",
        "searchAgain" to "重新搜尋", "searchApps" to "搜尋應用程式", "searchMusic" to "搜尋音樂",
        "searchThisFolder" to "在此資料夾中搜尋", "searching" to "正在搜尋裝置…", "secured" to "已加密",
        "selected" to "已選中", "selection" to "選取項目", "send" to "傳送",
        "sendLabel" to "傳送", "sendText" to "傳送文本", "sendToMultiple" to "傳送到多台裝置",
        "sendViaLink" to "通過連結傳送", "sending" to "正在傳送", "sendingTo" to "正在傳送給 %s",
        "serveFilesNote" to "向此網絡中的任意瀏覽器提供檔案——對方無需安裝應用程式。", "server" to "伺服器", "serviceReady" to "已就緒，可在此網絡收發檔案",
        "serviceRunning" to "LSEx 正在運行", "settings" to "設定", "setupConnection" to "配置你的連接",
        "share" to "共享", "shareAppSubtitle" to "連結、藍牙或發佈頁面",
        "shareLsex" to "共享 LSEx", "shareViaBluetooth" to "通過藍牙共享", "shareViaLink" to "通過連結共享",
        "shareViaLinkAutoAcceptNote" to "通過連結的上傳會跳過接受提示", "shareViaLinkWebNote" to "連結共享網頁及上傳", "showHiddenFilesLabel" to "顯示隱藏檔案",
        "skipPromptWebUploads" to "跳過網頁上傳檔案的提示", "someFilesNeedAttention" to "部分檔案需要處理——點擊查看",
        "sort" to "排序", "stageForResending" to "準備重新傳送",
        "startHotspot" to "開啟熱點", "startWifiDirect" to "開啟 Wi-Fi 直連",
        "startupPage" to "啟動頁面", "startupPageNote" to "應用程式啟動時開啟的標籤頁", "stop" to "停止",
        "stopHotspot" to "關閉熱點", "stopWifiDirect" to "關閉 Wi-Fi 直連", "storage" to "儲存",

        "textTo" to "傳送文本給 %s", "thisDevice" to "本裝置", "toDevice" to "傳送給 %s",
        "totalFrom" to "共 %s · 來自 %s", "tourHint" to "滑動顯示操作 · 雙擊移除", "transfer" to "傳輸",
        "transferring" to "正在傳輸", "transfers" to "傳輸", "troubleshoot" to "疑難排解",
        "troubleshootDiscovery" to "排查裝置發現問題", "turnOn" to "開啟", "turnOnWebSharing" to "開啟網頁共享",
        "turnWebSharingOff" to "關閉網頁共享", "type" to "類型", "unfavorite" to "取消收藏",
        "unknownDevice" to "未知裝置", "useDownloads" to "使用下載資料夾", "verifyChecksums" to "校驗校驗和",
        "verifyChecksumsNote" to "拒絕 SHA-256 不匹配的檔案", "wallpaperColorsNote" to "品牌主題的壁紙取色", "wantsToDownloadFiles" to "%s · %s 想要下載你通過連結共享的檔案。",
        "wantsToSend" to "%s 想要傳送", "wifiDirect" to "Wi-Fi 直連", "wifiDirectGroupOn" to "Wi-Fi 直連群組已開啟",
        "wifiDirectSettings" to "Wi-Fi 直連設定", "writeMessage" to "輸入消息", "yourDevice" to "你的裝置",
        "cancelled" to "已取消", "completed" to "已完成", "filesSummary" to "%s 個檔案 · %s",
        "remove" to "移除", "resumable" to "可續傳",
        "sentFilesSummary" to "已傳送 · %s 個檔案 · %s",
        "sentProgress" to "已傳送 %s/%s", "sentProgressFailed" to "已傳送 %s/%s · %s 失敗",
        "transferComplete" to "傳輸完成", "waiting" to "等待中", "waitingToSend" to "%s 個等待傳送",
        "scannerInvalidCode" to "這不是 Wi-Fi 或連結二維碼",
        "noIp" to "無 IP",
        "portChip" to "連接埠 %s",
        "protocolChip" to "協定 %s",
        "deviceFallback" to "裝置",
        "themeSystem" to "跟隨系統",
        "themeLight" to "淺色",
        "themeDark" to "深色",
        "languageSystem" to "跟隨系統",
        "deviceTypeAuto" to "自動",
        "deviceTypeMobile" to "手機",
        "deviceTypeWeb" to "網頁",
        "deviceTypeHeadless" to "無介面",
        "orderSmallest" to "最小檔案優先",
        "orderArrival" to "按到達順序",
        "orderLargest" to "最大檔案優先",
        "orderName" to "按名稱",
    )),
    "zh-TW" to UiStrings(mapOf(
        "accept" to "接受", "active" to "進行中", "add" to "新增",
        "addDeviceByIp" to "按 IP 新增裝置", "addFiles" to "新增檔案", "addIpAddress" to "新增 IP 地址",
        "addText" to "新增", "address" to "地址",
        "advancedSettings" to "高級設定", "alwaysOnTop" to "窗口置頂", "animations" to "動畫",
        "anyoneCanOffer" to "網路中的任何人都可以提供檔案", "appearance" to "外觀", "autoAcceptWebUploads" to "自動接受網頁上傳",
        "autoFinish" to "自動完成", "autoFinishNote" to "傳輸結束後關閉接收進度", "autoRetryNote" to "失敗的傳送會自動退避並重試",
        "back" to "返回", "band" to "頻段", "browseEllipsis" to "瀏覽…",
        "browseStorage" to "瀏覽你的儲存", "browserDownloadRequest" to "瀏覽器下載請求", "browsersCanOpen" to "網路中的瀏覽器可以開啟：",
        "bulletKeepAwake" to "• 讓另一臺裝置保持 LocalSend 開啟並處於喚醒狀態，然後點擊刷新按鈕。", "bulletSameWifi" to "• 兩臺裝置必須處於同一 Wi-Fi / 局域網（不能是訪客網路）。", "bulletVpn" to "• 關閉 VPN 和路由器上的“AP 隔離”——它們會阻止本地發現。",
        "cancel" to "取消", "cancelSend" to "取消傳送", "cancelThisSend" to "取消本次傳送",
        "changeAvatar" to "更換頭像", "chooseFiles" to "選擇檔案", "chooseFolder" to "選擇資料夾",
        "chooseYourAvatar" to "選擇你的頭像", "chunkedNote" to "LSEx 裝置之間以 1 MiB 分塊傳輸，支援斷點續傳", "chunkedTransfers" to "分塊傳輸",
        "clear" to "清除", "clearHistoryText" to "歷史記錄中的所有條目都將被移除。檔案本身仍保留在原處。", "clearHistoryTitle" to "清除歷史記錄？",
        "clearSelectionText" to "所有暫存的檔案和文本都將從已選內容中移除。", "clearSelectionTitle" to "清空已選內容？", "clearWebShareText" to "在你選擇新檔案之前，網頁將沒有可提供的檔案。",
        "clearWebShareTitle" to "停止共享這些檔案？", "close" to "關閉", "colorScheme" to "配色方案",
        "connect" to "連線", "connectLabel" to "連線",
        "connected" to "已連線", "connection" to "連線", "copied" to "已複製",
        "copy" to "複製", "copyDownloadLink" to "複製下載連結",
        "copyText" to "複製文本", "createChecksums" to "創建校驗和", "createChecksumsNote" to "為每個傳送的檔案生成 SHA-256（大檔案較慢）",
        "decline" to "拒絕", "desktop" to "桌面", "destinationFolder" to "目標資料夾",
        "destinationFolderPath" to "目標資料夾路徑", "details" to "詳細資訊", "deviceAppearsNote" to "裝置回應後會出現在列表中。",
        "deviceInfo" to "裝置資訊", "deviceModel" to "裝置型號", "deviceModelHint" to "裝置型號（留空 = 自動）",
        "deviceName" to "裝置名稱", "deviceNameAlias" to "裝置名稱（別名）", "deviceType" to "裝置類型",
        "discard" to "放棄", "discoveryTimeout" to "發現超時（秒）",
        "dismiss" to "關閉", "done" to "完成",
        "doneCount" to "已完成 · %s", "downloadApi" to "下載接口（API）", "editText" to "編輯文本",
        "encryptionHttps" to "加密（HTTPS）", "etaLabel" to "預計 %s",
        "failed" to "失敗", "favorite" to "收藏", "favoriteDevices" to "收藏的裝置",
        "favorites" to "收藏", "filesProgress" to "%s/%s 個檔案", "filter" to "篩選",
        "fingerprint" to "指紋", "folderEmpty" to "此資料夾為空。", "folderItems" to "資料夾 · %s 項",
        "folderNoFiles" to "此資料夾沒有可傳送的檔案。", "general" to "通用", "grant" to "授予",
        "groupNamePasswordBand" to "群組名稱、密碼和頻段", "hideSystem" to "隱藏系統裝置", "history" to "歷史",
        "historyLabel" to "歷史記錄", "home" to "主頁", "hotspot" to "熱點",
        "hotspotAssignedNote" to "名稱和密碼由 Android 分配，連線卡片會顯示實際生效的那一組。", "hotspotGroupSubtitle" to "熱點的名稱、密碼和頻段", "hotspotIsOn" to "熱點已開啟",
        "hotspotSettings" to "熱點設定", "httpsNote" to "自簽名證書，通過指紋校驗", "identityAnnouncedNote" to "伺服器啟動時會廣播名稱、型號和類型",
        "installPackage" to "安裝此安裝包", "ipAddressHint" to "IP 地址（可選 IP:連線埠）",
        "itemsCount" to "%s 項", "joinNetwork" to "加入“%s”", "language" to "語言",
        "lastSeen" to "最近可見", "linkSharing" to "連結共享",
        "loading" to "載入中…", "locationOffNote" to "定位已關閉——Android 會隱藏附近網路，並可能阻止 Wi-Fi 直連。", "materialYou" to "Material You",
        "mediaAccessNeeded" to "需要媒體訪問權限", "message" to "消息", "messageFrom" to "來自 %s 的消息",
        "minimizeToTray" to "最小化到托盤", "model" to "型號", "moreSendOptions" to "更多傳送選項",
        "multicastGroupLabel" to "組播組（留空 = 224.0.0.167）", "musicCount" to "音樂（%s）", "myAppsCount" to "我的應用程式（%s）",
        "nearbyDevices" to "附近的裝置", "nearbyNetworks" to "附近的網路", "network" to "網路",
        "networkName" to "網路：%s", "networks" to "網路", "noFilesSharedYet" to "尚未共享任何檔案。",
        "nothingHereYet" to "這裡還沒有內容。", "nothingTransferring" to "當前沒有正在傳輸的任務。", "nothingYetFinished" to "暫無內容——已完成的傳輸會顯示在這裡。",
        "ok" to "確定", "on" to "開啟", "onlyForThisFolder" to "僅限此資料夾",
        "open" to "開啟", "openFile" to "開啟檔案", "openReleasesPage" to "開啟發布頁面",
        "otherDevicesCanFind" to "其他裝置可以發現你並向你傳送檔案", "password" to "密碼",
        "passwordHint" to "密碼（留空 = 無 / 使用系統設定）", "passwordValue" to "密碼：%s", "paste" to "粘貼",
        "pasteFromClipboard" to "從剪貼簿粘貼", "pause" to "暫停", "pausedChunkedNote" to "已暫停——分塊檔案會從停止處繼續。",
        "photosVideosGalleryNote" to "照片和影片將儲存到 Pictures / Movies", "pickDeviceFirst" to "請先選擇一臺裝置", "pickFilesSystemPicker" to "使用系統選擇器選擇檔案",
        "pickFilesToSend" to "選擇要傳送的檔案", "pin" to "PIN 碼", "pinHint" to "PIN 碼（留空 = 無 PIN）",
        "playInSystemPlayer" to "在系統播放器中播放", "port" to "連線埠", "preview" to "預覽",
        "queued" to "排隊中", "quickSave" to "自動儲存", "quickSaveNote" to "跳過接受提示——對所有裝置，或僅對收藏裝置。",
        "quickShareTile" to "快速共享磁貼", "quickTileNote" to "在快捷設定面板編輯器中新增 LSEx 磁貼，一鍵發起共享。",
        "readyToSend" to "準備傳送", "receive" to "接收", "receiveQueueOrder" to "接收隊列順序",
        "receiveViaLink" to "通過連結接收", "receivingLabel" to "正在接收", "recheck" to "重新檢查",
        "removeFavorite" to "取消收藏", "removeFromHistory" to "從歷史記錄中移除", "rename" to "重命名",
        "renameEdit" to "重命名 / 編輯", "renameFile" to "重命名檔案", "reorder" to "重新排序",
        "requirePin" to "要求 PIN 碼", "restart" to "重啟", "restartServerToApply" to "重啟伺服器以應用程式更改",
        "resume" to "繼續", "resumeTo" to "繼續 · %s 到 %s", "retry" to "重試",
        "retryAutomatically" to "自動重試", "retryThisFile" to "重試此檔案", "retryWithPin" to "使用 PIN 碼重試",
        "reverseOrder" to "倒序", "save" to "儲存", "saveAdvancedNetwork" to "儲存高級網路設定",
        "saveDestination" to "儲存目標位置", "saveModel" to "儲存型號", "saveName" to "儲存名稱",
        "savePortAndPin" to "儲存連線埠和 PIN", "saveToGallery" to "儲存到相冊", "saveToHistory" to "儲存到歷史記錄",
        "saveWindowPlacement" to "儲存窗口位置", "savedCount" to "已儲存 %s 個", "scanAgain" to "重新掃描",
        "scanCode" to "掃描二維碼", "scanCodeToJoin" to "掃描二維碼加入網路", "scanForNetworks" to "掃描網路",
        "searchAgain" to "重新搜尋", "searchApps" to "搜尋應用程式", "searchMusic" to "搜尋音樂",
        "searchThisFolder" to "在此資料夾中搜尋", "searching" to "正在搜尋裝置…", "secured" to "已加密",
        "selected" to "已選中", "selection" to "選取項目", "send" to "傳送",
        "sendLabel" to "傳送", "sendText" to "傳送文本", "sendToMultiple" to "傳送到多臺裝置",
        "sendViaLink" to "通過連結傳送", "sending" to "正在傳送", "sendingTo" to "正在傳送給 %s",
        "serveFilesNote" to "向此網路中的任意瀏覽器提供檔案——對方無需安裝應用程式。", "server" to "伺服器", "serviceReady" to "已就緒，可在此網路收發檔案",
        "serviceRunning" to "LSEx 正在運行", "settings" to "設定", "setupConnection" to "配置你的連線",
        "share" to "共享", "shareAppSubtitle" to "連結、藍牙或發佈頁面",
        "shareLsex" to "共享 LSEx", "shareViaBluetooth" to "通過藍牙共享", "shareViaLink" to "通過連結共享",
        "shareViaLinkAutoAcceptNote" to "通過連結的上傳會跳過接受提示", "shareViaLinkWebNote" to "連結共享網頁及上傳", "showHiddenFilesLabel" to "顯示隱藏檔案",
        "skipPromptWebUploads" to "跳過網頁上傳檔案的提示", "someFilesNeedAttention" to "部分檔案需要處理——點擊查看",
        "sort" to "排序", "stageForResending" to "準備重新傳送",
        "startHotspot" to "開啟熱點", "startWifiDirect" to "開啟 Wi-Fi 直連",
        "startupPage" to "啟動頁面", "startupPageNote" to "應用程式啟動時開啟的標籤頁", "stop" to "停止",
        "stopHotspot" to "關閉熱點", "stopWifiDirect" to "關閉 Wi-Fi 直連", "storage" to "儲存",

        "textTo" to "傳送文本給 %s", "thisDevice" to "本裝置", "toDevice" to "傳送給 %s",
        "totalFrom" to "共 %s · 來自 %s", "tourHint" to "滑動顯示操作 · 雙擊移除", "transfer" to "傳輸",
        "transferring" to "正在傳輸", "transfers" to "傳輸", "troubleshoot" to "疑難排解",
        "troubleshootDiscovery" to "排查裝置發現問題", "turnOn" to "開啟", "turnOnWebSharing" to "開啟網頁共享",
        "turnWebSharingOff" to "關閉網頁共享", "type" to "類型", "unfavorite" to "取消收藏",
        "unknownDevice" to "未知裝置", "useDownloads" to "使用下載資料夾", "verifyChecksums" to "校驗校驗和",
        "verifyChecksumsNote" to "拒絕 SHA-256 不匹配的檔案", "wallpaperColorsNote" to "品牌主題的壁紙取色", "wantsToDownloadFiles" to "%s · %s 想要下載你通過連結共享的檔案。",
        "wantsToSend" to "%s 想要傳送", "wifiDirect" to "Wi-Fi 直連", "wifiDirectGroupOn" to "Wi-Fi 直連群組已開啟",
        "wifiDirectSettings" to "Wi-Fi 直連設定", "writeMessage" to "輸入消息", "yourDevice" to "你的裝置",
        "inputTab" to "輸入",
        "inputFromWeb" to "輸入到電腦",
        "inputPlaceholder" to "在此輸入或語音聽寫…",
        "inputSend" to "輸入到電腦",
        "inputSending" to "傳送中…",
        "inputFailed" to "無法輸入到電腦",
        "inputClear" to "清除文字",
        "inputPrev" to "上一則",
        "inputNext" to "下一則",
        "inputCharCount" to "%s 字",
        "inputProbing" to "正在連線…",
        "inputServer" to "input-from-web 伺服器",
        "inputServerNone" to "未設定",
        "inputServerAddress" to "伺服器位址",
        "inputServerAddressHint" to "http://192.168.1.5:5123 —— 或貼上程式印出的連結",
        "inputServerToken" to "安全令牌",
        "inputServerTokenHint" to "可留空；貼上完整連結會自動填入",
        "inputServerPasteNote" to "貼上 input-from-web 印出的完整連結，會自動拆出位址和令牌。",
        "inputServerSave" to "儲存並連線",
        "inputServerSetupTitle" to "連線 input-from-web",
        "inputServerSetupNote" to "1. 在電腦上執行 input-from-web。\n2. 掃描終端機裡的二維碼，或貼上它印出的連結。\n3. 手機與電腦在同一個 Wi-Fi。",
        "inputScanQr" to "掃描電腦上的二維碼",
        "inputScanInvalid" to "這個二維碼不是 input-from-web 的位址",
        "inputServerConnect" to "設定伺服器",
        "inputServerEdit" to "位址與令牌",
        "inputServerUnreachable" to "無法連線 input-from-web——確認電腦上的程式正在執行且在同一網路",
        "inputServerTokenRejected" to "input-from-web 拒絕了令牌——請檢查位址和令牌",
        "inputSettings" to "輸入設定",
        "inputSettingsFailed" to "讀取 input-from-web 的設定失敗",
        "inputMethod" to "輸入方式",
        "inputMethodType" to "逐字鍵入",
        "inputMethodClipboard" to "剪貼簿",
        "inputAutoPaste" to "自動貼上",
        "inputPasteKey" to "貼上快速鍵",
        "inputAutoEnter" to "自動按 Enter",
        "inputVoiceSend" to "說「傳送」時自動傳送",
        "inputSettingsRemoteNote" to "設定保存在電腦端，與網頁共用同一份。",
        "cancelled" to "已取消", "completed" to "已完成", "filesSummary" to "%s 個檔案 · %s",
        "remove" to "移除", "resumable" to "可續傳",
        "sentFilesSummary" to "已傳送 · %s 個檔案 · %s",
        "sentProgress" to "已傳送 %s/%s", "sentProgressFailed" to "已傳送 %s/%s · %s 失敗",
        "transferComplete" to "傳輸完成", "waiting" to "等待中", "waitingToSend" to "%s 個等待傳送",
        "scannerInvalidCode" to "這不是 Wi-Fi 或連結二維碼",
        "noIp" to "無 IP",
        "portChip" to "連接埠 %s",
        "protocolChip" to "協定 %s",
        "deviceFallback" to "裝置",
        "themeSystem" to "跟隨系統",
        "themeLight" to "淺色",
        "themeDark" to "深色",
        "languageSystem" to "跟隨系統",
        "deviceTypeAuto" to "自動",
        "deviceTypeMobile" to "手機",
        "deviceTypeWeb" to "網頁",
        "deviceTypeHeadless" to "無介面",
        "orderSmallest" to "最小檔案優先",
        "orderArrival" to "按到達順序",
        "orderLargest" to "最大檔案優先",
        "orderName" to "按名稱",
    )),
)

/** Language picker entries: code → the language's own name for itself. */
internal val UiLanguageOptions: List<Pair<String, String>> = listOf(
    "ar" to "العربية",
    "az" to "Azərbaycan",
    "be" to "Беларуская",
    "bg" to "Български",
    "bn" to "বাংলা",
    "ca" to "Català",
    "cs" to "Čeština",
    "da" to "Dansk",
    "de" to "Deutsch",
    "el" to "Ελληνικά",
    "en" to "English",
    "es" to "Español",
    "et" to "Eesti",
    "eu" to "Euskara",
    "fa" to "فارسی",
    "fi" to "Suomi",
    "fil" to "Filipino",
    "fr" to "Français",
    "ga" to "Gaeilge",
    "gl" to "Galego",
    "gu" to "ગુજરાતી",
    "he" to "עברית",
    "hi" to "हिन्दी",
    "hu" to "Magyar",
    "hy" to "Հայերեն",
    "id" to "Bahasa Indonesia",
    "it" to "Italiano",
    "ja" to "日本語",
    "km" to "ខ្មែរ",
    "ko" to "한국어",
    "ky" to "Кыргызча",
    "lo" to "ລາວ",
    "ml" to "മലയാളം",
    "mn" to "Монгол",
    "ms" to "Bahasa Melayu",
    "ne" to "नेपाली",
    "nl" to "Nederlands",
    "pl" to "Polski",
    "pt-BR" to "Português (Brasil)",
    "pt-PT" to "Português (Portugal)",
    "ro" to "Română",
    "ru" to "Русский",
    "si" to "සිංහල",
    "sk" to "Slovenčina",
    "sl" to "Slovenščina",
    "sr" to "Српски",
    "sr-Cyrl" to "Српски (ћирилица)",
    "sv" to "Svenska",
    "ta" to "தமிழ்",
    "th" to "ไทย",
    "tr" to "Türkçe",
    "uk" to "Українська",
    "ur" to "اردو",
    "uz" to "O'zbek",
    "vi" to "Tiếng Việt",
    "zh-CN" to "简体中文",
    "zh-HK" to "繁體中文（香港）",
    "zh-TW" to "繁體中文（台灣）",
)

/**
 * Resolves a settings language value (or the system language for
 * "system") to a string table: exact code, then the base language with
 * a sensible regional default, then English.
 */
internal fun uiStringsFor(language: String): UiStrings {
    val code = if (language == "system" || language.isEmpty()) {
        systemLanguageCode()
    } else {
        language
    }
    UiStringsByCode[code]?.let { return it }
    val base = code.substringBefore('-').substringBefore('_')
    UiStringsByCode[base]?.let { return it }
    return when (base) {
        "pt" -> UiStringsByCode.getValue("pt-BR")
        "zh" -> UiStringsByCode.getValue("zh-CN")
        else -> EnStrings
    }
}

internal val LocalStrings = staticCompositionLocalOf { EnStrings }

internal fun stringsFor(language: String): UiStrings = uiStringsFor(language)

/** Fill %s placeholders in order (Kotlin-common replacement for format). */
internal fun String.fill(vararg args: Any): String {
    var out = this
    for (arg in args) out = out.replaceFirst("%s", arg.toString())
    return out
}

/** Notification strings for the Android service layer (public bridge). */
public data class NotifStrings(
    val channelName: String,
    val receiving: String,
    val sending: String,
    val sendingTo: String,
    val transferring: String,
    val pause: String,
    val resume: String,
    val serviceTitle: String,
    val serviceText: String,
    val stop: String,
)

public fun notifStringsFor(language: String): NotifStrings {
    val s = stringsFor(language)
    return NotifStrings(
        channelName = s.transfers,
        receiving = s.receivingLabel,
        sending = s.sending,
        sendingTo = s.sendingTo,
        transferring = s.transferring,
        pause = s.pause,
        resume = s.resume,
        serviceTitle = s.serviceRunning,
        serviceText = s.serviceReady,
        stop = s.stop,
    )
}
