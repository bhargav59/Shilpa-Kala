package com.shilpakala.showcase.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.shilpakala.showcase.data.model.Sculpture
import java.net.URLEncoder

/**
 * Helper for launching WhatsApp with a pre-formatted inquiry message.
 *
 * Uses the wa.me URL scheme which works reliably across Android versions
 * and doesn't require the WhatsApp package to be explicitly declared
 * (though we do declare it in the manifest for Android 11+ visibility).
 */
object WhatsAppHelper {

    /**
     * Launches WhatsApp with a pre-filled inquiry message for the given sculpture.
     *
     * The message includes:
     * - Product ID (for traceability)
     * - Sculpture name
     * - Material and style
     * - A polite inquiry template
     *
     * @param context Android context for starting the intent
     * @param sculpture The sculpture the user wants to inquire about
     */
    fun sendEnquiry(context: Context, sculpture: Sculpture) {
        val message = buildInquiryMessage(sculpture)
        val encodedMessage = URLEncoder.encode(message, "UTF-8")
        val url = "https://wa.me/${AppConstants.ARTISAN_PHONE}?text=$encodedMessage"

        try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse(url)
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "WhatsApp is not installed on this device",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    /**
     * Builds a professional, pre-formatted inquiry message.
     *
     * @param sculpture The sculpture being inquired about
     * @return Formatted message string
     */
    fun buildInquiryMessage(sculpture: Sculpture): String {
        return """
            |🙏 Namaste!
            |
            |I am interested in the following sculpture from Shilpa-Kala Showcase:
            |
            |📦 Product ID: ${sculpture.id}
            |🗿 Name: ${sculpture.name}
            |🪨 Material: ${sculpture.material}
            |🎨 Style: ${sculpture.style}
            |📏 Dimensions: ${sculpture.dimensions}
            |💰 Listed Price: ${sculpture.price}
            |
            |Could you please share:
            |• Current availability and pricing
            |• Shipping options and timeline
            |• Customization possibilities
            |
            |Thank you! 🙏
        """.trimMargin()
    }

    /**
     * Generates the WhatsApp URL for a given sculpture.
     * Useful for testing without actually launching an intent.
     */
    fun generateUrl(sculpture: Sculpture): String {
        val message = buildInquiryMessage(sculpture)
        val encodedMessage = URLEncoder.encode(message, "UTF-8")
        return "https://wa.me/${AppConstants.ARTISAN_PHONE}?text=$encodedMessage"
    }
}
