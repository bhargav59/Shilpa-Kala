package com.shilpakala.showcase.data.model

/**
 * Represents a traditional Indian carving style with its history,
 * origin, and distinctive characteristics. Displayed in the
 * Heritage section of the app.
 *
 * @property name Name of the carving style (e.g., "Hoysala")
 * @property origin Geographic origin (e.g., "Belur & Halebidu, Karnataka")
 * @property period Historical period (e.g., "12th–13th Century CE")
 * @property description Rich description of the style's history and significance
 * @property characteristics List of distinctive visual characteristics
 * @property imageUrl Representative image URL for this style
 */
data class HeritageStyle(
    val name: String,
    val origin: String,
    val period: String,
    val description: String,
    val characteristics: List<String>,
    val imageUrl: String
)
