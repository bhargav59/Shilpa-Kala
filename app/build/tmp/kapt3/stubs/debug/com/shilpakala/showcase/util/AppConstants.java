package com.shilpakala.showcase.util;

/**
 * App-wide constants for Shilpa-Kala Showcase.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/shilpakala/showcase/util/AppConstants;", "", "()V", "APP_NAME", "", "ARTISAN_PHONE", "app_debug"})
public final class AppConstants {
    
    /**
     * Target phone number for WhatsApp inquiries.
     * Format: International format without '+' or spaces (e.g., "919876543210").
     * Update this with the real artisan's phone number before distribution.
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ARTISAN_PHONE = "919741909314";
    
    /**
     * App name for messages
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String APP_NAME = "Shilpa-Kala Showcase";
    @org.jetbrains.annotations.NotNull()
    public static final com.shilpakala.showcase.util.AppConstants INSTANCE = null;
    
    private AppConstants() {
        super();
    }
}