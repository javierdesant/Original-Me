package com.javierdesant.pages.shared

import com.javierdesant.content.Lang
import com.javierdesant.content.T
import kotlinx.html.*

internal const val muted = "text-oxford-900/70 dark:text-paper/70"

internal fun FlowContent.caseBlock(index: String, title: String, body: FlowContent.() -> Unit) {
    section {
        h2("mb-4 flex items-baseline gap-4 font-serif text-2xl") {
            span("font-mono text-xs text-spring-dark dark:text-spring") { +index }
            +title
        }
        div(muted) { body() }
    }
}

internal fun FlowContent.bulletList(items: List<T>, lang: Lang) {
    ul("space-y-2") {
        items.forEach { li("pl-5 -indent-5 leading-relaxed before:mr-3 before:font-mono before:text-spring before:content-['—']") { +it[lang] } }
    }
}
