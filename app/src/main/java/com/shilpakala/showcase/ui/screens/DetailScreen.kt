package com.shilpakala.showcase.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Style
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.shilpakala.showcase.data.repository.SculptureRepository
import com.shilpakala.showcase.ui.components.EnquireButton
import com.shilpakala.showcase.ui.theme.AvailableGreen
import com.shilpakala.showcase.ui.theme.Gold60
import com.shilpakala.showcase.ui.theme.Gold80
import com.shilpakala.showcase.ui.theme.IvoryDim
import com.shilpakala.showcase.ui.theme.SoldRed
import com.shilpakala.showcase.util.WhatsAppHelper

/**
 * Detail screen showing a full sculpture with zoomable image,
 * metadata, and action buttons (View Journey + Enquire).
 *
 * @param sculptureId Product ID (e.g., "SKS-001")
 * @param onBack Navigate back
 * @param onViewTimeline Navigate to the creation timeline
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalGlideComposeApi::class)
@Composable
fun DetailScreen(
    sculptureId: String,
    onBack: () -> Unit,
    onViewTimeline: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val sculpture = remember { SculptureRepository.getSculptureById(sculptureId) }
    val context = LocalContext.current

    if (sculpture == null) {
        // Fallback if sculpture not found
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Sculpture not found", color = MaterialTheme.colorScheme.error)
        }
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
        ) {
            // Fix for Wikimedia image loading
            val glideUrl = remember(sculpture.imageUrl) {
                com.bumptech.glide.load.model.GlideUrl(
                    sculpture.imageUrl,
                    com.bumptech.glide.load.model.LazyHeaders.Builder()
                        .addHeader("User-Agent", "ShilpaKalaApp/1.0 (Android)")
                        .build()
                )
            }
            
            // ── Hero Image (tappable for zoom) ──
            Box {
                GlideImage(
                    model = glideUrl,
                    contentDescription = sculpture.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(0.8f)
                )
                // Gradient overlay at bottom
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    MaterialTheme.colorScheme.background
                                )
                            )
                        )
                )
                // Zoom hint
                Text(
                    text = "Pinch to zoom · Double-tap to reset",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.6f),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 8.dp)
                )
            }

            // ── Sculpture Info ──
            Column(
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {
                // Name & ID
                Text(
                    text = sculpture.name,
                    style = MaterialTheme.typography.displayMedium,
                    color = Gold80
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = sculpture.id,
                        style = MaterialTheme.typography.labelMedium,
                        color = IvoryDim
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    // Availability badge
                    Box(
                        modifier = Modifier
                            .background(
                                color = if (sculpture.isAvailable)
                                    AvailableGreen.copy(alpha = 0.15f)
                                else SoldRed.copy(alpha = 0.15f),
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = if (sculpture.isAvailable) "Available" else "Sold",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (sculpture.isAvailable) AvailableGreen else SoldRed
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Price
                Text(
                    text = sculpture.price,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Gold60
                )

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Spacer(modifier = Modifier.height(16.dp))

                // Description
                Text(
                    text = sculpture.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 26.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // ── Metadata Grid ──
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    MetadataItem(
                        icon = Icons.Filled.Palette,
                        label = "Material",
                        value = sculpture.material,
                        modifier = Modifier.weight(1f)
                    )
                    MetadataItem(
                        icon = Icons.Filled.Straighten,
                        label = "Dimensions",
                        value = sculpture.dimensions,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    MetadataItem(
                        icon = Icons.Filled.Style,
                        label = "Style",
                        value = sculpture.style,
                        modifier = Modifier.weight(1f)
                    )
                    MetadataItem(
                        icon = Icons.Filled.Person,
                        label = "Artist",
                        value = sculpture.artist,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ── Action Buttons ──
                // View Journey button (only if timeline exists)
                if (sculpture.timelineSteps.isNotEmpty()) {
                    TextButton(
                        onClick = { onViewTimeline(sculpture.id) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .background(
                                Gold60.copy(alpha = 0.1f),
                                RoundedCornerShape(12.dp)
                            )
                    ) {
                        Text(
                            text = "VIEW CREATION JOURNEY →",
                            style = MaterialTheme.typography.labelLarge,
                            color = Gold60,
                            letterSpacing = 2.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // WhatsApp Enquire button
                EnquireButton(
                    onClick = {
                        WhatsAppHelper.sendEnquiry(context, sculpture)
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

/**
 * A metadata display item with icon, label, and value.
 */
@Composable
private fun MetadataItem(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Gold60,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = IvoryDim
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
