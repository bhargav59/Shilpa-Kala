package com.shilpakala.showcase.data.model

/**
 * Core data model representing a sculpture in the Shilpa-Kala gallery.
 * Each sculpture has a unique product ID (format: SKS-XXX) used in
 * WhatsApp inquiry messages for traceability.
 *
 * @property id Unique product ID (e.g., "SKS-001")
 * @property name Display name of the sculpture
 * @property description Detailed description of the artwork
 * @property imageUrl URL to the primary high-resolution image
 * @property material Stone/wood material used (e.g., "Soapstone", "Black Granite")
 * @property dimensions Physical dimensions string (e.g., "24\" × 12\" × 8\"")
 * @property price Display price string (e.g., "₹45,000")
 * @property artist Name of the master craftsman (Shilpi)
 * @property style Carving style tradition (e.g., "Hoysala", "Dravidian")
 * @property isAvailable Whether the piece is currently available for purchase
 * @property timelineSteps Work-in-progress journey (empty if not documented)
 * @property aspectRatio Image aspect ratio hint for staggered grid layout
 */
data class Sculpture(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val material: String,
    val dimensions: String,
    val price: String,
    val artist: String,
    val style: String,
    val isAvailable: Boolean = true,
    val timelineSteps: List<TimelineStep> = emptyList(),
    val aspectRatio: Float = 0.75f,
    /** Local drawable resource ID. If non-zero, always used instead of imageUrl. */
    val drawableRes: Int = 0
)
