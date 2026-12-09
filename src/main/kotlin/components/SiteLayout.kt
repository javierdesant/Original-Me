package com.javierdesant.components

import com.javierdesant.content.Lang
import com.javierdesant.content.Profile
import com.javierdesant.content.T
import com.javierdesant.content.t
import kotlinx.html.*

/** UI strings shared across pages. */
object Ui {
    val skip = t("Skip to content", "Saltar al contenido")
    val projects = t("Projects", "Proyectos")
    val about = t("About", "Sobre mí")
    val stack = t("Stack", "Stack")
    val education = t("Education", "Formación")
    val contact = t("Contact", "Contacto")
    val cv = t("CV", "CV")
    val menu = t("Menu", "Menú")
    val toggleTheme = t("Toggle colour theme", "Cambiar tema de color")
    val switchLang = t("Leer en español", "Read in English")
}

private data class NavItem(val label: T, val href: (Lang) -> String)

private val navigation = listOf(
    NavItem(Ui.projects) { it.path("/projects") },
    NavItem(Ui.about) { it.path("/") + "#about" },
    NavItem(Ui.stack) { it.path("/") + "#stack" },
    NavItem(Ui.education) { it.path("/") + "#education" },
    NavItem(Ui.contact) { it.path("/") + "#contact" },
    NavItem(Ui.cv) { it.path("/cv") },
)

/**
 * @param path language-independent path of the page (e.g. "/projects"), used for
 * canonical / hreflang links and the language switcher.
 */
fun HTML.siteLayout(
    lang: Lang,
    path: String,
    pageTitle: String,
    description: String,
    content: FlowContent.() -> Unit,
) {
    this.lang = lang.code
    classes = setOf("dark", "scroll-smooth")
    val canonical = Profile.SITE_URL + lang.path(path).let { if (it == "/") "" else it }
    head {
        meta(charset = "UTF-8")
        meta(name = "viewport", content = "width=device-width, initial-scale=1")
        title { +pageTitle }
        meta(name = "description", content = description)
        meta(name = "author", content = Profile.FULL_NAME)
        meta(name = "theme-color", content = "#0b1a33")
        link(rel = "canonical", href = canonical)
        Lang.entries.forEach { l ->
            link(rel = "alternate", href = Profile.SITE_URL + l.path(path).let { if (it == "/") "" else it }) {
                attributes["hreflang"] = l.code
            }
        }
        meta { attributes["property"] = "og:type"; attributes["content"] = "website" }
        meta { attributes["property"] = "og:title"; attributes["content"] = pageTitle }
        meta { attributes["property"] = "og:description"; attributes["content"] = description }
        meta { attributes["property"] = "og:url"; attributes["content"] = canonical }
        meta { attributes["property"] = "og:image"; attributes["content"] = "${Profile.SITE_URL}/static/og-image.svg" }
        meta { attributes["property"] = "og:locale"; attributes["content"] = if (lang == Lang.EN) "en_GB" else "es_ES" }
        meta(name = "twitter:card", content = "summary_large_image")
        link(rel = "icon", href = "/static/favicon.svg", type = "image/svg+xml")
        link(rel = "preconnect", href = "https://fonts.googleapis.com")
        link(rel = "preconnect", href = "https://fonts.gstatic.com") { attributes["crossorigin"] = "" }
        link(
            rel = "stylesheet",
            href = "https://fonts.googleapis.com/css2?family=IBM+Plex+Sans:wght@400;500;600&family=JetBrains+Mono:wght@400;500&family=Newsreader:ital,opsz,wght@0,6..72,400;0,6..72,500;1,6..72,400&display=swap",
        )
        link(rel = "stylesheet", href = "/static/css/app.css")
        // Apply the stored theme before first paint to avoid a flash.
        script {
            unsafe { +"try{if(localStorage.getItem('theme')==='light')document.documentElement.classList.remove('dark')}catch(e){}" }
        }
        script(type = "application/ld+json") {
            unsafe {
                +"""{"@context":"https://schema.org","@type":"Person","name":"${Profile.FULL_NAME}","alternateName":"${Profile.MONOGRAM}","url":"${Profile.SITE_URL}","sameAs":["${Profile.GITHUB_URL}"],"jobTitle":"${Profile.role[lang]}","alumniOf":{"@type":"CollegeOrUniversity","name":"Universidad Politécnica de Madrid"},"knowsAbout":["Java","Kotlin","Spring Boot","Software architecture","Distributed systems"]}"""
            }
        }
        script(src = "/static/js/site.js") { defer = true }
    }
    body("min-h-screen bg-paper bg-linear-to-br from-paper via-paper to-paper-dim bg-fixed font-sans text-oxford-900 antialiased selection:bg-spring/30 dark:bg-oxford-950 dark:from-oxford-950 dark:via-oxford-900 dark:to-oxford-800 dark:text-paper print:bg-white print:bg-none print:text-black") {
        pageLoader()
        a(href = "#main", classes = "sr-only focus:not-sr-only focus:fixed focus:left-4 focus:top-4 focus:z-50 focus:bg-spring focus:px-4 focus:py-2 focus:text-oxford-950") {
            +Ui.skip[lang]
        }
        siteHeader(lang, path)
        div("lg:pl-64 print:pl-0") {
            main("mx-auto w-full max-w-6xl px-6 md:px-10 print:max-w-none print:px-0") {
                id = "main"
                content()
            }
            siteFooter(lang)
        }
    }
}

fun FlowContent.monogram(classes: String = "") {
    span("font-serif italic tracking-tight $classes") {
        attributes["aria-hidden"] = "true"
        +"J"
        span("not-italic text-spring") { +"d" }
        +"S"
    }
}

