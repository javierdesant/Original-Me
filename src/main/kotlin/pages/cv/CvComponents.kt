package com.javierdesant.pages.cv

import com.javierdesant.content.*

import kotlinx.html.*

internal fun FlowContent.cvSection(title: String, body: FlowContent.() -> Unit) {
    section("mt-6 break-inside-avoid") {
        h2("mb-2 border-b border-neutral-300 pb-1 font-mono text-[11px] font-medium uppercase tracking-widest text-oxford-900") { +title }
        body()
    }
}

internal fun FlowContent.cvEntries(entries: List<TimelineEntry>, lang: Lang) {
    entries.forEach { e ->
        div("mb-3 grid gap-x-4 sm:grid-cols-[1fr_auto] print:grid-cols-[1fr_auto]") {
            p {
                strong { +e.title[lang] }
                +" — ${e.place[lang]}"
            }
            p("font-mono text-[11px] text-neutral-600") { +e.period[lang] }
            p("text-neutral-700 sm:col-span-2 print:col-span-2") { +e.description[lang] }
        }
    }
}
