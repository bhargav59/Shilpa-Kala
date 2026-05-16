package com.shilpakala.showcase.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a*\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tH\u0003\u00a8\u0006\u000f"}, d2 = {"DetailScreen", "", "sculptureId", "", "onBack", "Lkotlin/Function0;", "onViewTimeline", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "MetadataItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "value", "app_debug"})
public final class DetailScreenKt {
    
    /**
     * Detail screen showing a full sculpture with zoomable image,
     * metadata, and action buttons (View Journey + Enquire).
     *
     * @param sculptureId Product ID (e.g., "SKS-001")
     * @param onBack Navigate back
     * @param onViewTimeline Navigate to the creation timeline
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class, com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi.class})
    @androidx.compose.runtime.Composable()
    public static final void DetailScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String sculptureId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onViewTimeline, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    /**
     * A metadata display item with icon, label, and value.
     */
    @androidx.compose.runtime.Composable()
    private static final void MetadataItem(androidx.compose.ui.graphics.vector.ImageVector icon, java.lang.String label, java.lang.String value, androidx.compose.ui.Modifier modifier) {
    }
}