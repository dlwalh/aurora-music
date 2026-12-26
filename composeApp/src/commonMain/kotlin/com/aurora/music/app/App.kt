package com.aurora.music.app

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aurora.music.core.theme.AuroraPalette

@Composable
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = AuroraPalette.DeepBackground) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(ColorStops.Purple, ColorStops.Blue, AuroraPalette.DeepBackground)
                        )
                    )
                    .padding(20.dp)
            ) {
                Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    GlassPanel(modifier = Modifier.size(width = 220.dp, height = 620.dp)) {
                        Text("AURORA", color = AuroraPalette.TextPrimary, fontSize = 20.sp)
                        Spacer(Modifier.height(28.dp))
                        listOf("Home", "Search", "Explore", "Library", "Settings").forEach {
                            Text(it, color = AuroraPalette.TextSecondary, modifier = Modifier.padding(vertical = 12.dp))
                        }
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(18.dp)) {
                        GlassPanel(modifier = Modifier.fillMaxWidth()) {
                            Text("Good evening", color = AuroraPalette.TextSecondary)
                            Text("Find your next favorite.", color = AuroraPalette.TextPrimary, fontSize = 30.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Aurora Music · YouTube catalog", color = AuroraPalette.TextSecondary)
                        }
                        GlassPanel(modifier = Modifier.weight(1f).fillMaxWidth()) {
                            Text("Made for you", color = AuroraPalette.TextPrimary, fontSize = 22.sp)
                            Spacer(Modifier.height(14.dp))
                            Text("Your music discovery space is ready.", color = AuroraPalette.TextSecondary)
                            Text("Next: connect catalog search and the supported player surface.", color = AuroraPalette.TextSecondary)
                        }
                        GlassPanel(modifier = Modifier.fillMaxWidth()) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(44.dp).background(ColorStops.Purple, RoundedCornerShape(12.dp)))
                                Column(Modifier.padding(start = 12.dp).weight(1f)) {
                                    Text("Nothing playing", color = AuroraPalette.TextPrimary)
                                    Text("Choose a track to begin", color = AuroraPalette.TextSecondary)
                                }
                                Text("PLAYER", color = AuroraPalette.TextSecondary, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GlassPanel(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Column(
        modifier = modifier
            .background(AuroraPalette.GlassSurface, RoundedCornerShape(24.dp))
            .border(1.dp, AuroraPalette.Border, RoundedCornerShape(24.dp))
            .padding(20.dp),
        content = { content() }
    )
}

private object ColorStops {
    val Purple = androidx.compose.ui.graphics.Color(0xFF33245E)
    val Blue = androidx.compose.ui.graphics.Color(0xFF182D49)
}
