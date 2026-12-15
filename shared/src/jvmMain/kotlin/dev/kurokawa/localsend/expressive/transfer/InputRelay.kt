package dev.kurokawa.localsend.expressive.transfer

import dev.kurokawa.localsend.expressive.app.AppSettings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.File
import java.net.HttpURLConnection
import java.net.Inet4Address
import java.net.NetworkInterface
import java.net.URL
import java.net.URLEncoder

/**
 * Desktop relay to the local `input-from-web` server.
 *
 * LSEx does not inject keystrokes itself: the phone sends text through the
 * LSEx extension routes ([dev.kurokawa.localsend.expressive.protocol.
 * ProtocolConstants.PATH_LSEX_INPUT_SEND]) and this class hands it to the
 * user's existing input-from-web Flask app, which owns the platform
 * injectors and all of its settings (method, auto-paste, auto-Enter).
 *
 * Plain [HttpURLConnection] on purpose: this file lives in `jvmMain`, which
 * is compiled for Android too, where `java.net.http` does not exist.
 */
class InputRelay(private val settings: () -> AppSettings) {

    /** What the desktop settings page can pre-fill from input-from-web's config. */
    data class Suggestion(
        val url: String,
        val token: String,
        /** False = input-from-web ran without --permanent-link, so no stable token exists. */
        val hasPermanentToken: Boolean,
    )

    /** Whether input-from-web answers right now (its /ping, no token needed). */
    suspend fun ping(): Boolean = withContext(Dispatchers.IO) {
        request("GET", "/ping", null, PING_TIMEOUT_MS)?.first == HttpURLConnection.HTTP_OK
    }

    /** The upstream /settings JSON, or null when it cannot be reached. */
    suspend fun getSettingsRaw(): String? = withContext(Dispatchers.IO) {
        val response = request("GET", "/settings", null) ?: return@withContext null
        if (response.first == HttpURLConnection.HTTP_OK) response.second else null
    }

    suspend fun postSettingsRaw(body: String): Pair<Int, String> = withContext(Dispatchers.IO) {
        request("POST", "/settings", body) ?: (0 to "")
    }

    suspend fun sendRaw(body: String): Pair<Int, String> = withContext(Dispatchers.IO) {
        request("POST", "/send", body) ?: (0 to "")
    }

    /** Status code + body, or null when the relay is misconfigured/unreachable. */
    private fun request(
        method: String,
        path: String,
        body: String?,
        timeoutMs: Int = TIMEOUT_MS,
    ): Pair<Int, String>? {
        val base = resolveBase() ?: return null
        val token = settings().inputRelayToken.trim()
        val query = if (token.isEmpty()) {
            ""
        } else {
            // String charset overload on purpose: the Charset one is API 33+
            // on Android and this source set ships there too.
            "?token=" + URLEncoder.encode(token, "UTF-8")
        }
        return runCatching {
            val connection = URL(base + path + query).openConnection() as HttpURLConnection
            try {
                connection.requestMethod = method
                connection.connectTimeout = timeoutMs
                connection.readTimeout = timeoutMs
                if (body != null) {
                    connection.doOutput = true
                    connection.setRequestProperty("Content-Type", "application/json")
                    connection.outputStream.use { it.write(body.toByteArray(Charsets.UTF_8)) }
                }
                val status = connection.responseCode
                val stream = if (status in 200..299) connection.inputStream else connection.errorStream
                val text = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
                status to text
            } finally {
                connection.disconnect()
            }
        }.getOrNull()
    }

    /**
     * The configured URL, or — when it is blank or points at loopback —
     * this machine's LAN address. input-from-web binds to its `get_lan_ip()`
     * and never answers on 127.0.0.1, so the old "localhost by default"
     * assumption would silently fail on every desktop.
     */
    private fun resolveBase(): String? {
        val configured = settings().inputRelayUrl.trim().trimEnd('/')
        if (configured.startsWith("http://") || configured.startsWith("https://")) {
            val host = runCatching { URL(configured).host }.getOrNull()
            val loopback = host == null || host == "127.0.0.1" ||
                host == "localhost" || host == "::1"
            if (!loopback) return configured
            val port = runCatching { URL(configured).port }.getOrNull()?.takeIf { it > 0 } ?: 5123
            return lanIpAddress()?.let { "http://$it:$port" } ?: configured
        }
        return lanIpAddress()?.let { "http://$it:5123" }
    }

    companion object {
        private const val TIMEOUT_MS = 5_000
        private const val PING_TIMEOUT_MS = 1_500

        /** This machine's site-local IPv4, matching what input-from-web binds to. */
        private fun lanIpAddress(): String? = runCatching {
            NetworkInterface.getNetworkInterfaces()?.toList().orEmpty()
                .filter { it.isUp && !it.isLoopback && !it.isVirtual }
                .flatMap { it.inetAddresses.toList() }
                .firstOrNull { it is Inet4Address && it.isSiteLocalAddress }
                ?.hostAddress
        }.getOrNull()

        /**
         * Reads input-from-web's own config (`~/.input-from-web-conf.json`)
         * so the settings page can fill in the port and the permanent token
         * without the user copying them by hand. Null when the file does not
         * exist (input-from-web never ran on this machine).
         */
        fun readConfigFromDisk(): Suggestion? = runCatching {
            val home = System.getProperty("user.home") ?: return@runCatching null
            val file = File(home, ".input-from-web-conf.json")
            if (!file.isFile) return@runCatching null
            val root = Json { ignoreUnknownKeys = true }
                .parseToJsonElement(file.readText())
                .jsonObject
            val profiles = root["profiles"]?.jsonObject ?: return@runCatching null
            val defaultName = root["default_profile"]?.jsonPrimitive?.content
                ?: profiles.keys.firstOrNull()
                ?: return@runCatching null
            val profile = (profiles[defaultName] ?: profiles.values.firstOrNull())?.jsonObject
                ?: return@runCatching null
            val port = profile["port"]?.jsonPrimitive?.content?.toIntOrNull() ?: 5123
            val token = profile["permanent_token"]?.jsonPrimitive?.content.orEmpty()
            Suggestion(
                // input-from-web listens on the LAN address, not loopback.
                url = "http://${lanIpAddress() ?: "127.0.0.1"}:$port",
                token = token,
                hasPermanentToken = token.isNotEmpty(),
            )
        }.getOrNull()
    }
}
