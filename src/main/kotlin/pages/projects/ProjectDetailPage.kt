package com.javierdesant.pages.projects

import com.javierdesant.components.*

import com.javierdesant.content.*

import com.javierdesant.pages.shared.*

import com.javierdesant.strings.ProjectsStrings

import kotlinx.html.*

fun HTML.renderProjectPage(lang: Lang, project: Project) = siteLayout(
    lang, "/projects/${project.slug}",
    "${project.title[lang]} — ${Profile.FULL_NAME}",
    project.summary[lang],
) {
    val isLab = project.area == Area.LABORATORY
    nav("pt-10 font-mono text-xs") {
        attributes["aria-label"] = "Breadcrumb"
        a(href = lang.path("/projects"), classes = "$muted hover:text-spring") { +"← ${Ui.projects[lang]}" }
        span(muted) { +" / ${project.area.label[lang]}" }
    }
    header("pb-12 pt-10") {
        h1("max-w-3xl ${if (isLab) "font-mono text-3xl md:text-4xl" else "font-serif text-4xl md:text-5xl"} leading-tight tracking-tight") { +project.title[lang] }
        p("mt-6 max-w-2xl text-lg leading-relaxed $muted") { +project.summary[lang] }
        div("mt-6") { statusBadge(project, lang) }
        if (project.kind == Kind.PRIVATE) {
            p("mt-6 max-w-2xl border-l-2 border-spring pl-4 text-sm $muted") {
                +ProjectsStrings.privateWorkNotice[lang]
            }
        }
    }
    article("grid gap-12 border-t border-oxford-900/15 pt-12 md:grid-cols-[1fr_16rem] dark:border-paper/15") {
        div("max-w-2xl space-y-12") {
            caseBlock(
                "01",
                ProjectsStrings.context[lang]
            ) { p("leading-relaxed") { +project.context[lang] } }
            caseBlock(
                "02",
                ProjectsStrings.contribution[lang]
            ) { p("leading-relaxed") { +project.contribution[lang] } }
            caseBlock(
                "03",
                ProjectsStrings.architecture[lang]
            ) { bulletList(project.architecture, lang) }
            caseBlock(
                "04",
                ProjectsStrings.decisions[lang]
            ) { bulletList(project.decisions, lang) }
            caseBlock("05", ProjectsStrings.lessons[lang]) {
                bulletList(
                    project.lessons,
                    lang
                )
            }
        }
        aside("space-y-8 text-sm") {
            div {
                h2("mb-3 font-mono text-xs uppercase tracking-widest $muted") {
                    +ProjectsStrings.technologies[lang]
                }
                tagList(project.technologies)
            }
            project.repositoryUrl?.let { url ->
                div {
                    h2("mb-3 font-mono text-xs uppercase tracking-widest $muted") { +ProjectsStrings.source[lang] }
                    secondaryButton(ProjectsStrings.openRepository[lang], url) {
                        target = "_blank"
                        rel = "noopener noreferrer"
                    }
                }
            }
        }
    }
}
