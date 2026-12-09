package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

internal fun FlowContent.aboutSection(lang: Lang) {
    section("scroll-mt-24 py-24") {
        id = "about"
        sectionTitle("02", Ui.about[lang], HomeStrings.aboutSubtitle[lang])
        div("grid gap-12 md:grid-cols-[8rem_1fr]") {
            div {}
            div("grid gap-12 lg:grid-cols-[1fr_16rem]") {
                div("max-w-2xl space-y-5 text-lg leading-relaxed") {
                    HomeStrings.aboutParagraphs.forEach { paragraph -> p { +paragraph[lang] } }
                }
                aside("space-y-6 text-sm") {
                    div {
                        h3("mb-2 font-mono text-xs uppercase tracking-widest $muted") { +HomeStrings.motto[lang] }
                        p("font-serif text-xl italic") { +Profile.MOTTO }
                        p("mt-1 $muted") { +Profile.mottoTranslation[lang] }
                    }
                    div {
                        h3("mb-2 font-mono text-xs uppercase tracking-widest $muted") { +HomeStrings.shelf[lang] }
                        ul("space-y-1 font-serif text-base italic") {
                            HomeStrings.books.forEach { book -> li { +book[lang] } }
                            li { +"H. P. Lovecraft" }
                        }
                    }
                }
            }
        }
    }
}
