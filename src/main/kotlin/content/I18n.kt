package com.javierdesant.content

enum class Lang(val code: String, val prefix: String) {
    EN("en", ""),
    ES("es", "/es");

    fun path(path: String): String = if (path == "/") prefix.ifEmpty { "/" } else prefix + path

    val other: Lang get() = if (this == EN) ES else EN
}

/** Bilingual text. */
data class T(val en: String, val es: String) {
    operator fun get(lang: Lang): String = if (lang == Lang.EN) en else es
}

fun t(en: String, es: String = en) = T(en, es)
