package com.shilpakala.showcase.util

import com.shilpakala.showcase.data.model.Sculpture
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for [WhatsAppHelper].
 *
 * Verifies the inquiry message contains the product ID
 * as required by the PRD success criteria.
 */
class WhatsAppHelperTest {

    private val testSculpture = Sculpture(
        id = "SKS-TEST",
        name = "Test Sculpture",
        description = "A test sculpture",
        imageUrl = "https://example.com/test.jpg",
        material = "Test Stone",
        dimensions = "10\" × 10\" × 10\"",
        price = "₹10,000",
        artist = "Test Shilpi",
        style = "Test Style"
    )

    @Test
    fun `inquiry message contains product ID`() {
        val message = WhatsAppHelper.buildInquiryMessage(testSculpture)
        assertTrue(
            "Message must contain product ID 'SKS-TEST'",
            message.contains("SKS-TEST")
        )
    }

    @Test
    fun `inquiry message contains sculpture name`() {
        val message = WhatsAppHelper.buildInquiryMessage(testSculpture)
        assertTrue(
            "Message must contain sculpture name",
            message.contains("Test Sculpture")
        )
    }

    @Test
    fun `inquiry message contains material and style`() {
        val message = WhatsAppHelper.buildInquiryMessage(testSculpture)
        assertTrue("Message must contain material", message.contains("Test Stone"))
        assertTrue("Message must contain style", message.contains("Test Style"))
    }

    @Test
    fun `generated URL starts with wa-me`() {
        val url = WhatsAppHelper.generateUrl(testSculpture)
        assertTrue("URL must use wa.me scheme", url.startsWith("https://wa.me/"))
    }

    @Test
    fun `generated URL contains phone number`() {
        val url = WhatsAppHelper.generateUrl(testSculpture)
        assertTrue(
            "URL must contain the artisan phone number",
            url.contains(AppConstants.ARTISAN_PHONE)
        )
    }

    @Test
    fun `generated URL contains encoded text parameter`() {
        val url = WhatsAppHelper.generateUrl(testSculpture)
        assertTrue("URL must contain text parameter", url.contains("?text="))
    }

    @Test
    fun `message is not empty`() {
        val message = WhatsAppHelper.buildInquiryMessage(testSculpture)
        assertFalse("Message should not be empty", message.isBlank())
    }
}
