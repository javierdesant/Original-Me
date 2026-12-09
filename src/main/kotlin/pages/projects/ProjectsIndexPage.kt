package com.javierdesant.pages.projects

import com.javierdesant.components.*

import com.javierdesant.content.*

import com.javierdesant.pages.shared.muted

import com.javierdesant.strings.ProjectsStrings

import kotlinx.html.*

fun HTML.renderProjectsPage(lang: Lang) = siteLayout(
    lang, "/projects",
    "${Ui.projects[lang]} — ${Profile.FULL_NAME}",
    ProjectsStrings.pageDescription[lang],
) {
    pageIntro(
        Ui.projects[lang],
        ProjectsStrings.pageSubtitle[lang],
        ProjectsStrings.pageIntro[lang],
    )
    val filters = listOf(
        "all" to ProjectsStrings.all,
        "engineering" to Area.ENGINEERING.label,
        "laboratory" to Area.LABORATORY.label,
    )
    div("mb-12 flex flex-wrap gap-2 print:hidden") {
        attributes["role"] = "group"
        attributes["aria-label"] = ProjectsStrings.filterLabel[lang]
        attributes["data-filter-group"] = ""
        filters.forEach { (key, label) ->
            button(classes = "rounded-sm border border-oxford-900/20 px-4 py-2 font-mono text-xs uppercase tracking-wider hover:border-spring aria-pressed:border-spring aria-pressed:bg-spring/15 dark:border-paper/20") {
                type = ButtonType.button
                attributes["data-filter"] = key
                attributes["aria-pressed"] = (key == "all").toString()
                +label[lang]
            }
        }
    }
    section("mb-20") {
        attributes["data-filter-section"] = "engineering"
        h2("mb-6 font-serif text-2xl") { +Area.ENGINEERING.label[lang] }
        Projects.inArea(Area.ENGINEERING).forEachIndexed { i, p -> engineeringEntry(p, lang, i + 1) }
    }
    section {
        attributes["data-filter-section"] = "laboratory"
        h2("mb-6 font-mono text-2xl") { +Area.LABORATORY.label[lang] }
        div("grid gap-4 sm:grid-cols-2 lg:grid-cols-3") {
            Projects.inArea(Area.LABORATORY).forEachIndexed { i, p -> laboratoryEntry(p, lang, i + 1) }
        }
    }
}

