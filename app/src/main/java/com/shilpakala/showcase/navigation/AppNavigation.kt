package com.shilpakala.showcase.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation routes for Shilpa-Kala Showcase.
 * Uses Kotlin Serialization for compile-time route safety.
 */

/** Home gallery screen — the main entry point. */
@Serializable
object HomeRoute

/** Sculpture detail screen with zoomable image and metadata. */
@Serializable
data class DetailRoute(val sculptureId: String)

/** Work-in-progress creation timeline for a sculpture. */
@Serializable
data class TimelineRoute(val sculptureId: String)

/** Heritage information about traditional carving styles. */
@Serializable
object HeritageRoute
