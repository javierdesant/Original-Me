package com.javierdesant.routes

import com.javierdesant.content.Lang
import com.javierdesant.content.Projects
import com.javierdesant.pages.cv.renderCvPage
import com.javierdesant.pages.home.renderHomePage
import com.javierdesant.pages.projects.renderProjectPage
import com.javierdesant.pages.projects.renderProjectsPage
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.html.respondHtml
import io.ktor.server.http.content.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import nl.adaptivity.xmlutil.serialization.XML

fun Application.configureRouting() {
    val xml = XML {}

    routing {
        Lang.entries.forEach { lang -> pageRoutes(lang) }

        get("/robots.txt") {
            call.respondText("User-agent: *\nAllow: /\nSitemap: https://javierdesant.com/sitemap.xml\n")
        }
        get("/sitemap.xml") {
            val paths = listOf("/", "/projects", "/cv") + Projects.all.map { "/projects/${it.slug}" }
            val urls = Lang.entries.flatMap { l -> paths.map { "https://javierdesant.com" + l.path(it).let { p -> if (p == "/") "" else p } } }
            call.respondText(
                xml.encodeToString(Sitemap.serializer(), Sitemap(urls.map(::SitemapUrl))),
                ContentType.Application.Xml,
            )
        }

        staticResources("/static", "static")
    }
}

private fun Route.pageRoutes(lang: Lang) {
    get(lang.path("/")) { call.respondHtml { renderHomePage(lang) } }
    get(lang.path("/projects")) { call.respondHtml { renderProjectsPage(lang) } }
    get(lang.path("/projects/{slug}")) {
        val project = Projects.bySlug(call.parameters["slug"].orEmpty())
            ?: return@get call.respond(HttpStatusCode.NotFound)
        call.respondHtml { renderProjectPage(lang, project) }
    }
    get(lang.path("/cv")) { call.respondHtml { renderCvPage(lang) } }
}
