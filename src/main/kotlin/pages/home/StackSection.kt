package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

internal fun FlowContent.stackSection(lang: Lang) {
    section("scroll-mt-24 py-24") {
        id = "stack"
        sectionTitle("03", Ui.stack[lang], HomeStrings.stackSubtitle[lang])
        div("grid gap-px overflow-hidden border border-oxford-900/15 bg-oxford-900/15 md:grid-cols-2 dark:border-paper/15 dark:bg-paper/15") {
            Stack.groups.forEach { group ->
                div("bg-paper p-6 md:p-8 dark:bg-oxford-950 ${if (group.primary) "" else "md:py-6"}") {
                    h3(if (group.primary) "font-serif text-2xl" else "font-serif text-lg") { +group.title[lang] }
                    p("mb-5 mt-1 text-sm $muted") { +group.note[lang] }
                    if (group.primary) {
                        ul("grid grid-cols-2 gap-x-6 gap-y-2 font-mono text-sm") {
                            group.items.forEach { li("before:mr-2 before:text-spring before:content-['›']") { +it } }
                        }
                    } else {
                        tagList(group.items)
                    }
                }
            }
        }
    }
}
