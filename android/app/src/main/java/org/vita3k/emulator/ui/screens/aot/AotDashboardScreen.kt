package org.vita3k.emulator.ui.screens.aot

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Gamepad
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.vita3k.emulator.data.AotGameCatalog
import org.vita3k.emulator.data.AppInfo

private val AotBackground = Color(0xFF090D13)
private val AotPanel = Color(0xFF151E29)
private val AotPanelHighlight = Color(0xFF202D3A)
private val AotText = Color(0xFFF1F3F5)
private val AotMuted = Color(0xFF9AA8B5)
private val AotSteel = Color(0xFF8EA7B8)
private val AotRed = Color(0xFFB94B4B)
private val AotGold = Color(0xFFC4A66B)
private val AotGreen = Color(0xFF65B98A)

@Composable
fun AotDashboardScreen(
    game: AppInfo?,
    installedRegionCount: Int,
    initialized: Boolean,
    loading: Boolean,
    firmwareReady: Boolean,
    appVersion: String,
    onLaunchGame: (AppInfo) -> Unit,
    onInstallGame: () -> Unit,
    onInstallFirmware: () -> Unit,
    onOpenGameSettings: (AppInfo) -> Unit,
    onOpenControls: (AppInfo) -> Unit,
    onOpenEmulatorSettings: () -> Unit,
    onRefresh: () -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF101A25), AotBackground, Color(0xFF070A0F))
                )
            )
    ) {
        val wideLayout = maxWidth >= 760.dp
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = if (wideLayout) 28.dp else 18.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "AOT",
                        color = AotText,
                        fontSize = 29.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 4.sp
                    )
                    Text(
                        text = "VITA  /  WINGS OF FREEDOM EDITION",
                        color = AotGold,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.4.sp
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onRefresh, enabled = !loading) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Refresh game detection",
                        tint = AotSteel
                    )
                }
                IconButton(onClick = onOpenEmulatorSettings) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Emulator settings",
                        tint = AotSteel
                    )
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = AotGold.copy(alpha = 0.10f),
                shape = RoundedCornerShape(5.dp),
                border = BorderStroke(1.dp, AotGold.copy(alpha = 0.28f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 13.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        Modifier
                            .size(7.dp)
                            .clip(RoundedCornerShape(50))
                            .background(AotGold)
                    )
                    Text(
                        text = "SINGLE-GAME BUILD  •  PLAYSTATION VITA EMULATION",
                        color = AotGold,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.65.sp
                    )
                }
            }

            if (wideLayout) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(18.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    GameFeatureCard(
                        game = game,
                        installedRegionCount = installedRegionCount,
                        initialized = initialized,
                        loading = loading,
                        firmwareReady = firmwareReady,
                        modifier = Modifier.weight(1.22f)
                    )
                    ActionPanel(
                        game = game,
                        initialized = initialized,
                        loading = loading,
                        firmwareReady = firmwareReady,
                        onLaunchGame = onLaunchGame,
                        onInstallGame = onInstallGame,
                        onInstallFirmware = onInstallFirmware,
                        onOpenGameSettings = onOpenGameSettings,
                        onOpenControls = onOpenControls,
                        modifier = Modifier.weight(0.88f)
                    )
                }
            } else {
                GameFeatureCard(
                    game = game,
                    installedRegionCount = installedRegionCount,
                    initialized = initialized,
                    loading = loading,
                    firmwareReady = firmwareReady,
                    modifier = Modifier.fillMaxWidth()
                )
                ActionPanel(
                    game = game,
                    initialized = initialized,
                    loading = loading,
                    firmwareReady = firmwareReady,
                    onLaunchGame = onLaunchGame,
                    onInstallGame = onInstallGame,
                    onInstallFirmware = onInstallFirmware,
                    onOpenGameSettings = onOpenGameSettings,
                    onOpenControls = onOpenControls,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            RuntimeInfoPanel(
                appVersion = appVersion,
                initialized = initialized,
                firmwareReady = firmwareReady
            )

            Text(
                text = "Only A.O.T. Wings of Freedom regional packages are shown here. Other installed Vita titles are kept by the emulator but hidden from this focused dashboard.",
                color = AotMuted,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                modifier = Modifier.padding(horizontal = 3.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
private fun GameFeatureCard(
    game: AppInfo?,
    installedRegionCount: Int,
    initialized: Boolean,
    loading: Boolean,
    firmwareReady: Boolean,
    modifier: Modifier = Modifier
) {
    val readyToLaunch = game != null && initialized && firmwareReady && !loading
    val statusColor = when {
        readyToLaunch -> AotGreen
        loading || !initialized || (game != null && !firmwareReady) -> AotGold
        else -> AotRed
    }

    Surface(
        modifier = modifier.heightIn(min = 290.dp),
        shape = RoundedCornerShape(24.dp),
        color = AotPanel,
        border = BorderStroke(1.dp, AotSteel.copy(alpha = 0.22f)),
        shadowElevation = 3.dp
    ) {
        Box {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color(0xFF263A4A).copy(alpha = 0.86f),
                                AotPanel.copy(alpha = 0.96f),
                                Color(0xFF171D27)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            text = "THE SCOUT REGIMENT",
                            color = AotGold,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.7.sp
                        )
                        Text(
                            text = "WINGS OF\nFREEDOM",
                            color = AotText,
                            fontSize = 31.sp,
                            lineHeight = 34.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.6.sp
                        )
                        Text(
                            text = "A.O.T.  /  ATTACK ON TITAN",
                            color = AotSteel,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            letterSpacing = 1.0.sp
                        )
                    }
                    if (game?.iconFile != null) {
                        AsyncImage(
                            model = game.iconFile,
                            contentDescription = "Installed game icon",
                            modifier = Modifier
                                .size(82.dp)
                                .clip(RoundedCornerShape(14.dp))
                        )
                    } else {
                        EmblemPlaceholder()
                    }
                }

                Surface(
                    color = statusColor.copy(alpha = 0.13f),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, statusColor.copy(alpha = 0.48f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            Modifier
                                .size(7.dp)
                                .clip(RoundedCornerShape(50))
                                .background(statusColor)
                        )
                        Text(
                            text = when {
                                loading -> "CHECKING GAME DATA…"
                                !initialized -> "EMULATOR SETUP REQUIRED"
                                game == null -> "GAME DATA NOT FOUND"
                                !firmwareReady -> "FIRMWARE REQUIRED"
                                else -> "GAME INSTALLED  /  READY TO LAUNCH"
                            },
                            color = statusColor,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.55.sp
                        )
                    }
                }

                if (game != null) {
                    Text(
                        text = game.title.ifBlank { AotGameCatalog.GAME_TITLE },
                        color = AotText,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MetadataPill("TITLE ID", game.titleId, modifier = Modifier.weight(1f))
                        MetadataPill(
                            "REGION",
                            AotGameCatalog.regionFor(game.titleId),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (installedRegionCount > 1) {
                        Text(
                            text = "$installedRegionCount supported regional copies detected. The most recently played copy is selected.",
                            color = AotMuted,
                            fontSize = 10.sp,
                            lineHeight = 14.sp
                        )
                    }
                } else {
                    Text(
                        text = "Import your legally obtained A.O.T. Wings of Freedom Vita package to add the game to this dashboard.",
                        color = AotMuted,
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }

                if (!firmwareReady) {
                    Text(
                        text = "PS Vita firmware components are missing. Install the required firmware before launching the game.",
                        color = AotGold,
                        fontSize = 11.sp,
                        lineHeight = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun ActionPanel(
    game: AppInfo?,
    initialized: Boolean,
    loading: Boolean,
    firmwareReady: Boolean,
    onLaunchGame: (AppInfo) -> Unit,
    onInstallGame: () -> Unit,
    onInstallFirmware: () -> Unit,
    onOpenGameSettings: (AppInfo) -> Unit,
    onOpenControls: (AppInfo) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = Color(0xFF101720),
        border = BorderStroke(1.dp, AotSteel.copy(alpha = 0.18f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "MISSION CONTROL",
                color = AotGold,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.7.sp
            )
            Text(
                text = "Launch and configure your game.",
                color = AotMuted,
                fontSize = 12.sp
            )

            Button(
                onClick = { game?.let(onLaunchGame) },
                enabled = game != null && initialized && firmwareReady && !loading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(13.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AotRed,
                    contentColor = Color.White,
                    disabledContainerColor = AotRed.copy(alpha = 0.24f),
                    disabledContentColor = AotMuted
                )
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null)
                Spacer(Modifier.width(9.dp))
                Text(
                    text = if (game == null) "GAME NOT INSTALLED" else "START GAME",
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }

            if (game == null) {
                OutlinedButton(
                    onClick = onInstallGame,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(13.dp),
                    border = BorderStroke(1.dp, AotGold.copy(alpha = 0.65f))
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, tint = AotGold)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "IMPORT GAME PACKAGE",
                        color = AotText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            } else {
                OutlinedButton(
                    onClick = { onOpenGameSettings(game) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(13.dp),
                    border = BorderStroke(1.dp, AotSteel.copy(alpha = 0.55f))
                ) {
                    Icon(Icons.Default.Build, contentDescription = null, tint = AotSteel)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "GAME GRAPHICS & PROFILE",
                        color = AotText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
                OutlinedButton(
                    onClick = { onOpenControls(game) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(13.dp),
                    border = BorderStroke(1.dp, AotGold.copy(alpha = 0.65f))
                ) {
                    Icon(Icons.Default.Gamepad, contentDescription = null, tint = AotGold)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "ODM CONTROLS LAYOUT",
                        color = AotText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            if (!firmwareReady) {
                OutlinedButton(
                    onClick = onInstallFirmware,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(13.dp),
                    border = BorderStroke(1.dp, AotGold.copy(alpha = 0.65f))
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, tint = AotGold)
                    Spacer(Modifier.width(8.dp))
                    Text(
                        "INSTALL PS VITA FIRMWARE",
                        color = AotGold,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    )
                }
            }

            Text(
                text = if (game == null) {
                    "Supported regions are detected automatically after installation."
                } else {
                    "Game-specific changes are saved to this region's Vita title ID. Global emulator settings remain separate."
                },
                color = AotMuted,
                fontSize = 10.sp,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
private fun RuntimeInfoPanel(
    appVersion: String,
    initialized: Boolean,
    firmwareReady: Boolean
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = AotPanel.copy(alpha = 0.76f),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, AotSteel.copy(alpha = 0.13f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("EMULATOR CORE", color = AotMuted, fontSize = 9.sp, letterSpacing = 1.sp)
                Text(
                    text = appVersion.ifBlank { "Vita3K" },
                    color = AotText,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("INITIALIZATION", color = AotMuted, fontSize = 9.sp, letterSpacing = 1.sp)
                Text(
                    if (initialized) "READY" else "NOT READY",
                    color = if (initialized) AotGreen else AotGold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text("FIRMWARE", color = AotMuted, fontSize = 9.sp, letterSpacing = 1.sp)
                Text(
                    if (firmwareReady) "INSTALLED" else "REQUIRED",
                    color = if (firmwareReady) AotGreen else AotGold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun MetadataPill(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = AotPanelHighlight,
        shape = RoundedCornerShape(7.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(label, color = AotMuted, fontSize = 8.sp, letterSpacing = 0.8.sp)
            Text(
                value,
                color = AotText,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun EmblemPlaceholder() {
    Surface(
        modifier = Modifier.size(82.dp),
        color = Color(0xFF263543),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, AotGold.copy(alpha = 0.55f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "AOT",
                color = AotText,
                fontSize = 21.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.5.sp
            )
        }
    }
}
