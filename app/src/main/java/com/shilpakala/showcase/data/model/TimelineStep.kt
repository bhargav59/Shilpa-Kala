package com.shilpakala.showcase.data.model

/**
 * Represents a single step in the creation journey of a sculpture.
 * Used to build the "Work-in-Progress" timeline feature showing
 * how a raw block transforms into a finished masterpiece.
 *
 * @property stepNumber Sequential step number (1-based)
 * @property title Short title for this stage (e.g., "Raw Block Selection")
 * @property description Detailed explanation of what happens at this stage
 * @property imageUrl URL to a photo of the sculpture at this stage
 * @property daysElapsed Cumulative days since work began
 */
data class TimelineStep(
    val stepNumber: Int,
    val title: String,
    val description: String,
    val imageUrl: String,
    val daysElapsed: Int
)
