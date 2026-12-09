package com.javierdesant.routes

import kotlinx.serialization.Serializable
import nl.adaptivity.xmlutil.serialization.XmlSerialName

@Serializable
@XmlSerialName("urlset", "http://www.sitemaps.org/schemas/sitemap/0.9", "sitemap")
data class Sitemap(
    @XmlSerialName("url", "", "")
    val urls: List<SitemapUrl>,
)

@Serializable
@XmlSerialName("url", "", "")
data class SitemapUrl(
    val loc: String,
)
