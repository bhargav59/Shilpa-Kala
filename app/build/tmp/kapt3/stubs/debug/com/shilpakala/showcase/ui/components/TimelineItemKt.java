package com.shilpakala.showcase.ui.components;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\b"}, d2 = {"TimelineItem", "", "step", "Lcom/shilpakala/showcase/data/model/TimelineStep;", "isLast", "", "modifier", "Landroidx/compose/ui/Modifier;", "app_debug"})
public final class TimelineItemKt {
    
    /**
     * A single step in the vertical creation timeline.
     *
     * Visual structure:
     * ┌─────┬────────────────────────────────────┐
     * │  ●  │  Step Title                         │
     * │  │  │  Description text...                │
     * │  │  │  [Image]                            │
     * │  │  │  Day X                              │
     * │  │  │                                     │
     * └─────┴────────────────────────────────────┘
     *
     * The left side has a connected vertical line with a numbered circle.
     */
    @kotlin.OptIn(markerClass = {com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi.class})
    @androidx.compose.runtime.Composable()
    public static final void TimelineItem(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.data.model.TimelineStep step, boolean isLast, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}