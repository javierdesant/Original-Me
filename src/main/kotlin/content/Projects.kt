package com.javierdesant.content

enum class Area(val label: T) {
    ENGINEERING(t("Engineering", "Ingeniería")),
    LABORATORY(t("Laboratory", "Laboratorio")),
}

/** Origin of a project. Determines whether links may ever be shown. */
enum class Kind(val label: T) {
    PERSONAL(t("Public personal project", "Proyecto personal público")),
    ACADEMIC(t("Academic project", "Proyecto académico")),
    EXPERIMENT(t("Personal experiment", "Experimento personal")),
    PRIVATE(t("Private project · anonymised", "Proyecto privado · anonimizado")),
}

enum class Status(val label: T) {
    COMPLETED(t("Completed", "Completado")),
    IN_PROGRESS(t("In progress", "En curso")),
    PROTOTYPE(t("Prototype", "Prototipo")),
    IDEA(t("Future idea", "Idea futura")),
}

data class Project(
    val slug: String,
    val area: Area,
    val kind: Kind,
    val status: Status,
    val title: T,
    val summary: T,
    val context: T,
    val contribution: T,
    val architecture: List<T>,
    val decisions: List<T>,
    val lessons: List<T>,
    val technologies: List<String>,
    /** Only set for public repositories whose availability has been verified. */
    val repositoryUrl: String? = null,
) {
    init {
        require(repositoryUrl == null || kind != Kind.PRIVATE) { "Private projects must not expose links" }
    }
}

private val pending = t(
    "[Details to be completed by the author.]",
    "[Detalles pendientes de completar por el autor.]",
)

