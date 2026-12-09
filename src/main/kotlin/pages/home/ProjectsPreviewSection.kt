package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

internal fun FlowContent.projectsPreview(lang: Lang) {
    section("scroll-mt-24 py-12") {
        id = "projects"
        sectionTitle("01", Ui.projects[lang], HomeStrings.projectsSubtitle[lang])
        div("grid gap-16 lg:grid-cols-[1.4fr_1fr]") {
            div {
                h3("mb-2 font-serif text-xl") { +Area.ENGINEERING.label[lang] }
                p("mb-6 max-w-lg text-sm $muted") { +HomeStrings.engineeringDescription[lang] }
                Projects.inArea(Area.ENGINEERING).forEachIndexed { i, p -> engineeringEntry(p, lang, i + 1) }
            }
            div {
                h3("mb-2 font-mono text-xl") { +Area.LABORATORY.label[lang] }
                p("mb-6 max-w-lg text-sm $muted") { +HomeStrings.laboratoryDescription[lang] }
                div("grid gap-4") {
                    Projects.inArea(Area.LABORATORY).take(3).forEachIndexed { i, p -> laboratoryEntry(p, lang, i + 1) }
                }
            }
        }
        div("mt-12") { secondaryButton(HomeStrings.allProjects[lang], lang.path("/projects")) }
    }
}
