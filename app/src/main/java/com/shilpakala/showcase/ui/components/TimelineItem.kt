package com.shilpakala.showcase.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.shilpakala.showcase.data.model.TimelineStep
import com.shilpakala.showcase.ui.theme.Gold60
import com.shilpakala.showcase.ui.theme.GalleryMediumGray
import com.shilpakala.showcase.ui.theme.IvoryDim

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
@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun TimelineItem(
    step: TimelineStep,
    isLast: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min),
    ) {
        // ── Left: Timeline connector ──
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(40.dp)
        ) {
            // Numbered circle
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Gold60)
            ) {
                Text(
                    text = step.stepNumber.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            // Connecting line (except for last item)
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(Gold60.copy(alpha = 0.3f))
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        // ── Right: Content ──
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 24.dp)
        ) {
            // Step title
            Text(
                text = step.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Description
            Text(
                text = step.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Fix for Wikimedia image loading
            val glideUrl = androidx.compose.runtime.remember(step.imageUrl) {
                com.bumptech.glide.load.model.GlideUrl(
                    step.imageUrl,
                    com.bumptech.glide.load.model.LazyHeaders.Builder()
                        .addHeader("User-Agent", "ShilpaKalaApp/1.0 (Android)")
                        .build()
                )
            }

            // Step image
            GlideImage(
                model = glideUrl,
                contentDescription = step.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Day counter
            Text(
                text = "Day ${step.daysElapsed}",
                style = MaterialTheme.typography.labelMedium,
                color = IvoryDim,
                fontStyle = FontStyle.Italic
            )
        }
    }
}
