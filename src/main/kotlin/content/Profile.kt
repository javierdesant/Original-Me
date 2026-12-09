package com.javierdesant.content

/**
 * Personal information. Values set to `null` are not yet provided and are rendered
 * as visible placeholders (never as links).
 */
object Profile {
    const val FULL_NAME = "Javier de Santiago Soto"
    const val SHORT_NAME = "Javier"
    const val MONOGRAM = "JdS"
    const val SITE_URL = "https://javierdesant.com"
    const val GITHUB_USER = "javierdesant"
    const val GITHUB_URL = "https://github.com/javierdesant"
    const val MOTTO = "Aut non rem temptes aut perfice."

    val linkedinUrl: String? = "https://www.linkedin.com/in/javierdesant"

    /** Add a public contact e-mail here once available. */
    val email: String? = null

    val role = t(
        "Computer Engineering student · Backend & software architecture",
        "Estudiante de Ingeniería Informática · Backend y arquitectura de software",
    )

    val headline = t("Engineering software with intention.", "Ingeniería de software con intención.")

    val intro = t(
        "I'm Javier, a computer engineering student focused on backend development, software architecture and understanding the systems behind the code.",
        "Soy Javier, estudiante de ingeniería informática centrado en el desarrollo backend, la arquitectura de software y en entender los sistemas que hay detrás del código.",
    )

    val guidingSentence = t(
        "I care about how software is built, why it works, and how to make it last.",
        "Me importa cómo se construye el software, por qué funciona y cómo hacer que perdure.",
    )

    val mottoTranslation = t(
        "Either do not attempt it, or see it through.",
        "O no lo intentes, o llévalo a término.",
    )

    val emailPlaceholder = t("[email — to be added]", "[email — pendiente]")
    val linkedinPlaceholder = t("[LinkedIn — to be added]", "[LinkedIn — pendiente]")
}

data class StackGroup(val title: T, val note: T, val items: List<String>, val primary: Boolean = false)

object Stack {
    val groups = listOf(
        StackGroup(
            t("Primary", "Principal"),
            t("The JVM ecosystem is where I spend most of my time.", "El ecosistema JVM es donde paso la mayor parte del tiempo."),
            listOf("Java", "Kotlin", "Spring Boot", "Spring Security", "Spring Data", "SQL"),
            primary = true,
        ),
        StackGroup(
            t("Backend & architecture", "Backend y arquitectura"),
            t("Concepts I apply and keep studying.", "Conceptos que aplico y sigo estudiando."),
            listOf(
                "REST APIs", "Object-oriented design", "Design patterns", "Domain modelling",
                "Authentication & authorization", "Microservices", "Persistence abstractions", "Software architecture",
            ),
            primary = true,
        ),
        StackGroup(
            t("Infrastructure & tooling", "Infraestructura y herramientas"),
            t("What the software runs on and is built with.", "Sobre lo que corre el software y con lo que se construye."),
            listOf("Linux", "Docker", "Kubernetes", "Git", "Maven", "MySQL", "Redis"),
        ),
        StackGroup(
            t("Additional", "Complementario"),
            t("Used when a project needs it.", "Lo uso cuando un proyecto lo necesita."),
            listOf("JavaScript / TypeScript", "React", "Tailwind CSS", "HTML / CSS", "JavaFX"),
        ),
    )
}

data class TimelineEntry(val period: T, val title: T, val place: T, val description: T, val placeholder: Boolean = false)

object Timeline {
    val education = listOf(
        TimelineEntry(
            t("[dates]", "[fechas]"),
            t("Erasmus exchange", "Intercambio Erasmus"),
            t("Frankfurt University of Applied Sciences", "Frankfurt University of Applied Sciences"),
            t(
                "Exchange semester as part of my Computer Engineering degree.",
                "Semestre de intercambio dentro del grado en Ingeniería Informática.",
            ),
        ),
        TimelineEntry(
            t("[start] — present", "[inicio] — actualidad"),
            t("Computer Engineering (Bachelor's degree)", "Grado en Ingeniería Informática"),
            t("Universidad Politécnica de Madrid (UPM)", "Universidad Politécnica de Madrid (UPM)"),
            t(
                "Software engineering, databases, operating systems, networks, distributed systems and cloud computing.",
                "Ingeniería del software, bases de datos, sistemas operativos, redes, sistemas distribuidos y computación en la nube.",
            ),
        ),
    )

    val experience = listOf(
        TimelineEntry(
            t("[dates]", "[fechas]"),
            t("[Role — to be added]", "[Puesto — pendiente]"),
            t("[Organisation — kept anonymous where required]", "[Organización — anónima cuando sea necesario]"),
            t(
                "Placeholder for professional experience, internships and relevant activities.",
                "Espacio reservado para experiencia profesional, prácticas y actividades relevantes.",
            ),
            placeholder = true,
        ),
    )

    val languages = listOf(
        t("Spanish — [level]", "Español — [nivel]"),
        t("English — [level]", "Inglés — [nivel]"),
        t("German — [level, if applicable]", "Alemán — [nivel, si procede]"),
    )

    val interests = t(
        "Software architecture, computer science fundamentals, computational simulations, literature and speculative fiction (Lovecraft, Liu Cixin's Death's End, The Name of the Wind).",
        "Arquitectura de software, fundamentos de la informática, simulaciones computacionales, literatura y ficción especulativa (Lovecraft, El fin de la muerte de Liu Cixin, El nombre del viento).",
    )
}
