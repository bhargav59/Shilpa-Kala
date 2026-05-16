package com.shilpakala.showcase.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.shilpakala.showcase.data.model.HeritageStyle
import com.shilpakala.showcase.data.repository.SculptureRepository
import com.shilpakala.showcase.ui.theme.Gold60
import com.shilpakala.showcase.ui.theme.Gold80
import com.shilpakala.showcase.ui.theme.GalleryCardGray
import com.shilpakala.showcase.ui.theme.IvoryDim

/**
 * Heritage screen with rich content about traditional carving styles.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeritageScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val styles = remember { SculptureRepository.getHeritageStyles() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Heritage", style = MaterialTheme.typography.titleMedium, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            // Header
            Text("The Living Heritage\nof Indian Stone Carving", style = MaterialTheme.typography.displaySmall, color = Gold80)
            Spacer(Modifier.height(8.dp))
            Text(
                "Thousands of years of tradition, passed from master to apprentice through unbroken lineages of Shilpis.",
                style = MaterialTheme.typography.bodyLarge, color = IvoryDim, fontStyle = FontStyle.Italic, lineHeight = 24.sp
            )
            Spacer(Modifier.height(24.dp))

            // Style cards
            styles.forEachIndexed { index, style ->
                HeritageStyleCard(style = style)
                if (index < styles.lastIndex) {
                    Spacer(Modifier.height(20.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                    Spacer(Modifier.height(20.dp))
                }
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class, ExperimentalLayoutApi::class)
@Composable
private fun HeritageStyleCard(style: HeritageStyle) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = GalleryCardGray),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            // Hero image with overlay
            Box {
                // Fix for Wikimedia image loading
                val glideUrl = androidx.compose.runtime.remember(style.imageUrl) {
                    com.bumptech.glide.load.model.GlideUrl(
                        style.imageUrl,
                        com.bumptech.glide.load.model.LazyHeaders.Builder()
                            .addHeader("User-Agent", "ShilpaKalaApp/1.0 (Android)")
                            .build()
                    )
                }
                GlideImage(
                    model = glideUrl,
                    contentDescription = style.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f).clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                )
                Box(
                    modifier = Modifier.fillMaxWidth().height(80.dp).align(Alignment.BottomCenter)
                        .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))))
                )
                Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                    Text(style.name, style = MaterialTheme.typography.headlineLarge, color = Gold80)
                    Text("${style.origin} · ${style.period}", style = MaterialTheme.typography.labelMedium, color = Gold60)
                }
            }

            // Content
            Column(modifier = Modifier.padding(16.dp)) {
                Text(style.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 22.sp)
                Spacer(Modifier.height(16.dp))
                Text("KEY CHARACTERISTICS", style = MaterialTheme.typography.labelLarge, color = Gold60, letterSpacing = 2.sp)
                Spacer(Modifier.height(8.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    style.characteristics.forEach { trait ->
                        Text(
                            text = "• $trait",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.surfaceContainer, RoundedCornerShape(6.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}
