package com.javierdesant.components

import com.javierdesant.content.Area
import com.javierdesant.content.Lang
import com.javierdesant.content.Project
import com.javierdesant.content.Status
import kotlinx.html.*

fun FlowContent.pageIntro(kicker: String, title: String, description: String? = null) {
    div("mb-16 pt-16 md:pt-24") {
        p("mb-5 font-mono text-xs uppercase tracking-widest text-spring-dark dark:text-spring") { +kicker }
        h1("max-w-3xl font-serif text-4xl leading-tight tracking-tight md:text-5xl") { +title }
        description?.let { p("mt-6 max-w-2xl text-lg leading-relaxed text-oxford-900/70 dark:text-paper/70") { +it } }
    }

}

fun FlowContent.pageLoader() {
    div("pointer-events-auto fixed inset-0 z-50 grid place-items-center bg-paper transition-opacity duration-300 dark:bg-oxford-950") {
        id = "page-loader"
        attributes["data-page-loader"] = ""
        attributes["aria-hidden"] = "true"
        div("size-6 animate-spin rounded-full border-2 border-oxford-900/15 border-t-spring dark:border-paper/15 dark:border-t-spring") {
            attributes["role"] = "presentation"
        }
    }
}

fun FlowContent.primaryButton(label: String, href: String, block: A.() -> Unit = {}) {
    a(
        href = href,
        classes = "inline-flex items-center gap-3 rounded-sm bg-oxford-900 px-5 py-3 text-sm font-medium text-paper transition-colors hover:bg-oxford-700 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-spring dark:bg-paper dark:text-oxford-950 dark:hover:bg-paper-dim",
    ) {
        block()
        +label
        span("font-mono text-spring-dark") { attributes["aria-hidden"] = "true"; +"→" }
    }
}

fun FlowContent.secondaryButton(label: String, href: String, block: A.() -> Unit = {}) {
    a(
        href = href,
        classes = "inline-flex items-center gap-3 rounded-sm border border-oxford-900/25 px-5 py-3 text-sm font-medium transition-colors hover:border-spring focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-spring dark:border-paper/25",
    ) {
        block()
        +label
    }
}

/** Section heading with a numbered, notebook-like index. */
fun FlowContent.sectionTitle(index: String, kicker: String, title: String) {
    div("mb-12 grid gap-3 border-t border-oxford-900/15 pt-6 md:grid-cols-[8rem_1fr] dark:border-paper/15") {
        p("font-mono text-xs text-oxford-900/50 dark:text-paper/50") {
            span("text-spring-dark dark:text-spring") { +"§ $index" }
            +" · $kicker"
        }
        h2("font-serif text-3xl leading-tight tracking-tight md:text-4xl") { +title }
    }
}

fun UL.tag(label: String) {
    li("rounded-sm border border-oxford-900/15 px-2 py-0.5 font-mono text-xs text-oxford-900/70 dark:border-paper/15 dark:text-paper/70") { +label }
}

fun FlowContent.tagList(items: List<String>) {
    ul("flex flex-wrap gap-2") {
        attributes["role"] = "list"
        items.forEach { tag(it) }
    }
}

fun FlowContent.statusBadge(project: Project, lang: Lang) {
    val dot = when (project.status) {
        Status.COMPLETED -> "bg-spring"
        Status.IN_PROGRESS -> "bg-spring/60"
        Status.PROTOTYPE -> "bg-oxford-900/40 dark:bg-paper/40"
        Status.IDEA -> "border border-oxford-900/40 dark:border-paper/40"
    }
    p("flex flex-wrap items-center gap-x-3 gap-y-1 font-mono text-xs text-oxford-900/60 dark:text-paper/60") {
        span("inline-flex items-center gap-2") {
            span("inline-block size-2 rounded-full $dot") { attributes["aria-hidden"] = "true" }
            +project.status.label[lang]
        }
        span { attributes["aria-hidden"] = "true"; +"/" }
        span { +project.kind.label[lang] }
    }
}

/** Link if [href] is known, otherwise a clearly marked placeholder (never a dead link). */
fun FlowContent.contactLink(label: String, href: String?, placeholder: String) {
    if (href != null) {
        a(href = href, classes = "underline decoration-spring decoration-1 underline-offset-4 hover:decoration-2") {
            if (href.startsWith("http")) rel = "me noopener"
            +label
        }
    } else {
        span("text-oxford-900/50 dark:text-paper/50") { +placeholder }
    }
}

/** Engineering entry: a case-study row, editorial and wide. */
fun FlowContent.engineeringEntry(project: Project, lang: Lang, index: Int) {
    article("group relative grid gap-4 border-t border-oxford-900/15 py-8 md:grid-cols-[4rem_1fr_16rem] md:gap-8 dark:border-paper/15") {
        attributes["data-area"] = project.area.name.lowercase()
        attributes["data-kind"] = project.kind.name.lowercase()
        p("font-mono text-xs text-oxford-900/40 dark:text-paper/40") { +"E.%02d".format(index) }
        div {
            h3("font-serif text-2xl leading-snug") {
                a(href = lang.path("/projects/${project.slug}"), classes = "after:absolute after:inset-0 group-hover:underline group-hover:decoration-spring group-hover:decoration-1 group-hover:underline-offset-4") {
                    +project.title[lang]
                }
            }
            p("mt-2 max-w-xl leading-relaxed text-oxford-900/70 dark:text-paper/70") { +project.summary[lang] }
            div("mt-4") { statusBadge(project, lang) }
        }
        div("md:pt-2") { tagList(project.technologies.take(5)) }
    }
}

/** Laboratory entry: a notebook-like card with a dotted grid. */
fun FlowContent.laboratoryEntry(project: Project, lang: Lang, index: Int) {
    article("group relative flex flex-col gap-4 border border-dashed border-oxford-900/25 bg-[radial-gradient(circle,rgb(11_26_51/0.12)_1px,transparent_1px)] bg-[size:14px_14px] p-6 dark:border-paper/25 dark:bg-[radial-gradient(circle,rgb(246_244_238/0.08)_1px,transparent_1px)]") {
        attributes["data-area"] = project.area.name.lowercase()
        attributes["data-kind"] = project.kind.name.lowercase()
        p("font-mono text-xs text-spring-dark dark:text-spring") { +"exp.%02d".format(index) }
        h3("font-mono text-lg leading-snug") {
            a(href = lang.path("/projects/${project.slug}"), classes = "after:absolute after:inset-0 group-hover:underline group-hover:decoration-spring group-hover:underline-offset-4") {
                +project.title[lang]
            }
        }
        p("text-sm leading-relaxed text-oxford-900/70 dark:text-paper/70") { +project.summary[lang] }
        div("mt-auto") { statusBadge(project, lang) }
    }
}

fun FlowContent.projectEntry(project: Project, lang: Lang, index: Int) = when (project.area) {
    Area.ENGINEERING -> engineeringEntry(project, lang, index)
    Area.LABORATORY -> laboratoryEntry(project, lang, index)
}
