package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

internal fun FlowContent.timeline(entries: List<TimelineEntry>, lang: Lang) {
    ol("border-l border-oxford-900/15 dark:border-paper/15") {
        entries.forEach { e ->
            li("relative pb-10 pl-8 last:pb-0") {
                span("absolute -left-[5px] top-2 size-[9px] rounded-full ${if (e.placeholder) "border border-oxford-900/40 bg-paper dark:border-paper/40 dark:bg-oxford-950" else "bg-spring"}") {
                    attributes["aria-hidden"] = "true"
                }
                p("font-mono text-xs $muted") { +e.period[lang] }
                h4("mt-1 font-serif text-xl ${if (e.placeholder) "text-oxford-900/50 dark:text-paper/50" else ""}") { +e.title[lang] }
                p("text-sm font-medium") { +e.place[lang] }
                p("mt-2 max-w-xl text-sm leading-relaxed $muted") { +e.description[lang] }
            }
        }
    }
}

internal fun FlowContent.educationSection(lang: Lang) {
    section("scroll-mt-24 py-24") {
        id = "education"
        sectionTitle("04", Ui.education[lang], HomeStrings.educationSubtitle[lang])
        div("grid gap-16 md:grid-cols-2") {
            div {
                h3("mb-8 font-mono text-xs uppercase tracking-widest $muted") { +HomeStrings.education[lang] }
                timeline(Timeline.education, lang)
            }
            div {
                h3("mb-8 font-mono text-xs uppercase tracking-widest $muted") { +HomeStrings.experience[lang] }
                timeline(Timeline.experience, lang)
            }
        }
    }
}
