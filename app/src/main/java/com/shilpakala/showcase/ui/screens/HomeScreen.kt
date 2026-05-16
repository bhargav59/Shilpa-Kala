package com.shilpakala.showcase.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shilpakala.showcase.data.model.Sculpture
import com.shilpakala.showcase.data.repository.SculptureRepository
import com.shilpakala.showcase.ui.components.SculptureCard
import com.shilpakala.showcase.ui.theme.Gold60
import com.shilpakala.showcase.ui.theme.Gold80
import com.shilpakala.showcase.ui.theme.IvoryDim

/**
 * Home screen — the main gallery grid.
 *
 * Features:
 * - Elegant hero header with app branding
 * - Staggered grid gallery of 22 sculptures
 * - Smooth fade-in animation on load
 * - Handles 20+ images without lag via Glide caching
 */
@Composable
fun HomeScreen(
    onSculptureClick: (String) -> Unit,
    onHeritageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sculptures = remember { SculptureRepository.getAllSculptures() }

    // Fade-in animation
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 800),
        label = "home_fade"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .alpha(alpha)
    ) {
        // ── Hero Header ──
        HeroHeader(onHeritageClick = onHeritageClick)

        // ── Gallery Grid ──
        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Fixed(2),
            contentPadding = PaddingValues(12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalItemSpacing = 10.dp,
            modifier = Modifier.fillMaxSize()
        ) {
            items(
                items = sculptures,
                key = { it.id }
            ) { sculpture ->
                SculptureCard(
                    sculpture = sculpture,
                    onClick = { onSculptureClick(sculpture.id) }
                )
            }
        }
    }
}

/**
 * Elegant hero header with gradient background and branding.
 */
@Composable
private fun HeroHeader(
    onHeritageClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Gold60.copy(alpha = 0.15f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // App name
            Text(
                text = "शिल्प-कला",
                style = MaterialTheme.typography.displayLarge,
                color = Gold80,
                textAlign = TextAlign.Center,
                letterSpacing = 2.sp
            )
            Text(
                text = "SHILPA-KALA SHOWCASE",
                style = MaterialTheme.typography.labelLarge,
                color = Gold60,
                textAlign = TextAlign.Center,
                letterSpacing = 4.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Ancient Art · Modern Gallery",
                style = MaterialTheme.typography.bodySmall,
                color = IvoryDim,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Heritage link
            Text(
                text = "EXPLORE HERITAGE →",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                ),
                color = Gold60.copy(alpha = 0.8f),
                modifier = Modifier
                    .clickable { onHeritageClick() }
                    .padding(vertical = 4.dp)
                    .background(
                        Gold60.copy(alpha = 0.1f),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }
    }
}
