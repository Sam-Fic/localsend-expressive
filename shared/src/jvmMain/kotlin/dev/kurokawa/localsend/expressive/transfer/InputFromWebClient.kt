package dev.kurokawa.localsend.expressive.transfer

import dev.kurokawa.localsend.expressive.app.AppSettings
import dev.kurokawa.localsend.expressive.app.InputSendOutcome
import dev.kurokawa.localsend.expressive.app.parseInputServer
import dev.kurokawa.localsend.expressive.protocol.InputRemoteSettings
import dev.kurokawa.localsend.expressive.protocol.LocalSendJson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * Phone-side HTTP client for the PC's `input-from-web` Flask app.
 *
 * The PC runs nothing else: no LSEx server, no relay. The phone talks to
 * input-from-web directly (plain HTTP on the LAN, token in the query), and
 * input-from-web owns the keystroke injection and all of its settings
 * (method, auto-paste, auto-Enter, voice send).
 *
 * Plain [HttpURLConnection] on purpose: this file lives in `jvmMain`, which
 * is compiled for Android too, where `java.net.http` does not exist.
 */
class InputFromWebClient(private val settings: () -> AppSettings) {

    /** Whether text can actually be delivered right now. */
    enum class Health {
        /** input-from-web answers AND accepts the configured token. */
        Usable,
        /** Something answers on /ping, but /settings (and /send) return 403. */
        TokenRejected,
        /** Not configured, or nothing answers at the address. */
        Unreachable,
    }

    @Serializable
    private data class SendBody(val text: String)

    /**
     * Full usability probe: ping (token-free), then an authenticated
     * /settings read. A bare /ping is not enough — input-from-web runs with
     * a security token by default, so a stale token would look healthy and
     * every send would come back 403.
     */
    suspend fun health(): Health = withContext(Dispatchers.IO) {
        val ping = request("GET", "/ping", null, PING_TIMEOUT_MS)
            ?: return@withContext Health.Unreachable
        if (ping.first != HttpURLConnection.HTTP_OK) return@withContext Health.Unreachable
        val probe = request("GET", "/settings", null, HEALTH_TIMEOUT_MS)
            ?: return@withContext Health.Unreachable
        when (probe.first) {
            HttpURLConnection.HTTP_OK -> Health.Usable
            HttpURLConnection.HTTP_FORBIDDEN -> Health.TokenRejected
            else -> Health.Unreachable
        }
    }

    /** The upstream /settings; null when unreachable or refused. */
    suspend fun getSettings(): InputRemoteSettings? = withContext(Dispatchers.IO) {
        val response = request("GET", "/settings", null) ?: return@withContext null
        if (response.first != HttpURLConnection.HTTP_OK) return@withContext null
        decode(response.second)
    }

    /** Writes settings through to input-from-web; null when it failed. */
    suspend fun updateSettings(next: InputRemoteSettings): InputRemoteSettings? =
        withContext(Dispatchers.IO) {
            val body = LocalSendJson.encodeToString(InputRemoteSettings.serializer(), next)
            val response = request("POST", "/settings", body) ?: return@withContext null
            if (response.first != HttpURLConnection.HTTP_OK) return@withContext null
            // input-from-web echoes the applied settings alongside "ok"; if
            // it answers with something unexpected, the local copy is right.
            decode(response.second) ?: next
        }

    /** Sends [text] to be typed into the PC's focused window. */
    suspend fun send(text: String): InputSendOutcome = withContext(Dispatchers.IO) {
        val body = LocalSendJson.encodeToString(SendBody.serializer(), SendBody(text))
        val response = request("POST", "/send", body)
            ?: return@withContext InputSendOutcome(ok = false, message = "network")
        when (response.first) {
            HttpURLConnection.HTTP_OK -> InputSendOutcome(ok = true)
            HttpURLConnection.HTTP_FORBIDDEN, HttpURLConnection.HTTP_UNAUTHORIZED ->
                InputSendOutcome(ok = false, message = "token")
            else -> InputSendOutcome(ok = false, message = "upstream")
        }
    }

    private fun decode(raw: String): InputRemoteSettings? = runCatching {
        LocalSendJson.decodeFromString(InputRemoteSettings.serializer(), raw)
    }.getOrNull()

    /**
     * Status code + body, or null when the server could not be reached. An
     * HTTP error status (403, 500…) IS an answer and is returned as-is.
     */
    private fun request(
        method: String,
        path: String,
        body: String?,
        timeoutMs: Int = TIMEOUT_MS,
    ): Pair<Int, String>? {
        val target = parseInputServer(settings().inputServerUrl, settings().inputServerToken)
        if (target.url.isEmpty()) return null
        val query = if (target.token.isEmpty()) {
            ""
        } else {
            // String charset overload on purpose: the Charset one is API 33+
            // on Android and this source set ships there too.
            "?token=" + URLEncoder.encode(target.token, "UTF-8")
        }
        return runCatching {
            val connection =
                URL(target.url + path + query).openConnection() as HttpURLConnection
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
                val stream = if (status in 200..299) {
                    connection.inputStream
                } else {
                    connection.errorStream
                }
                val text = stream?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }.orEmpty()
                status to text
            } finally {
                connection.disconnect()
            }
        }.getOrNull()
    }

    companion object {
        private const val TIMEOUT_MS = 5_000
        private const val PING_TIMEOUT_MS = 1_500
        private const val HEALTH_TIMEOUT_MS = 2_000
    }
}
