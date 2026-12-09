package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

internal fun FlowContent.contactSection(lang: Lang) {
    section("scroll-mt-24 py-24") {
        id = "contact"
        sectionTitle("05", Ui.contact[lang], HomeStrings.contactSubtitle[lang])
        div("grid gap-12 md:grid-cols-[8rem_1fr]") {
            div {}
            div {
                p("max-w-xl text-lg leading-relaxed $muted") { +HomeStrings.contactDescription[lang] }
                dl("mt-10 grid max-w-xl gap-x-8 gap-y-4 font-mono text-sm sm:grid-cols-[8rem_1fr]") {
                    dt(muted) { +"GitHub" }
                    dd { contactLink("github.com/${Profile.GITHUB_USER}", Profile.GITHUB_URL, "") }
                    dt(muted) { +"LinkedIn" }
                    dd { contactLink(Profile.linkedinUrl ?: "", Profile.linkedinUrl, Profile.linkedinPlaceholder[lang]) }
                    dt(muted) { +"Email" }
                    dd { contactLink(Profile.email ?: "", Profile.email?.let { "mailto:$it" }, Profile.emailPlaceholder[lang]) }
                }
            }
        }
    }
}
