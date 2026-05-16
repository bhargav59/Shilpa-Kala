package com.shilpakala.showcase.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for [SculptureRepository].
 *
 * Verifies the repository meets the PRD requirement of
 * handling at least 20 high-res images (sculptures).
 */
class SculptureRepositoryTest {

    @Test
    fun `catalogue contains at least 20 sculptures`() {
        val sculptures = SculptureRepository.getAllSculptures()
        assertTrue(
            "PRD requires at least 20 sculptures, found ${sculptures.size}",
            sculptures.size >= 20
        )
    }

    @Test
    fun `all sculptures have unique IDs`() {
        val sculptures = SculptureRepository.getAllSculptures()
        val ids = sculptures.map { it.id }
        assertEquals("Duplicate IDs found", ids.size, ids.distinct().size)
    }

    @Test
    fun `getSculptureById returns correct sculpture`() {
        val sculpture = SculptureRepository.getSculptureById("SKS-001")
        assertNotNull("SKS-001 should exist", sculpture)
        assertEquals("Dancing Nataraja", sculpture!!.name)
    }

    @Test
    fun `getSculptureById returns null for unknown ID`() {
        val sculpture = SculptureRepository.getSculptureById("INVALID-999")
        assertNull("Unknown ID should return null", sculpture)
    }

    @Test
    fun `at least one sculpture has timeline steps`() {
        val sculptures = SculptureRepository.getAllSculptures()
        val withTimeline = sculptures.filter { it.timelineSteps.isNotEmpty() }
        assertTrue("At least one sculpture should have timeline", withTimeline.isNotEmpty())
    }

    @Test
    fun `timeline steps are ordered sequentially`() {
        val sculpture = SculptureRepository.getSculptureById("SKS-001")!!
        val steps = sculpture.timelineSteps
        steps.forEachIndexed { index, step ->
            assertEquals("Step ${index + 1} should have stepNumber ${index + 1}", index + 1, step.stepNumber)
        }
    }

    @Test
    fun `timeline days are monotonically increasing`() {
        val sculpture = SculptureRepository.getSculptureById("SKS-001")!!
        val days = sculpture.timelineSteps.map { it.daysElapsed }
        for (i in 1 until days.size) {
            assertTrue("Day ${days[i]} should be > ${days[i - 1]}", days[i] > days[i - 1])
        }
    }

    @Test
    fun `heritage styles are non-empty`() {
        val styles = SculptureRepository.getHeritageStyles()
        assertTrue("Should have at least one heritage style", styles.isNotEmpty())
    }

    @Test
    fun `all sculptures have valid image URLs`() {
        val sculptures = SculptureRepository.getAllSculptures()
        sculptures.forEach { sculpture ->
            assertTrue(
                "${sculpture.id} should have a valid image URL",
                sculpture.imageUrl.startsWith("https://")
            )
        }
    }

    @Test
    fun `getSculptureCount matches list size`() {
        assertEquals(
            SculptureRepository.getAllSculptures().size,
            SculptureRepository.getSculptureCount()
        )
    }
}
