package com.shilpakala.showcase.ui.components;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0007"}, d2 = {"ZoomableImage", "", "imageUrl", "", "contentDescription", "modifier", "Landroidx/compose/ui/Modifier;", "app_debug"})
public final class ZoomableImageKt {
    
    /**
     * A zoomable image composable with pinch-to-zoom, pan, and double-tap-to-reset.
     *
     * Supports:
     * - Pinch gesture to zoom from 1x to 5x
     * - Pan/drag when zoomed in
     * - Double-tap to toggle between 1x and 3x zoom
     * - Clamped boundaries to prevent the image from flying off screen
     *
     * Uses Compose's native [detectTransformGestures] — no external library needed.
     *
     * @param imageUrl URL of the image to load via Glide
     * @param contentDescription Accessibility description
     * @param modifier Modifier for the container
     */
    @kotlin.OptIn(markerClass = {com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi.class})
    @androidx.compose.runtime.Composable()
    public static final void ZoomableImage(@org.jetbrains.annotations.NotNull()
    java.lang.String imageUrl, @org.jetbrains.annotations.NotNull()
    java.lang.String contentDescription, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}