package com.javierdesant.pages.home

import com.javierdesant.components.*
import com.javierdesant.content.*
import com.javierdesant.pages.shared.muted
import com.javierdesant.strings.HomeStrings
import kotlinx.html.*

fun HTML.renderHomePage(lang: Lang) = siteLayout(
    lang, "/",
    "${Profile.FULL_NAME} — ${Profile.headline[lang]}",
    Profile.intro[lang],
) {
    hero(lang)
    projectsPreview(lang)
    aboutSection(lang)
    stackSection(lang)
    educationSection(lang)
    contactSection(lang)
}

