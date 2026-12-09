package com.javierdesant

import com.javierdesant.content.Kind
import com.javierdesant.content.Projects
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlin.test.*

class ServerTest {

    @Test
    fun `test root endpoint`() = testApplication {
        // loads default configuration
        configure()
        // verify server root returns 200
        assertEquals(HttpStatusCode.OK, client.get("/").status)
    }

    @Test
    fun `all pages render in both languages`() = testApplication {
        configure()
        val paths = listOf("/", "/projects", "/cv") + Projects.all.map { "/projects/${it.slug}" }
        for (prefix in listOf("", "/es")) for (path in paths) {
            val url = if (path == "/" && prefix.isNotEmpty()) prefix else prefix + path
            assertEquals(HttpStatusCode.OK, client.get(url).status, url)
        }
        assertTrue(client.get("/es").bodyAsText().contains("lang=\"es\""))
    }

    @Test
    fun `unknown project returns 404`() = testApplication {
        configure()
        assertEquals(HttpStatusCode.NotFound, client.get("/projects/does-not-exist").status)
    }

    @Test
    fun `sitemap is serialized as xml`() = testApplication {
        configure()
        val response = client.get("/sitemap.xml")
        val body = response.bodyAsText()
        assertEquals(HttpStatusCode.OK, response.status)
        assertTrue(response.headers[io.ktor.http.HttpHeaders.ContentType].orEmpty().contains("xml"))
        assertTrue(body.contains("urlset"))
        assertTrue(body.contains("https://javierdesant.com/projects/jvm-renderer"))
    }

    @Test
    fun `private projects expose no links`() {
        Projects.all.filter { it.kind == Kind.PRIVATE }.forEach { assertNull(it.repositoryUrl, it.slug) }
    }
}
