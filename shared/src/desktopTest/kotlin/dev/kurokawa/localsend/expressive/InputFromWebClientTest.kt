package dev.kurokawa.localsend.expressive

import com.sun.net.httpserver.HttpExchange
import com.sun.net.httpserver.HttpServer
import dev.kurokawa.localsend.expressive.app.AppSettings
import dev.kurokawa.localsend.expressive.app.parseInputServer
import dev.kurokawa.localsend.expressive.transfer.InputFromWebClient
import kotlinx.coroutines.runBlocking
import java.net.InetSocketAddress
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/**
 * The phone's direct client against a stand-in for input-from-web: health
 * distinguishes token rejection from "not running", and /send carries the
 * token and the {"text": ...} body input-from-web expects.
 */
class InputFromWebClientTest {
    @Test
    fun parseAcceptsThePrintedLinkAndBareHostPort() {
        val fromLink = parseInputServer("http://192.168.1.5:5123/?token=abc", "")
        assertEquals("http://192.168.1.5:5123", fromLink.url)
        assertEquals("abc", fromLink.token)

        val bare = parseInputServer("192.168.1.5", "")
        assertEquals("http://192.168.1.5:5123", bare.url)
        assertEquals("", bare.token)

        val full = parseInputServer("http://192.168.1.5:8080/", "xyz")
        assertEquals("http://192.168.1.5:8080", full.url)
        assertEquals("xyz", full.token)
    }

    @Test
    fun healthSendAndSettingsAgainstStub() = runBlocking {
        val received = mutableListOf<String>()
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/ping") { it.respond(200, """{"ok":true}""") }
        server.createContext("/settings") { exchange ->
            if (!exchange.hasValidToken()) {
                exchange.respond(403, """{"error":"forbidden"}""")
                return@createContext
            }
            if (exchange.requestMethod == "POST") {
                val body = exchange.requestBody.readBytes().decodeToString()
                received += body
                exchange.respond(200, body)
            } else {
                exchange.respond(
                    200,
                    """{"method":"clipboard","auto_paste":true,"paste_key":"ctrl+v","auto_press_enter":false,"use_security_token":true,"voice_send_enabled":true}""",
                )
            }
        }
        server.createContext("/send") { exchange ->
            if (!exchange.hasValidToken()) {
                exchange.respond(403, """{"error":"forbidden"}""")
                return@createContext
            }
            received += exchange.requestBody.readBytes().decodeToString()
            exchange.respond(200, """{"ok":true}""")
        }
        server.start()
        val port = server.address.port
        try {
            val good = InputFromWebClient {
                AppSettings(inputServerUrl = "127.0.0.1:$port", inputServerToken = "abc")
            }
            assertEquals(InputFromWebClient.Health.Usable, good.health())

            val settings = good.getSettings()
            assertNotNull(settings)
            assertEquals("clipboard", settings.method)
            assertTrue(settings.autoPaste)

            val updated = good.updateSettings(settings.copy(autoPressEnter = true))
            assertNotNull(updated)
            assertTrue(updated.autoPressEnter)

            val outcome = good.send("你好")
            assertTrue(outcome.ok)

            val bad = InputFromWebClient {
                AppSettings(inputServerUrl = "127.0.0.1:$port", inputServerToken = "wrong")
            }
            assertEquals(InputFromWebClient.Health.TokenRejected, bad.health())
            assertEquals("token", bad.send("x").message)

            assertEquals("""{"text":"你好"}""", received.last { it.contains("你好") })
        } finally {
            server.stop(0)
        }
    }

    private fun HttpExchange.hasValidToken(): Boolean =
        requestURI.rawQuery == "token=abc"

    private fun HttpExchange.respond(code: Int, body: String) {
        val bytes = body.toByteArray(Charsets.UTF_8)
        responseHeaders.set("Content-Type", "application/json")
        sendResponseHeaders(code, bytes.size.toLong())
        responseBody.use { it.write(bytes) }
    }
}