private fun FlowContent.siteHeader(lang: Lang, path: String) {
    // Desktop: fixed left sidebar.
    header("fixed inset-y-0 left-0 z-40 hidden w-64 flex-col justify-between border-r border-oxford-900/10 bg-paper/60 px-8 py-10 backdrop-blur-sm lg:flex dark:border-paper/10 dark:bg-oxford-950/40 print:hidden") {
        div("flex flex-col gap-12") {
            a(href = lang.path("/"), classes = "flex flex-col gap-2 rounded-sm focus-visible:outline-2 focus-visible:outline-offset-4 focus-visible:outline-spring") {
                monogram("text-4xl")
                span("font-mono text-xs text-oxford-900/60 dark:text-paper/60") { +Profile.FULL_NAME }
            }
            nav {
                attributes["aria-label"] = "Primary"
                navList(lang, path, "grid gap-4 border-l border-oxford-900/10 pl-4 dark:border-paper/10")
            }
        }
        div("flex flex-col gap-6") {
            div("flex items-center gap-2") { utilityButtons(lang, path) }
            p("font-serif text-sm italic text-oxford-900/60 dark:text-paper/60") { +Profile.MOTTO }
        }
    }
    // Mobile / tablet: compact top bar with a disclosure menu.
    header("sticky top-0 z-40 border-b border-oxford-900/10 bg-paper/95 backdrop-blur-sm lg:hidden dark:border-paper/10 dark:bg-oxford-950/95 print:hidden") {
        div("mx-auto flex h-16 max-w-6xl items-center justify-between gap-6 px-6 md:px-10") {
            a(href = lang.path("/"), classes = "flex items-baseline gap-3 rounded-sm focus-visible:outline-2 focus-visible:outline-offset-4 focus-visible:outline-spring") {
                monogram("text-2xl")
                span("hidden font-mono text-xs text-oxford-900/60 sm:inline dark:text-paper/60") { +Profile.FULL_NAME }
                span("sr-only sm:hidden") { +Profile.FULL_NAME }
            }
            div("flex items-center gap-2") {
                utilityButtons(lang, path)
                details("group relative") {
                    summary("flex h-9 cursor-pointer list-none items-center rounded-sm border border-oxford-900/20 px-3 font-mono text-xs uppercase tracking-wider dark:border-paper/20 [&::-webkit-details-marker]:hidden") {
                        +Ui.menu[lang]
                    }
                    nav("absolute right-0 top-12 w-56 border border-oxford-900/10 bg-paper p-5 shadow-sm dark:border-paper/10 dark:bg-oxford-900") {
                        attributes["aria-label"] = "Mobile"
                        navList(lang, path, "grid gap-4")
                    }
                }
            }
        }
    }
}

private fun FlowContent.navList(lang: Lang, path: String, classes: String) {
    ul(classes) {
        navigation.forEach { item ->
            val href = item.href(lang)
            val active = href == lang.path(path) || (path.startsWith("/projects") && item.label == Ui.projects)
            li {
                a(href = href, classes = "text-sm text-oxford-900/70 transition-colors hover:text-oxford-900 dark:text-paper/70 dark:hover:text-paper ${if (active) "!text-oxford-900 underline decoration-spring decoration-2 underline-offset-8 dark:!text-paper" else ""}") {
                    if (href.substringAfter('#', "").isNotEmpty()) {
                        attributes["data-nav-section"] = href.substringAfter('#')
                    }
                    if (active) attributes["aria-current"] = "page"
                    +item.label[lang]
                }
            }
        }
    }
}

private fun FlowContent.utilityButtons(lang: Lang, path: String) {
    a(
        href = lang.other.path(path),
        classes = "flex h-9 items-center rounded-sm border border-oxford-900/20 px-3 font-mono text-xs uppercase tracking-wider hover:border-spring dark:border-paper/20",
    ) {
        attributes["hreflang"] = lang.other.code
        attributes["lang"] = lang.other.code
        title = Ui.switchLang[lang]
        span("sr-only") { +Ui.switchLang[lang] }
        span { attributes["aria-hidden"] = "true"; +lang.other.code }
    }
    button(classes = "grid size-9 place-items-center rounded-sm border border-oxford-900/20 hover:border-spring dark:border-paper/20") {
        type = ButtonType.button
        attributes["data-theme-toggle"] = ""
        attributes["aria-label"] = Ui.toggleTheme[lang]
        span("font-mono text-sm dark:hidden") { attributes["aria-hidden"] = "true"; +"☾" }
        span("hidden font-mono text-sm dark:inline") { attributes["aria-hidden"] = "true"; +"☀" }
    }
}

private fun FlowContent.siteFooter(lang: Lang) {
    footer("mt-32 border-t border-oxford-900/10 dark:border-paper/10 print:hidden") {
        div("mx-auto grid max-w-6xl gap-8 px-6 py-12 md:grid-cols-[1fr_auto] md:px-10") {
            div {
                p("font-serif text-xl italic") { +Profile.MOTTO }
                p("mt-1 text-sm text-oxford-900/60 dark:text-paper/60") { +Profile.mottoTranslation[lang] }
            }
            div("flex flex-col gap-2 font-mono text-xs text-oxford-900/60 md:items-end dark:text-paper/60") {
                a(href = Profile.GITHUB_URL, classes = "hover:text-spring") {
                    rel = "me noopener"
                    +"github.com/${Profile.GITHUB_USER}"
                }
                p { +"© 2026 ${Profile.FULL_NAME}" }
            }
        }
    }
}