object Projects {
    val all = listOf(
        Project(
            slug = "cash-management",
            area = Area.ENGINEERING,
            kind = Kind.PRIVATE,
            status = Status.COMPLETED,
            title = t("Cash Management Desktop Application", "Aplicación de escritorio para gestión de caja"),
            summary = t(
                "A desktop application that replaces a manual, spreadsheet-based cash-closing workflow.",
                "Aplicación de escritorio que sustituye un proceso manual de cierre de caja basado en hojas de cálculo.",
            ),
            context = t(
                "Daily cash closing was done by hand in a spreadsheet: repetitive, error-prone and hard to audit. The goal was to turn that process into structured software while still producing the spreadsheet output people were used to.",
                "El cierre de caja diario se hacía a mano en una hoja de cálculo: repetitivo, propenso a errores y difícil de auditar. El objetivo era convertir ese proceso en software estructurado sin dejar de generar la hoja de cálculo a la que estaban acostumbrados.",
            ),
            contribution = pending,
            architecture = listOf(
                t("JavaFX user interface on top of a separate business layer.", "Interfaz JavaFX sobre una capa de negocio independiente."),
                t("Repository and DAO abstractions isolating persistence.", "Abstracciones Repository y DAO que aíslan la persistencia."),
                t("Excel generation and manipulation through Apache POI.", "Generación y manipulación de Excel mediante Apache POI."),
            ),
            decisions = listOf(
                t("Keep business rules independent from storage, following SOLID principles.", "Mantener las reglas de negocio independientes del almacenamiento, siguiendo SOLID."),
                t("Design persistence behind interfaces so alternative implementations can be added later.", "Diseñar la persistencia tras interfaces para poder añadir implementaciones alternativas."),
            ),
            lessons = listOf(
                t("Modelling an existing manual process exposes implicit rules that must be made explicit.", "Modelar un proceso manual existente saca a la luz reglas implícitas que hay que hacer explícitas."),
            ),
            technologies = listOf("Java", "JavaFX", "Apache POI"),
        ),
        Project(
            slug = "qr-access-management",
            area = Area.ENGINEERING,
            kind = Kind.PRIVATE,
            status = Status.IN_PROGRESS,
            title = t("QR-Based Access Management System", "Sistema de control de acceso mediante QR"),
            summary = t(
                "A web-based access management solution built around QR-based entry and authentication.",
                "Solución web de gestión de accesos basada en entrada y autenticación mediante QR.",
            ),
            context = t(
                "Physical access needed to be granted and verified without manual lists, under real-world constraints: unreliable devices, users without accounts and the need for a secure but simple authentication flow.",
                "Había que conceder y verificar accesos físicos sin listas manuales, con restricciones reales: dispositivos poco fiables, usuarios sin cuenta y la necesidad de un flujo de autenticación seguro pero sencillo.",
            ),
            contribution = pending,
            architecture = listOf(
                t("Spring Boot backend exposing a REST API.", "Backend Spring Boot que expone una API REST."),
                t("React and Tailwind CSS frontend.", "Frontend con React y Tailwind CSS."),
                t("MySQL with versioned schema migrations through Flyway.", "MySQL con migraciones de esquema versionadas mediante Flyway."),
                t("Redis storing short-lived authentication challenges.", "Redis para almacenar retos de autenticación de corta duración."),
            ),
            decisions = listOf(
                t("Email-based authentication as the baseline, with WebAuthn explored as a stronger alternative.", "Autenticación por email como base, explorando WebAuthn como alternativa más robusta."),
                t("Ephemeral data kept out of the relational database and given an explicit expiry.", "Datos efímeros fuera de la base de datos relacional y con caducidad explícita."),
            ),
            lessons = listOf(
                t("Security decisions shape the whole architecture, not just the login screen.", "Las decisiones de seguridad condicionan toda la arquitectura, no solo la pantalla de login."),
            ),
            technologies = listOf("Spring Boot", "Spring Security", "React", "Tailwind CSS", "MySQL", "Flyway", "Redis"),
        ),
        Project(
            slug = "capacity-dashboard",
            area = Area.ENGINEERING,
            kind = Kind.PRIVATE,
            status = Status.COMPLETED,
            title = t("Access Monitoring and Capacity Dashboard", "Panel de monitorización de accesos y aforo"),
            summary = t(
                "A dashboard that integrates with external people-counting infrastructure to monitor capacity.",
                "Panel que se integra con infraestructura externa de conteo de personas para monitorizar el aforo.",
            ),
            context = t(
                "Capacity data was produced by third-party devices. The challenge was building a maintainable application around an external system whose behaviour I did not control.",
                "Los datos de aforo los generaban dispositivos de terceros. El reto era construir una aplicación mantenible alrededor de un sistema externo cuyo comportamiento no controlaba.",
            ),
            contribution = pending,
            architecture = listOf(
                t("Spring Boot application with server-side rendering through Thymeleaf.", "Aplicación Spring Boot con renderizado en servidor mediante Thymeleaf."),
                t("Integration layer consuming an external REST API.", "Capa de integración que consume una API REST externa."),
                t("Spring Security protecting the dashboard.", "Spring Security protegiendo el panel."),
            ),
            decisions = listOf(
                t("Isolate the third-party integration behind an internal interface.", "Aislar la integración con terceros tras una interfaz interna."),
                t("Server-side rendering to keep the application simple to deploy and maintain.", "Renderizado en servidor para que la aplicación sea sencilla de desplegar y mantener."),
            ),
            lessons = listOf(
                t("External systems fail in unexpected ways; integrations need defensive design.", "Los sistemas externos fallan de formas inesperadas; las integraciones requieren diseño defensivo."),
            ),
            technologies = listOf("Spring Boot", "Spring Security", "Thymeleaf", "REST"),
        ),
        Project(
            slug = "edge-ai-threat-detection",
            area = Area.ENGINEERING,
            kind = Kind.ACADEMIC,
            status = Status.PROTOTYPE,
            title = t("Edge AI Threat Detection System", "Sistema de detección de amenazas con IA en el borde"),
            summary = t(
                "A collaborative Cloud Computing university project: threat detection running on edge devices.",
                "Proyecto universitario colaborativo de Cloud Computing: detección de amenazas ejecutada en dispositivos edge.",
            ),
            context = t(
                "The project explored how to run inference close to the camera and coordinate distributed devices, instead of streaming everything to a central server.",
                "El proyecto exploraba cómo ejecutar la inferencia junto a la cámara y coordinar dispositivos distribuidos, en lugar de enviar todo a un servidor central.",
            ),
            contribution = pending,
            architecture = listOf(
                t("Raspberry Pi 5 with the Raspberry Pi AI Camera running YOLO / TensorFlow models.", "Raspberry Pi 5 con la Raspberry Pi AI Camera ejecutando modelos YOLO / TensorFlow."),
                t("Devices communicating through MQTT and REST.", "Dispositivos comunicándose mediante MQTT y REST."),
                t("React and Tailwind CSS interface with authentication and monitoring.", "Interfaz React y Tailwind CSS con autenticación y monitorización."),
            ),
            decisions = listOf(
                t("Process data at the edge to reduce bandwidth and latency.", "Procesar los datos en el borde para reducir ancho de banda y latencia."),
                t("Use a publish/subscribe protocol for device events.", "Usar un protocolo publish/subscribe para los eventos de los dispositivos."),
            ),
            lessons = listOf(
                t("Distributed systems are as much about coordination between people as between machines.", "Los sistemas distribuidos tratan tanto de coordinar personas como máquinas."),
            ),
            technologies = listOf("Raspberry Pi 5", "YOLO", "TensorFlow", "MQTT", "REST", "React", "Tailwind CSS"),
        ),
        Project(
            slug = "jvm-renderer",
            area = Area.LABORATORY,
            kind = Kind.EXPERIMENT,
            status = Status.PROTOTYPE,
            title = t("A basic renderer on the JVM", "Un renderizador básico en la JVM"),
            summary = t(
                "A simple renderer written in Kotlin to understand projection, geometry and rasterisation from first principles.",
                "Un renderizador sencillo escrito en Kotlin para entender proyección, geometría y rasterizado desde los principios.",
            ),
            context = t(
                "Graphics libraries hide the mathematics. Writing the pipeline by hand is the most direct way to understand it.",
                "Las librerías gráficas esconden las matemáticas. Escribir el pipeline a mano es la forma más directa de entenderlo.",
            ),
            contribution = t("Personal experiment.", "Experimento personal."),
            architecture = listOf(t("Plain Kotlin, no graphics engine.", "Kotlin puro, sin motor gráfico.")),
            decisions = listOf(t("Implement transformations manually instead of relying on a library.", "Implementar las transformaciones a mano en lugar de usar una librería.")),
            lessons = listOf(t("Linear algebra becomes intuitive once you can see it.", "El álgebra lineal se vuelve intuitiva cuando puedes verla.")),
            technologies = listOf("Kotlin", "JVM"),
            repositoryUrl = "https://github.com/javierdesant/cube",
        ),
        Project(
            slug = "boids",
            area = Area.LABORATORY,
            kind = Kind.EXPERIMENT,
            status = Status.IDEA,
            title = t("Boids & 3D flocking", "Boids y bandadas en 3D"),
            summary = t(
                "Emergent behaviour from three simple rules: separation, alignment and cohesion.",
                "Comportamiento emergente a partir de tres reglas simples: separación, alineación y cohesión.",
            ),
            context = t("An exploration of simulation and emergence.", "Una exploración de la simulación y la emergencia."),
            contribution = t("Personal experiment.", "Experimento personal."),
            architecture = listOf(pending),
            decisions = listOf(pending),
            lessons = listOf(pending),
            technologies = listOf("Kotlin"),
        ),
        Project(
            slug = "networking",
            area = Area.LABORATORY,
            kind = Kind.EXPERIMENT,
            status = Status.IDEA,
            title = t("Low-level networking", "Redes a bajo nivel"),
            summary = t(
                "Sockets, protocols and what actually travels over the wire.",
                "Sockets, protocolos y lo que realmente viaja por el cable.",
            ),
            context = t("Understanding the layers below HTTP.", "Entender las capas por debajo de HTTP."),
            contribution = t("Personal experiment.", "Experimento personal."),
            architecture = listOf(pending),
            decisions = listOf(pending),
            lessons = listOf(pending),
            technologies = listOf("Kotlin", "Java", "Linux"),
        ),
        Project(
            slug = "neural-networks",
            area = Area.LABORATORY,
            kind = Kind.EXPERIMENT,
            status = Status.IDEA,
            title = t("Neural networks from scratch", "Redes neuronales desde cero"),
            summary = t(
                "Forward pass, backpropagation and gradient descent without a framework.",
                "Propagación hacia delante, retropropagación y descenso de gradiente sin frameworks.",
            ),
            context = t("Implementing the fundamentals to understand what frameworks automate.", "Implementar los fundamentos para entender lo que los frameworks automatizan."),
            contribution = t("Personal experiment.", "Experimento personal."),
            architecture = listOf(pending),
            decisions = listOf(pending),
            lessons = listOf(pending),
            technologies = listOf("Kotlin"),
        ),
        Project(
            slug = "this-website",
            area = Area.LABORATORY,
            kind = Kind.PERSONAL,
            status = Status.IN_PROGRESS,
            title = t("This website", "Esta web"),
            summary = t(
                "A personal site rendered on the server with Ktor and the kotlinx.html DSL, with content separated from presentation.",
                "Una web personal renderizada en servidor con Ktor y el DSL kotlinx.html, con el contenido separado de la presentación.",
            ),
            context = t(
                "An excuse to build a website the way I build backends: typed, modular and with almost no JavaScript.",
                "Una excusa para construir una web como construyo backends: tipada, modular y casi sin JavaScript.",
            ),
            contribution = t("Personal project.", "Proyecto personal."),
            architecture = listOf(
                t("Ktor server with routes per page and language.", "Servidor Ktor con rutas por página e idioma."),
                t("Typed content model rendered through reusable kotlinx.html components.", "Modelo de contenido tipado renderizado con componentes kotlinx.html reutilizables."),
                t("Tailwind CSS compiled from the Kotlin sources.", "Tailwind CSS compilado a partir de las fuentes Kotlin."),
            ),
            decisions = listOf(t("Server-side rendering and progressive enhancement over a SPA.", "Renderizado en servidor y mejora progresiva frente a una SPA.")),
            lessons = listOf(t("A small system still benefits from clear boundaries.", "Un sistema pequeño también se beneficia de límites claros.")),
            technologies = listOf("Kotlin", "Ktor", "kotlinx.html", "Tailwind CSS"),
            repositoryUrl = "https://github.com/javierdesant/Original-Me",
        ),
    )

    fun bySlug(slug: String): Project? = all.firstOrNull { it.slug == slug }
    fun inArea(area: Area): List<Project> = all.filter { it.area == area }
}
