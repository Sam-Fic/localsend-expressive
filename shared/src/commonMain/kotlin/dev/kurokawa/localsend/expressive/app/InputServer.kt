package dev.kurokawa.localsend.expressive.app

/** Normalised address of the PC's input-from-web server. */
data class InputServerTarget(
    /** Base URL, e.g. `http://192.168.1.5:5123`; empty when nothing was entered. */
    val url: String,
    /** Security token (from the field, or from a pasted link's `?token=`). */
    val token: String,
)

/**
 * Wordings the user is likely to paste into the address field:
 * - `192.168.1.5:5123`
 * - `http://192.168.1.5:5123`
 * - `http://192.168.1.5:5123/?token=abc` (the URL input-from-web prints / encodes in its QR)
 *
 * Everything is folded into a base URL (scheme + host[:port], port defaults
 * to 5123) plus the token, so the client only ever deals with one shape.
 */
fun parseInputServer(rawUrl: String, rawToken: String): InputServerTarget {
    var url = rawUrl.trim()
    var token = rawToken.trim()
    val queryStart = url.indexOfFirst { it == '?' || it == '#' }
    if (queryStart >= 0) {
        val query = url.substring(queryStart + 1)
        url = url.substring(0, queryStart)
        query.split('&').forEach { part ->
            val eq = part.indexOf('=')
            if (eq > 0 && part.substring(0, eq) == "token") {
                val value = part.substring(eq + 1)
                if (value.isNotEmpty()) token = value
            }
        }
    }
    url = url.trimEnd('/')
    if (url.isEmpty()) return InputServerTarget(url = "", token = token)
    if (!url.contains("://")) url = "http://$url"
    val schemeEnd = url.indexOf("://")
    val scheme = url.substring(0, schemeEnd)
    val rest = url.substring(schemeEnd + 3)
    val slash = rest.indexOf('/')
    val authority = if (slash >= 0) rest.substring(0, slash) else rest
    val pathPart = if (slash >= 0) rest.substring(slash) else ""
    val hasPort = if (authority.startsWith("[")) {
        authority.contains("]:")
    } else {
        authority.contains(':')
    }
    val fixedAuthority = if (authority.isEmpty() || hasPort) authority else "$authority:5123"
    return InputServerTarget(url = "$scheme://$fixedAuthority$pathPart", token = token)
}
