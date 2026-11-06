package com.javierdesant.routes

import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.html.respondHtml
import io.ktor.server.plugins.statuspages.*
import kotlinx.html.*

fun Application.configureStatusPages() {
    val log = environment.log

    install(StatusPages) {
        status(HttpStatusCode.BadRequest) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "La solicitud no es válida.")
            }
        }
        status(HttpStatusCode.Unauthorized) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "Necesitas iniciar sesión para acceder a este recurso.")
            }
        }
        status(HttpStatusCode.Forbidden) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "No tienes permiso para acceder a este recurso.")
            }
        }
        status(HttpStatusCode.NotFound) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "La página que buscas no existe.")
            }
        }
        status(HttpStatusCode.MethodNotAllowed) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "Este método HTTP no está permitido para esta ruta.")
            }
        }
        status(HttpStatusCode.Conflict) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "La solicitud entra en conflicto con el estado actual.")
            }
        }
        status(HttpStatusCode.TooManyRequests) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "Has realizado demasiadas solicitudes. Inténtalo más tarde.")
            }
        }
        status(HttpStatusCode.ServiceUnavailable) { call, status ->
            call.respondHtml(status) {
                renderIndex(status, "El servicio no está disponible temporalmente.")
            }
        }
        exception<Throwable> { call, cause ->
            log.error("Unhandled exception while processing a request", cause)
            call.respondHtml(HttpStatusCode.InternalServerError) {
                renderIndex(HttpStatusCode.InternalServerError, "Se ha producido un error interno.")
            }
        }
    }
}

private fun HTML.renderIndex(status: HttpStatusCode, message: String) {
    head {
        title { +"${status.value} - ${status.description}" }
        meta(charset = "UTF-8")
        meta(name = "viewport", content = "width=device-width, initial-scale=1")
    }
    body {
        renderError(status, message)
    }
}

private fun FlowContent.renderError(status: HttpStatusCode, message: String) {
    main {
        h1 { +"${status.value}" }
        h2 { +status.description }
        p { +message }
        a(href = "/") { +"Volver al inicio" }
    }
}
