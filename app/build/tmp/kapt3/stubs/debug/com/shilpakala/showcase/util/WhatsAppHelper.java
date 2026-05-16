package com.shilpakala.showcase.util;

/**
 * Helper for launching WhatsApp with a pre-formatted inquiry message.
 *
 * Uses the wa.me URL scheme which works reliably across Android versions
 * and doesn't require the WhatsApp package to be explicitly declared
 * (though we do declare it in the manifest for Android 11+ visibility).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\f"}, d2 = {"Lcom/shilpakala/showcase/util/WhatsAppHelper;", "", "()V", "buildInquiryMessage", "", "sculpture", "Lcom/shilpakala/showcase/data/model/Sculpture;", "generateUrl", "sendEnquiry", "", "context", "Landroid/content/Context;", "app_debug"})
public final class WhatsAppHelper {
    @org.jetbrains.annotations.NotNull()
    public static final com.shilpakala.showcase.util.WhatsAppHelper INSTANCE = null;
    
    private WhatsAppHelper() {
        super();
    }
    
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
    public final void sendEnquiry(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.data.model.Sculpture sculpture) {
    }
    
    /**
     * Builds a professional, pre-formatted inquiry message.
     *
     * @param sculpture The sculpture being inquired about
     * @return Formatted message string
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String buildInquiryMessage(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.data.model.Sculpture sculpture) {
        return null;
    }
    
    /**
     * Generates the WhatsApp URL for a given sculpture.
     * Useful for testing without actually launching an intent.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String generateUrl(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.data.model.Sculpture sculpture) {
        return null;
    }
}