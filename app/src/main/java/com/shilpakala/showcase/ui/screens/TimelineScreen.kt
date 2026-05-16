package com.shilpakala.showcase.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import com.shilpakala.showcase.data.repository.SculptureRepository
import com.shilpakala.showcase.ui.components.TimelineItem
import com.shilpakala.showcase.ui.theme.Gold60
import com.shilpakala.showcase.ui.theme.Gold80
import com.shilpakala.showcase.ui.theme.IvoryDim

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(
    sculptureId: String,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sculpture = remember { SculptureRepository.getSculptureById(sculptureId) }
    val steps = sculpture?.timelineSteps ?: emptyList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Creation Journey", style = MaterialTheme.typography.titleMedium, color = Color.White)
                },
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
            if (sculpture != null) {
                Text(sculpture.name, style = MaterialTheme.typography.displaySmall, color = Gold80)
                Spacer(Modifier.height(4.dp))
                Text(
                    "From raw ${sculpture.material.lowercase()} to a finished masterpiece",
                    style = MaterialTheme.typography.bodyMedium, color = IvoryDim, fontStyle = FontStyle.Italic
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "${steps.size} stages · ${steps.lastOrNull()?.daysElapsed ?: 0} days",
                    style = MaterialTheme.typography.labelMedium, color = Gold60
                )
            }
            Spacer(Modifier.height(24.dp))
            steps.forEachIndexed { index, step ->
                TimelineItem(step = step, isLast = index == steps.lastIndex)
            }
            Spacer(Modifier.height(32.dp))
        }
    }
}
