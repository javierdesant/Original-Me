package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

internal fun FlowContent.hero(lang: Lang) {
    section("grid gap-12 pb-24 pt-16 md:grid-cols-[1fr_18rem] md:items-end md:pt-28") {
        attributes["aria-labelledby"] = "hero-title"
        div {
            p("mb-6 font-mono text-xs uppercase tracking-widest $muted") {
                +"${Profile.FULL_NAME} · "
                span("text-spring-dark dark:text-spring") { +"JdS" }
            }
            h1("max-w-2xl font-serif text-4xl leading-[1.1] tracking-tight sm:text-5xl md:text-6xl") {
                id = "hero-title"
                +Profile.headline[lang]
            }
            p("mt-8 max-w-xl text-lg leading-relaxed $muted") { +Profile.intro[lang] }
            div("mt-10 flex flex-wrap gap-3") {
                primaryButton(HomeStrings.exploreProjects[lang], "#projects")
                secondaryButton(HomeStrings.downloadCv[lang], lang.path("/cv"))
            }
            p("mt-8 flex flex-wrap gap-x-6 gap-y-2 font-mono text-xs") {
                contactLink("GitHub ↗", Profile.GITHUB_URL, "")
                contactLink("LinkedIn ↗", Profile.linkedinUrl, Profile.linkedinPlaceholder[lang])
            }
        }
        figure("hidden md:block") {
            attributes["aria-hidden"] = "true"
            svg("w-full text-oxford-900/40 dark:text-paper/40") {
                attributes["viewBox"] = "0 0 240 200"
                attributes["fill"] = "none"
                unsafe {
                    +"""
                    <g stroke="currentColor" stroke-width="1">
                      <path d="M60 40 L180 40 M60 40 L120 160 M180 40 L120 160" stroke-dasharray="3 4"/>
                    </g>
                    <g font-family="JetBrains Mono, monospace" font-size="9" fill="currentColor">
                      <circle cx="60" cy="40" r="5" fill="#6db33f" stroke="none"/><text x="20" y="25">backend</text>
                      <circle cx="180" cy="40" r="5" stroke="currentColor"/><text x="150" y="25">architecture</text>
                      <circle cx="120" cy="160" r="5" stroke="currentColor"/><text x="88" y="185">fundamentals</text>
                    </g>"""
                }
            }
            figcaption("mt-4 border-l border-spring pl-3 font-serif text-sm italic $muted") { +Profile.guidingSentence[lang] }
        }
    }
}
