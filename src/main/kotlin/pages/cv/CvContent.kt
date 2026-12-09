package com.javierdesant.pages.cv

import com.javierdesant.components.*

import com.javierdesant.content.*

import com.javierdesant.pages.shared.muted

import com.javierdesant.strings.CvStrings

import kotlinx.html.*

fun HTML.renderCvPage(lang: Lang) = siteLayout(
    lang, "/cv",
    "CV — ${Profile.FULL_NAME}",
    CvStrings.description[lang],
) {
    div("flex flex-wrap items-center justify-between gap-4 pb-8 pt-12 print:hidden") {
        p("max-w-md text-sm $muted") {
            +CvStrings.printHint[lang]
        }
        div("flex gap-3") {
            secondaryButton(
                if (lang == Lang.EN) CvStrings.spanishVersion else CvStrings.englishVersion,
                lang.other.path("/cv")
            ) {
                attributes["hreflang"] = lang.other.code
            }
            button(classes = "inline-flex items-center gap-3 rounded-sm bg-oxford-900 px-5 py-3 text-sm font-medium text-paper hover:bg-oxford-700 dark:bg-paper dark:text-oxford-950 dark:hover:bg-paper-dim") {
                type = ButtonType.button
                attributes["data-print"] = ""
                +CvStrings.download[lang]
            }
        }
    }
    article("mx-auto max-w-[210mm] bg-white p-8 text-[13px] leading-relaxed text-neutral-900 shadow-sm ring-1 ring-oxford-900/10 sm:p-12 print:max-w-none print:p-0 print:shadow-none print:ring-0") {
        header("flex items-start justify-between gap-6 border-b-2 border-oxford-900 pb-5") {
            div {
                h1("font-serif text-3xl leading-tight text-oxford-900") { +Profile.FULL_NAME }
                p("mt-1 text-sm") { +Profile.role[lang] }
                p("mt-3 flex flex-wrap gap-x-4 gap-y-1 font-mono text-[11px] text-neutral-600") {
                    span { +"github.com/${Profile.GITHUB_USER}" }
                    span { +(Profile.linkedinUrl?.removePrefix("https://") ?: Profile.linkedinPlaceholder[lang]) }
                    span { +(Profile.email ?: Profile.emailPlaceholder[lang]) }
                    span { +CvStrings.location[lang] }
                }
            }
            monogram("text-4xl text-oxford-900")
        }
        cvSection(CvStrings.profile[lang]) {
            p {
                +CvStrings.profileText[lang]
            }
        }
        cvSection(CvStrings.education[lang]) { cvEntries(Timeline.education, lang) }
        cvSection(CvStrings.experience[lang]) {
            cvEntries(
                Timeline.experience,
                lang
            )
        }
        cvSection(CvStrings.projects[lang]) {
            ul("space-y-2") {
                Projects.inArea(Area.ENGINEERING).forEach { p ->
                    li {
                        strong { +p.title[lang] }
                        span("text-neutral-600") { +" — ${p.kind.label[lang]}. " }
                        +p.summary[lang]
                        span("block font-mono text-[11px] text-neutral-600") { +p.technologies.joinToString(" · ") }
                    }
                }
            }
        }
        cvSection(CvStrings.skills[lang]) {
            dl("grid gap-x-4 gap-y-1 sm:grid-cols-[11rem_1fr] print:grid-cols-[11rem_1fr]") {
                Stack.groups.forEach { g ->
                    dt("font-semibold") { +g.title[lang] }
                    dd { +g.items.joinToString(", ") }
                }
            }
        }
        cvSection(CvStrings.languages[lang]) {
            ul("flex flex-wrap gap-x-6") { Timeline.languages.forEach { li { +it[lang] } } }
        }
        cvSection(CvStrings.interests[lang]) { p { +Timeline.interests[lang] } }
    }
}

