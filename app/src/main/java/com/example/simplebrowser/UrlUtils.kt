package com.example.simplebrowser

import android.net.Uri

object UrlUtils {
    const val HOME = "https://duckduckgo.com"
    private const val SEARCH = "https://duckduckgo.com/?q="

    /** Ubah input pengguna menjadi URL: alamat web atau pencarian. */
    fun toUrl(raw: String): String {
        val t = raw.trim()
        if (t.isEmpty()) return HOME
        if (t.startsWith("https://", true) || t.startsWith("http://", true)) return t
        if (!t.contains(' ') && t.contains('.')) return "https://$t"
        return SEARCH + Uri.encode(t)
    }
}
