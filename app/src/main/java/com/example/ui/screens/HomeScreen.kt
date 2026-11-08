package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AiDifficulty
import com.example.model.AnimatedBackground
import com.example.model.BoardTheme
import com.example.model.GameMode
import com.example.model.PlayerAvatar
import com.example.model.PlayerColor
import com.example.model.PlayerTeam

/**
 * Premium Game Setup Screen for JITU LUDO.
 *
 * Designed with dynamic animated themes, golden borders,
 * glowing electric blue highlights, responsive vertical scrolling, and
 * a docked "START GAME" button that is ALWAYS visible and directly accessible
 * above the system navigation bar across all phone sizes (360x800, 375x812, 412x915).
 */
@Composable
fun HomeScreen(
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    startupMusicEnabled: Boolean = true,
    onToggleSound: () -> Unit,
    onToggleStartupMusic: () -> Unit = {},
    onToggleHaptics: () -> Unit,
    hasSavedGame: Boolean = false,
    onResumeGame: () -> Unit = {},
    selectedDifficulty: AiDifficulty = AiDifficulty.MEDIUM,
    onDifficultySelected: (AiDifficulty) -> Unit = {},
    boardTheme: BoardTheme = BoardTheme.CLASSIC,
    onSetBoardTheme: (BoardTheme) -> Unit = {},
    animatedBackground: AnimatedBackground = AnimatedBackground.ROYAL_PALACE,
    onSetAnimatedBackground: (AnimatedBackground) -> Unit = {},
    savedAvatars: Map<PlayerColor, PlayerAvatar> = emptyMap(),
    onStartGame: (mode: GameMode, playerCount: Int, humanColor: PlayerColor, names: Map<PlayerColor, String>, avatars: Map<PlayerColor, PlayerAvatar>) -> Unit,
    onOpenRules: () -> Unit,
    onOpenStats: () -> Unit,
    onOpenHistory: () -> Unit = {},
    onOpenWebView: () -> Unit,
    onShareGame: () -> Unit,
    onOpenSettings: () -> Unit = {},
    onOpenSkins: () -> Unit = {},
    onOpenProfile: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedMode by remember { mutableStateOf(GameMode.LOCAL_MULTIPLAYER) }
    var playerCount by remember { mutableIntStateOf(2) }
    var humanColor by remember { mutableStateOf(PlayerColor.RED) }
    var showConfirmDiscardDialog by remember { mutableStateOf(false) }
    var avatarPickingColor by remember { mutableStateOf<PlayerColor?>(null) }

    val playerNames = remember {
        mutableStateMapOf(
            PlayerColor.RED to "Player 1",
            PlayerColor.YELLOW to "Player 2",
            PlayerColor.GREEN to "Player 3",
            PlayerColor.BLUE to "Player 4"
        )
    }

    val playerAvatars = remember {
        mutableStateMapOf(
            PlayerColor.RED to (savedAvatars[PlayerColor.RED] ?: PlayerAvatar.KING),
            PlayerColor.YELLOW to (savedAvatars[PlayerColor.YELLOW] ?: PlayerAvatar.LION),
            PlayerColor.GREEN to (savedAvatars[PlayerColor.GREEN] ?: PlayerAvatar.TIGER),
            PlayerColor.BLUE to (savedAvatars[PlayerColor.BLUE] ?: PlayerAvatar.WIZARD)
        )
    }

    val themeColors = animatedBackground.gradientColors
    val bgColors = remember(animatedBackground) {
        if (themeColors.isNotEmpty()) {
            listOf(
                themeColors.getOrElse(0) { Color(0xFF2B140A) },
                themeColors.getOrElse(1) { Color(0xFF1B0B04) },
                themeColors.getOrElse(2) { Color(0xFF140804) },
                Color(0xFF0A0402)
            )
        } else {
            listOf(Color(0xFF2B140A), Color(0xFF1B0B04), Color(0xFF101C12), Color(0xFF0A120D))
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = bgColors))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // =========================================================================
            // SCROLLABLE CONTENT AREA
            // Uses Modifier.weight(1f) so all setup cards fit cleanly or scroll gracefully,
            // while the START GAME button remains pinned and 100% visible at the bottom.
            // =========================================================================
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. REFINED JITU LUDO TITLE PANEL / HERO CARD
                TitleHeroCard()

                // RESUME SAVED GAME BANNER (If an unfinished match is available)
                if (hasSavedGame) {
                    ResumeGameBannerCard(
                        onResumeGame = onResumeGame
                    )
                }

                // PROMINENT HOW TO PLAY – TUTORIAL & RULES CARD
                HowToPlayBannerCard(
                    onOpenRules = onOpenRules
                )

                // 2. SELECT GAME MODE
                GameModeSelectionCard(
                    selectedMode = selectedMode,
                    onModeSelected = { selectedMode = it }
                )

                // AI DIFFICULTY (Only in Vs Computer mode)
                if (selectedMode == GameMode.VS_COMPUTER) {
                    AiDifficultySelectionCard(
                        selectedDifficulty = selectedDifficulty,
                        onDifficultySelected = onDifficultySelected
                    )
                }

                // 3. NUMBER OF PLAYERS / TEAM ROSTER OVERVIEW
                if (selectedMode == GameMode.TEAM_2V2) {
                    TeamOverviewCard()
                } else {
                    PlayerCountSelectionCard(
                        playerCount = playerCount,
                        onCountSelected = { playerCount = it }
                    )
                }

                // 4. CHOOSE YOUR COLOR (Only in Vs Computer mode)
                if (selectedMode == GameMode.VS_COMPUTER) {
                    ColorPickerCard(
                        selectedColor = humanColor,
                        onColorSelected = { humanColor = it }
                    )
                }

                // 5. PLAYER NAMES & AVATARS
                PlayerNamesCard(
                    selectedMode = selectedMode,
                    playerCount = playerCount,
                    humanColor = humanColor,
                    playerNames = playerNames,
                    playerAvatars = playerAvatars,
                    onSelectAvatar = { color -> avatarPickingColor = color }
                )

                // 5b. BOARD & BACKGROUND THEME SELECTION
                BoardThemeSelectionCard(
                    selectedTheme = boardTheme,
                    onThemeSelected = onSetBoardTheme,
                    selectedAnimatedBackground = animatedBackground,
                    onAnimatedBackgroundSelected = onSetAnimatedBackground
                )

                // 6. GAME SETTINGS (Sound, Startup Music & Vibration)
                GameSettingsCard(
                    soundEnabled = soundEnabled,
                    hapticsEnabled = hapticsEnabled,
                    startupMusicEnabled = startupMusicEnabled,
                    onToggleSound = onToggleSound,
                    onToggleStartupMusic = onToggleStartupMusic,
                    onToggleHaptics = onToggleHaptics
                )

                // 7. COMPACT SECONDARY UTILITY BAR (Profile, History, Stats, Skins, Settings, Rules, Share)
                QuickUtilityBar(
                    onOpenProfile = onOpenProfile,
                    onShareGame = onShareGame,
                    onOpenRules = onOpenRules,
                    onOpenStats = onOpenStats,
                    onOpenHistory = onOpenHistory,
                    onOpenSettings = onOpenSettings,
                    onOpenSkins = onOpenSkins
                )

                // Bottom spacer inside scroll container to ensure comfortable clearance
                Spacer(modifier = Modifier.height(16.dp))
            }

            // =========================================================================
            // DOCKED / PINNED BOTTOM CONTAINER FOR ACTIONS
            // Pinned above the Android navigation bar and system safe area so it is
            // ALWAYS visible and easily accessible with the user's thumb without scrolling.
            // =========================================================================
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                color = Color(0xF8150A05),
                shadowElevation = 16.dp,
                border = BorderStroke(1.dp, Color(0xFFB45309).copy(alpha = 0.40f))
            ) {
                if (hasSavedGame) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ResumeGameButton(onClick = onResumeGame)
                        StartGameButton(
                            text = "START NEW GAME",
                            isSecondary = true,
                            onClick = {
                                showConfirmDiscardDialog = true
                            }
                        )
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        StartGameButton(
                            text = "START GAME",
                            isSecondary = false,
                            onClick = {
                                val effectivePlayerCount = if (selectedMode == GameMode.TEAM_2V2) 4 else playerCount
                                onStartGame(selectedMode, effectivePlayerCount, humanColor, playerNames, playerAvatars)
                            }
                        )
                    }
                }
            }
        }
    }

    if (showConfirmDiscardDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDiscardDialog = false },
            icon = {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "Unfinished Match in Progress",
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "You currently have an active unfinished match saved on this device.",
                        color = Color(0xFFE2E8F0),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Starting a new game will replace your current match progress. Would you like to resume your active match or start fresh?",
                        color = Color(0xFFFDE047),
                        fontSize = 12.sp,
                        lineHeight = 17.sp
                    )
                }
            },
            confirmButton = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Option 1: Resume Current Game
                    Button(
                        onClick = {
                            showConfirmDiscardDialog = false
                            onResumeGame()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF16A34A)),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.testTag("resume_saved_game_dialog_button")
                    ) {
                        Text(text = "Resume Game", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
                    }

                    // Option 2: Start New Game
                    Button(
                        onClick = {
                            showConfirmDiscardDialog = false
                            val effectivePlayerCount = if (selectedMode == GameMode.TEAM_2V2) 4 else playerCount
                            onStartGame(selectedMode, effectivePlayerCount, humanColor, playerNames, playerAvatars)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFDC2626)),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.testTag("confirm_discard_and_start_button")
                    ) {
                        Text(text = "Start New Game", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
                    }
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showConfirmDiscardDialog = false },
                    modifier = Modifier.testTag("cancel_discard_and_start_button")
                ) {
                    Text(text = "Cancel", color = Color(0xFF94A3B8))
                }
            },
            containerColor = Color(0xFF1E0E07),
            shape = RoundedCornerShape(18.dp)
        )
    }

    avatarPickingColor?.let { color ->
        val currentAv = playerAvatars[color] ?: PlayerAvatar.KING
        val currentName = playerNames[color] ?: color.title
        AvatarSelectionDialog(
            playerColor = color,
            playerName = currentName,
            currentAvatar = currentAv,
            onAvatarSelected = { avatar ->
                playerAvatars[color] = avatar
                avatarPickingColor = null
            },
            onDismiss = { avatarPickingColor = null }
        )
    }
}

// -----------------------------------------------------------------------------
// 1. Title Hero Card
// -----------------------------------------------------------------------------

@Composable
private fun TitleHeroCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_hero_card"),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(
            width = 2.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color(0xFFFFFBEB), // Pale gold glint
                    Color(0xFFFDE047), // Vibrant gold
                    Color(0xFFF59E0B), // Warm rich amber
                    Color(0xFFB45309), // Burnished bronze
                    Color(0xFFFDE047)  // Vibrant gold
                )
            )
        ),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF26120A)),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF3D1E10), // Warm golden chocolate top
                            Color(0xFF241008), // Rich espresso mid
                            Color(0xFF140804)  // Dark deep brown base
                        )
                    )
                )
                .padding(vertical = 12.dp, horizontal = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Left decorative 3D pawn + die accent
                DecorativePawnsAndDie(
                    color1 = Color(0xFFDC2626), // Red pawn
                    color2 = Color(0xFF059669), // Green pawn
                    dieValue = 6,
                    isLeft = true
                )

                // Center Title & Details
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    // Small golden crown icon
                    GoldenCrownIcon(modifier = Modifier.size(24.dp))

                    Spacer(modifier = Modifier.height(2.dp))

                    // "JITU LUDO" Title
                    Text(
                        text = "JITU LUDO",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp,
                        color = Color(0xFFFFFBEB),
                        style = TextStyle(
                            shadow = androidx.compose.ui.graphics.Shadow(
                                color = Color(0xFF78350F),
                                offset = Offset(0f, 3f),
                                blurRadius = 6f
                            )
                        )
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    // 4 Quadrant Colored Gems (Red, Green, Yellow, Blue)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        listOf(
                            Color(0xFFDC2626), // Red
                            Color(0xFF059669), // Green
                            Color(0xFFEAB308), // Yellow
                            Color(0xFF2563EB)  // Blue
                        ).forEach { gemColor ->
                            Box(
                                modifier = Modifier
                                    .size(12.dp, 8.dp)
                                    .clip(RoundedCornerShape(2.dp))
                                    .background(gemColor)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Classic Board Game • Offline & Smart AI",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFFEF3C7).copy(alpha = 0.85f),
                        letterSpacing = 0.3.sp
                    )
                }

                // Right decorative 3D pawn + die accent
                DecorativePawnsAndDie(
                    color1 = Color(0xFF2563EB), // Blue pawn
                    color2 = Color(0xFFEAB308), // Yellow pawn
                    dieValue = 3,
                    isLeft = false
                )
            }
        }
    }
}

/**
 * Draws miniature decorative 3D pawns and a die matching the reference artwork style.
 */
@Composable
private fun DecorativePawnsAndDie(
    color1: Color,
    color2: Color,
    dieValue: Int,
    isLeft: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.size(width = 38.dp, height = 52.dp)) {
        val w = size.width
        val h = size.height

        val p1Center = if (isLeft) Offset(w * 0.30f, h * 0.32f) else Offset(w * 0.70f, h * 0.32f)
        val p2Center = if (isLeft) Offset(w * 0.75f, h * 0.22f) else Offset(w * 0.25f, h * 0.22f)
        val dieCenter = if (isLeft) Offset(w * 0.52f, h * 0.72f) else Offset(w * 0.48f, h * 0.72f)

        fun drawMiniPawn(center: Offset, color: Color, scale: Float) {
            val r = 6.5f * scale
            // Drop shadow
            drawCircle(Color(0x30000000), radius = r * 1.1f, center = Offset(center.x, center.y + 2f))
            // Body skirt
            drawOval(
                brush = Brush.radialGradient(
                    listOf(color.copy(alpha = 0.9f), color, Color(0xFF0F172A)),
                    center = center,
                    radius = r * 1.6f
                ),
                topLeft = Offset(center.x - r * 1.1f, center.y - r * 0.2f),
                size = Size(r * 2.2f, r * 1.5f)
            )
            // Head
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(Color.White, color, Color(0xFF0F172A)),
                    center = Offset(center.x - r * 0.3f, center.y - r * 0.7f),
                    radius = r * 1.2f
                ),
                radius = r,
                center = Offset(center.x, center.y - r * 0.5f)
            )
            // Glint
            drawCircle(Color.White, radius = r * 0.25f, center = Offset(center.x - r * 0.3f, center.y - r * 0.8f))
        }

        drawMiniPawn(p2Center, color2, scale = 0.9f)
        drawMiniPawn(p1Center, color1, scale = 1.0f)

        // Mini 3D White Die
        val dieSize = 15f
        drawRoundRect(
            brush = Brush.linearGradient(listOf(Color.White, Color(0xFFF1F5F9), Color(0xFFCBD5E1))),
            topLeft = Offset(dieCenter.x - dieSize / 2f, dieCenter.y - dieSize / 2f),
            size = Size(dieSize, dieSize),
            cornerRadius = CornerRadius(3f, 3f)
        )
        // Die outline
        drawRoundRect(
            color = Color(0xFF94A3B8),
            topLeft = Offset(dieCenter.x - dieSize / 2f, dieCenter.y - dieSize / 2f),
            size = Size(dieSize, dieSize),
            cornerRadius = CornerRadius(3f, 3f),
            style = androidx.compose.ui.graphics.drawscope.Stroke(1.2f)
        )
        // Mini Pip
        drawCircle(
            color = if (dieValue == 6) Color(0xFFDC2626) else Color(0xFF1E293B),
            radius = 1.8f,
            center = dieCenter
        )
    }
}

@Composable
private fun GoldenCrownIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.15f, h * 0.82f)
            lineTo(w * 0.10f, h * 0.30f)
            lineTo(w * 0.35f, h * 0.52f)
            lineTo(w * 0.50f, h * 0.18f)
            lineTo(w * 0.65f, h * 0.52f)
            lineTo(w * 0.90f, h * 0.30f)
            lineTo(w * 0.85f, h * 0.82f)
            close()
        }
        drawPath(
            path = path,
            brush = Brush.verticalGradient(
                listOf(Color(0xFFFFFBEB), Color(0xFFFDE047), Color(0xFFF59E0B), Color(0xFFD97706))
            )
        )
        // Crown jewels
        drawCircle(Color(0xFFDC2626), radius = w * 0.06f, center = Offset(w * 0.50f, h * 0.18f))
        drawCircle(Color(0xFF2563EB), radius = w * 0.05f, center = Offset(w * 0.10f, h * 0.30f))
        drawCircle(Color(0xFF2563EB), radius = w * 0.05f, center = Offset(w * 0.90f, h * 0.30f))
    }
}

// -----------------------------------------------------------------------------
// 2. Select Game Mode Card
// -----------------------------------------------------------------------------

@Composable
private fun GameModeSelectionCard(
    selectedMode: GameMode,
    onModeSelected: (GameMode) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.SportsEsports,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "SELECT GAME MODE",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Pass & Play Mode
                ModeCard(
                    title = "Pass & Play",
                    subtitle = "Local Offline",
                    isSelected = selectedMode == GameMode.LOCAL_MULTIPLAYER,
                    onClick = { onModeSelected(GameMode.LOCAL_MULTIPLAYER) },
                    modifier = Modifier.weight(1f),
                    testTag = "mode_pass_and_play",
                    icon = {
                        // 3D White Die Icon
                        Icon(
                            imageVector = Icons.Default.Casino,
                            contentDescription = null,
                            modifier = Modifier.size(30.dp),
                            tint = if (selectedMode == GameMode.LOCAL_MULTIPLAYER) Color.White else Color(0xFF94A3B8)
                        )
                    }
                )

                // Vs Computer Mode
                ModeCard(
                    title = "Vs Computer",
                    subtitle = "Solo vs AI Bots",
                    isSelected = selectedMode == GameMode.VS_COMPUTER,
                    onClick = { onModeSelected(GameMode.VS_COMPUTER) },
                    modifier = Modifier.weight(1f),
                    testTag = "mode_vs_computer",
                    icon = {
                        // 3D Friendly Robot Icon
                        Icon(
                            imageVector = Icons.Default.SmartToy,
                            contentDescription = null,
                            modifier = Modifier.size(30.dp),
                            tint = if (selectedMode == GameMode.VS_COMPUTER) Color.White else Color(0xFF38BDF8)
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 2 vs 2 Team Mode
            ModeCard(
                title = "2 vs 2 TEAM MODE",
                subtitle = "Team A (Red & Yellow) vs Team B (Green & Blue)",
                isSelected = selectedMode == GameMode.TEAM_2V2,
                onClick = { onModeSelected(GameMode.TEAM_2V2) },
                modifier = Modifier.fillMaxWidth(),
                testTag = "mode_team_2v2",
                icon = {
                    Icon(
                        imageVector = Icons.Default.Groups,
                        contentDescription = null,
                        modifier = Modifier.size(30.dp),
                        tint = if (selectedMode == GameMode.TEAM_2V2) Color(0xFFFDE047) else Color(0xFFF59E0B)
                    )
                }
            )
        }
    }
}

@Composable
private fun ModeCard(
    title: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String,
    icon: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (isSelected) {
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF0284C7), // Bright electric blue highlight
                            Color(0xFF0369A1), // Deep rich blue
                            Color(0xFF075985)  // Royal sapphire base
                        )
                    )
                } else {
                    Brush.verticalGradient(
                        listOf(Color(0xFF26130A), Color(0xFF1B0B04))
                    )
                }
            )
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                brush = if (isSelected) {
                    Brush.linearGradient(listOf(Color(0xFF7DD3FC), Color(0xFF0284C7), Color(0xFF38BDF8)))
                } else {
                    Brush.linearGradient(listOf(Color(0xFF78350F).copy(alpha = 0.5f), Color(0xFF451A03).copy(alpha = 0.5f)))
                },
                shape = RoundedCornerShape(14.dp)
            )
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() }
            .padding(vertical = 12.dp, horizontal = 8.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        // Selected indicator checkmark badge at top right
        if (isSelected) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 2.dp, top = 0.dp)
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF0369A1))
                    .border(1.5.dp, Color(0xFFFDE047), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Selected",
                    tint = Color(0xFFFDE047),
                    modifier = Modifier.size(12.dp)
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            icon()

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = if (isSelected) Color.White else Color(0xFFE2E8F0)
            )

            Text(
                text = subtitle,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = if (isSelected) Color(0xFFE0F2FE) else Color(0xFF94A3B8)
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 3. Number of Players Card
// -----------------------------------------------------------------------------

@Composable
private fun PlayerCountSelectionCard(
    playerCount: Int,
    onCountSelected: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Group,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "NUMBER OF PLAYERS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(2, 3, 4).forEach { count ->
                    val isSelected = playerCount == count
                    val countAccentColor = when (count) {
                        2 -> Color(0xFF38BDF8) // Sky blue
                        3 -> Color(0xFFFBBF24) // Warm amber
                        else -> Color(0xFF4ADE80) // Emerald green
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (isSelected) {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF0284C7), Color(0xFF0369A1))
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF26130A), Color(0xFF1B0B04))
                                    )
                                }
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) Color(0xFF38BDF8) else Color(0xFF78350F).copy(alpha = 0.5f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { onCountSelected(count) }
                            .testTag("player_count_$count"),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Group,
                                contentDescription = null,
                                tint = if (isSelected) Color.White else countAccentColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "$count Players",
                                color = if (isSelected) Color.White else Color(0xFFE2E8F0),
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 3b. Team Roster Overview Card (2 vs 2 Team Mode)
// -----------------------------------------------------------------------------

@Composable
private fun TeamOverviewCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("team_mode_overview_card"),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFF59E0B).copy(alpha = 0.7f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF221108)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Groups,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "2 VS 2 TEAM ROSTERS (4 PLAYERS)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Team A card (Red + Yellow)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF38150A)),
                    border = BorderStroke(1.dp, Color(0xFFE11D48).copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "TEAM A",
                            fontWeight = FontWeight.Black,
                            color = Color(0xFFFBBF24),
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(Color(0xFFDC2626)))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Red", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text(" + ", color = Color(0xFF94A3B8), fontSize = 11.sp)
                            Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(Color(0xFFEAB308)))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Yellow", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Opposite Partners",
                            color = Color(0xFFCBD5E1),
                            fontSize = 10.sp
                        )
                    }
                }

                // Team B card (Green + Blue)
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0B2418)),
                    border = BorderStroke(1.dp, Color(0xFF16A34A).copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "TEAM B",
                            fontWeight = FontWeight.Black,
                            color = Color(0xFF38BDF8),
                            fontSize = 12.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(Color(0xFF16A34A)))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Green", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            Text(" + ", color = Color(0xFF94A3B8), fontSize = 11.sp)
                            Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(Color(0xFF2563EB)))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Blue", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Opposite Partners",
                            color = Color(0xFFCBD5E1),
                            fontSize = 10.sp
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 4. Color Picker Card (Vs Computer)
// -----------------------------------------------------------------------------

@Composable
private fun ColorPickerCard(
    selectedColor: PlayerColor,
    onColorSelected: (PlayerColor) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Palette,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "CHOOSE YOUR COLOR",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf(PlayerColor.RED, PlayerColor.GREEN, PlayerColor.YELLOW, PlayerColor.BLUE).forEach { color ->
                    val isSelected = selectedColor == color
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(color.lightColor, color.primaryColor, color.darkColor)
                                )
                            )
                            .border(
                                width = if (isSelected) 3.5.dp else 1.5.dp,
                                color = if (isSelected) Color.White else Color(0x66FFFFFF),
                                shape = CircleShape
                            )
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { onColorSelected(color) }
                            .testTag("color_pick_${color.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isSelected) {
                            Text(
                                text = "YOU",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 5. Player Names Card
// -----------------------------------------------------------------------------

@Composable
private fun PlayerNamesCard(
    selectedMode: GameMode,
    playerCount: Int,
    humanColor: PlayerColor,
    playerNames: MutableMap<PlayerColor, String>,
    playerAvatars: Map<PlayerColor, PlayerAvatar>,
    onSelectAvatar: (PlayerColor) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "PLAYER NAMES & AVATARS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            val activeColors = when (selectedMode) {
                GameMode.TEAM_2V2 -> listOf(PlayerColor.RED, PlayerColor.GREEN, PlayerColor.YELLOW, PlayerColor.BLUE)
                GameMode.VS_COMPUTER -> when (playerCount) {
                    2 -> {
                        val opposite = when (humanColor) {
                            PlayerColor.RED -> PlayerColor.YELLOW
                            PlayerColor.YELLOW -> PlayerColor.RED
                            PlayerColor.GREEN -> PlayerColor.BLUE
                            PlayerColor.BLUE -> PlayerColor.GREEN
                        }
                        listOf(humanColor, opposite)
                    }
                    3 -> {
                        val all = listOf(PlayerColor.RED, PlayerColor.GREEN, PlayerColor.YELLOW, PlayerColor.BLUE)
                        val others = all.filter { it != humanColor }.take(2)
                        listOf(humanColor) + others
                    }
                    else -> {
                        val all = listOf(PlayerColor.RED, PlayerColor.GREEN, PlayerColor.YELLOW, PlayerColor.BLUE)
                        listOf(humanColor) + all.filter { it != humanColor }
                    }
                }
                GameMode.LOCAL_MULTIPLAYER -> when (playerCount) {
                    2 -> listOf(PlayerColor.RED, PlayerColor.YELLOW)
                    3 -> listOf(PlayerColor.RED, PlayerColor.GREEN, PlayerColor.YELLOW)
                    else -> listOf(PlayerColor.RED, PlayerColor.GREEN, PlayerColor.YELLOW, PlayerColor.BLUE)
                }
            }

            activeColors.forEachIndexed { index, color ->
                val isBot = (selectedMode == GameMode.VS_COMPUTER && color != humanColor)
                val currentAvatar = if (isBot) PlayerAvatar.ROBOT else (playerAvatars[color] ?: PlayerAvatar.KING)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Team indicator badge in 2v2 Team Mode
                    if (selectedMode == GameMode.TEAM_2V2) {
                        val team = PlayerTeam.forColor(color)
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (team == PlayerTeam.TEAM_A) Color(0xFF881337) else Color(0xFF064E3B),
                            border = BorderStroke(1.dp, if (team == PlayerTeam.TEAM_A) Color(0xFFFBBF24) else Color(0xFF38BDF8)),
                            modifier = Modifier.padding(end = 6.dp)
                        ) {
                            Text(
                                text = if (team == PlayerTeam.TEAM_A) "A" else "B",
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Black,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    // Numbered colored badge matching screenshot
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(color.lightColor, color.primaryColor, color.darkColor)
                                )
                            )
                            .border(1.5.dp, Color.White.copy(alpha = 0.7f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${index + 1}",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Selectable Avatar Button
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    listOf(Color(0xFF3B1D0E), Color(0xFF1E0E07))
                                )
                            )
                            .border(
                                1.5.dp,
                                if (!isBot) Color(0xFFFDE047) else Color(0xFF78350F).copy(alpha = 0.5f),
                                CircleShape
                            )
                            .clickable(enabled = !isBot) { onSelectAvatar(color) }
                            .testTag("avatar_button_${color.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = currentAvatar.emoji,
                            fontSize = 20.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    OutlinedTextField(
                        value = if (isBot) "Bot ${color.title}" else (playerNames[color] ?: "Player ${index + 1}"),
                        onValueChange = { if (!isBot) playerNames[color] = it },
                        enabled = !isBot,
                        singleLine = true,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("player_name_input_${index + 1}"),
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = {
                            if (!isBot) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = null,
                                    tint = Color(0xFF94A3B8),
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            disabledTextColor = Color(0xFF94A3B8),
                            focusedContainerColor = Color(0xFF140804),
                            unfocusedContainerColor = Color(0xFF140804),
                            disabledContainerColor = Color(0xFF1B0B04),
                            focusedBorderColor = Color(0xFFF59E0B),
                            unfocusedBorderColor = Color(0xFF78350F).copy(alpha = 0.5f),
                            disabledBorderColor = Color(0xFF451A03).copy(alpha = 0.4f)
                        ),
                        textStyle = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 5b. Board Theme Selection Card
// -----------------------------------------------------------------------------

@Composable
private fun BoardThemeSelectionCard(
    selectedTheme: BoardTheme,
    onThemeSelected: (BoardTheme) -> Unit,
    selectedAnimatedBackground: AnimatedBackground = AnimatedBackground.ROYAL_PALACE,
    onAnimatedBackgroundSelected: (AnimatedBackground) -> Unit = {}
) {
    val bgThemes = remember {
        listOf(
            AnimatedBackground.ROYAL_GOLD,
            AnimatedBackground.DEEP_OCEAN,
            AnimatedBackground.EMERALD_FOREST,
            AnimatedBackground.GALAXY,
            AnimatedBackground.SUNSET
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Palette,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "BACKGROUND & BOARD THEME",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Sub-header 1: Background Theme
            Text(
                text = "BACKGROUND THEME",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFCBD5E1),
                letterSpacing = 0.8.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Background Theme row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                bgThemes.forEach { bg ->
                    val isSelected = selectedAnimatedBackground == bg ||
                        (selectedAnimatedBackground == AnimatedBackground.ROYAL_PALACE && bg == AnimatedBackground.ROYAL_GOLD) ||
                        (selectedAnimatedBackground == AnimatedBackground.JUNGLE && bg == AnimatedBackground.EMERALD_FOREST) ||
                        (selectedAnimatedBackground == AnimatedBackground.SPACE && bg == AnimatedBackground.GALAXY) ||
                        (selectedAnimatedBackground == AnimatedBackground.FESTIVAL && bg == AnimatedBackground.SUNSET)

                    val chipColor = when (bg) {
                        AnimatedBackground.ROYAL_GOLD -> Color(0xFFFDE047)
                        AnimatedBackground.DEEP_OCEAN -> Color(0xFF38BDF8)
                        AnimatedBackground.EMERALD_FOREST -> Color(0xFF86EFAC)
                        AnimatedBackground.GALAXY -> Color(0xFFC084FC)
                        AnimatedBackground.SUNSET -> Color(0xFFFB7185)
                        else -> Color(0xFFFDE047)
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (isSelected) {
                                    Brush.verticalGradient(
                                        listOf(chipColor.copy(alpha = 0.5f), Color(0xFF140804))
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF180A04), Color(0xFF0F0602))
                                    )
                                }
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) chipColor else Color(0xFF78350F).copy(alpha = 0.5f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { onAnimatedBackgroundSelected(bg) }
                            .testTag("bg_theme_${bg.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = bg.title,
                            color = if (isSelected) Color.White else Color(0xFFCBD5E1),
                            fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                            fontSize = 10.5.sp,
                            maxLines = 1
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Sub-header 2: Board Frame Theme
            Text(
                text = "BOARD FRAME & CELLS",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFCBD5E1),
                letterSpacing = 0.8.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Board Theme row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                BoardTheme.values().forEach { theme ->
                    val isSelected = selectedTheme == theme
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (isSelected) {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFFB45309), Color(0xFF78350F))
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF180A04), Color(0xFF0F0602))
                                    )
                                }
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) Color(0xFFFDE047) else Color(0xFF78350F).copy(alpha = 0.5f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { onThemeSelected(theme) }
                            .testTag("board_theme_${theme.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = theme.title,
                            color = if (isSelected) Color.White else Color(0xFFE2E8F0),
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 6. Game Settings Card
// -----------------------------------------------------------------------------

@Composable
private fun GameSettingsCard(
    soundEnabled: Boolean,
    hapticsEnabled: Boolean,
    startupMusicEnabled: Boolean,
    onToggleSound: () -> Unit,
    onToggleStartupMusic: () -> Unit,
    onToggleHaptics: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "GAME SETTINGS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Two side-by-side pill cards matching reference screenshot!
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Sound Toggle Pill Card
                SettingTogglePill(
                    icon = Icons.AutoMirrored.Filled.VolumeUp,
                    iconTint = Color(0xFF38BDF8),
                    title = "Game Sound",
                    subtitle = "Play game sounds",
                    checked = soundEnabled,
                    onCheckedChange = { onToggleSound() },
                    testTag = "sound_toggle",
                    modifier = Modifier.weight(1f)
                )

                // Haptic Vibration Pill Card
                SettingTogglePill(
                    icon = Icons.Default.Vibration,
                    iconTint = Color(0xFFFBBF24),
                    title = "Haptic Vibration",
                    subtitle = "Feel every move",
                    checked = hapticsEnabled,
                    onCheckedChange = { onToggleHaptics() },
                    testTag = "haptics_toggle",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Menu Background Music Pill Card
            SettingTogglePill(
                icon = Icons.Default.MusicNote,
                iconTint = Color(0xFFA78BFA),
                title = "Menu Music",
                subtitle = "Plays on home menu only",
                checked = startupMusicEnabled,
                onCheckedChange = { onToggleStartupMusic() },
                testTag = "music_toggle",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun SettingTogglePill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF26130A), Color(0xFF1B0B04))
                )
            )
            .border(1.dp, Color(0xFF78350F).copy(alpha = 0.5f), RoundedCornerShape(14.dp))
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(
                        text = title,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = subtitle,
                        fontSize = 9.sp,
                        color = Color(0xFF94A3B8)
                    )
                }
            }

            Switch(
                checked = checked,
                onCheckedChange = { onCheckedChange() },
                modifier = Modifier.testTag(testTag),
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF0284C7),
                    uncheckedThumbColor = Color(0xFF94A3B8),
                    uncheckedTrackColor = Color(0xFF334155)
                )
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 1b. Resume Saved Game Banner Card
// -----------------------------------------------------------------------------

@Composable
private fun ResumeGameBannerCard(
    onResumeGame: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onResumeGame() }
            .testTag("resume_game_banner_card"),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = 2.dp,
            brush = Brush.linearGradient(
                listOf(
                    Color(0xFF38BDF8),
                    Color(0xFF0284C7),
                    Color(0xFFFDE047),
                    Color(0xFF0284C7)
                )
            )
        ),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF0C4A6E),
                            Color(0xFF075985),
                            Color(0xFF082F49)
                        )
                    )
                )
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color(0xFFFDE047),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Default.PlayCircle,
                                contentDescription = null,
                                tint = Color(0xFF082F49),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "UNFINISHED MATCH FOUND",
                                fontWeight = FontWeight.Black,
                                fontSize = 12.sp,
                                color = Color(0xFFFDE047),
                                letterSpacing = 0.8.sp
                            )
                        }
                        Text(
                            text = "Tap to resume exactly where you left off",
                            fontSize = 11.sp,
                            color = Color(0xFFE0F2FE),
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFF22C55E),
                    border = BorderStroke(1.dp, Color(0xFF86EFAC))
                ) {
                    Text(
                        text = "RESUME",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 2b. AI Difficulty Selection Card (Vs Computer)
// -----------------------------------------------------------------------------

@Composable
private fun AiDifficultySelectionCard(
    selectedDifficulty: AiDifficulty,
    onDifficultySelected: (AiDifficulty) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.5.dp, Color(0xFFB45309).copy(alpha = 0.55f)),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1F1008)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Psychology,
                    contentDescription = null,
                    tint = Color(0xFFF59E0B),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "AI DIFFICULTY",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFDE047),
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AiDifficulty.values().forEach { difficulty ->
                    val isSelected = selectedDifficulty == difficulty
                    val (badgeColor, subtitle) = when (difficulty) {
                        AiDifficulty.EASY -> Color(0xFF4ADE80) to "Casual"
                        AiDifficulty.MEDIUM -> Color(0xFF38BDF8) to "Balanced"
                        AiDifficulty.HARD -> Color(0xFFEF4444) to "Tactical"
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (isSelected) {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF0284C7), Color(0xFF0369A1))
                                    )
                                } else {
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF26130A), Color(0xFF1B0B04))
                                    )
                                }
                            )
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) Color(0xFF38BDF8) else Color(0xFF78350F).copy(alpha = 0.5f),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { onDifficultySelected(difficulty) }
                            .testTag("difficulty_${difficulty.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = difficulty.title,
                                color = if (isSelected) Color.White else Color(0xFFE2E8F0),
                                fontWeight = if (isSelected) FontWeight.Black else FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Text(
                                text = subtitle,
                                color = if (isSelected) Color(0xFFE0F2FE) else badgeColor,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 7. Compact Secondary Utility Bar (Profile, History, Stats, Skins, Settings, Rules, Share)
// -----------------------------------------------------------------------------

@Composable
private fun QuickUtilityBar(
    onOpenProfile: () -> Unit = {},
    onShareGame: () -> Unit,
    onOpenRules: () -> Unit,
    onOpenStats: () -> Unit,
    onOpenHistory: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenSkins: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Row 1: Profile, Stats, History
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            UtilityButton(
                text = "Profile",
                icon = Icons.Default.Person,
                onClick = onOpenProfile,
                modifier = Modifier.weight(1f),
                testTag = "home_profile_button",
                accentColor = Color(0xFFFFD700)
            )

            UtilityButton(
                text = "Stats",
                icon = Icons.Default.BarChart,
                onClick = onOpenStats,
                modifier = Modifier.weight(1f),
                testTag = "home_statistics_button",
                accentColor = Color(0xFF34D399)
            )

            UtilityButton(
                text = "History",
                icon = Icons.Default.History,
                onClick = onOpenHistory,
                modifier = Modifier.weight(1f),
                testTag = "home_history_button",
                accentColor = Color(0xFFFDE047)
            )
        }

        // Row 2: Skins, Settings, Rules, Share
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            UtilityButton(
                text = "Skins",
                icon = Icons.Default.Palette,
                onClick = onOpenSkins,
                modifier = Modifier.weight(1f),
                testTag = "home_skins_button",
                accentColor = Color(0xFFE879F9)
            )

            UtilityButton(
                text = "Settings",
                icon = Icons.Default.Settings,
                onClick = onOpenSettings,
                modifier = Modifier.weight(1f),
                testTag = "home_settings_button",
                accentColor = Color(0xFF38BDF8)
            )

            UtilityButton(
                text = "Rules",
                icon = Icons.AutoMirrored.Filled.HelpOutline,
                onClick = onOpenRules,
                modifier = Modifier.weight(1f),
                testTag = "home_rules_button",
                accentColor = Color(0xFFFBBF24)
            )

            UtilityButton(
                text = "Share",
                icon = Icons.Default.Share,
                onClick = onShareGame,
                modifier = Modifier.weight(1f),
                testTag = "home_share_button",
                accentColor = Color(0xFFA78BFA)
            )
        }
    }
}

@Composable
private fun UtilityButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String,
    accentColor: Color
) {
    Box(
        modifier = modifier
            .height(38.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF1E1008))
            .border(1.dp, Color(0xFF78350F).copy(alpha = 0.5f), RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = accentColor,
                modifier = Modifier.size(15.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = text,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 8. Docked / Pinned Action Buttons
// -----------------------------------------------------------------------------

@Composable
private fun ResumeGameButton(
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .shadow(12.dp, RoundedCornerShape(26.dp), ambientColor = Color(0xFF0284C7), spotColor = Color(0xFF38BDF8))
            .clip(RoundedCornerShape(26.dp))
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF38BDF8),
                        Color(0xFF0284C7),
                        Color(0xFF0369A1),
                        Color(0xFF075985)
                    )
                )
            )
            .border(
                width = 2.dp,
                brush = Brush.linearGradient(
                    listOf(
                        Color(0xFFFFFBEB),
                        Color(0xFFFDE047),
                        Color(0xFF38BDF8),
                        Color(0xFFFDE047)
                    )
                ),
                shape = RoundedCornerShape(26.dp)
            )
            .clickable { onClick() }
            .testTag("resume_game_button"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.PlayCircle,
                contentDescription = null,
                tint = Color(0xFFFFFBEB),
                modifier = Modifier.size(26.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "RESUME GAME",
                fontSize = 17.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
                color = Color(0xFFFFFBEB),
                style = TextStyle(
                    shadow = androidx.compose.ui.graphics.Shadow(
                        color = Color(0xFF082F49),
                        offset = Offset(0f, 2f),
                        blurRadius = 4f
                    )
                )
            )
        }
    }
}

@Composable
private fun StartGameButton(
    text: String = "START GAME",
    isSecondary: Boolean = false,
    onClick: () -> Unit
) {
    val height = if (isSecondary) 44.dp else 54.dp
    val cornerRadius = if (isSecondary) 22.dp else 27.dp

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .shadow(
                if (isSecondary) 4.dp else 12.dp,
                RoundedCornerShape(cornerRadius),
                ambientColor = if (isSecondary) Color(0xFFB45309) else Color(0xFF16A34A),
                spotColor = if (isSecondary) Color(0xFFF59E0B) else Color(0xFF22C55E)
            )
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                if (isSecondary) {
                    Brush.verticalGradient(
                        listOf(Color(0xFF3D1E10), Color(0xFF261208), Color(0xFF180A04))
                    )
                } else {
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF22C55E), // Vivid green top highlight
                            Color(0xFF16A34A), // Classic emerald green
                            Color(0xFF15803D), // Deep green
                            Color(0xFF14532D)  // Dark forest base
                        )
                    )
                }
            )
            .border(
                width = if (isSecondary) 1.5.dp else 2.5.dp,
                brush = if (isSecondary) {
                    Brush.linearGradient(
                        listOf(Color(0xFFF59E0B), Color(0xFFB45309), Color(0xFF78350F))
                    )
                } else {
                    Brush.linearGradient(
                        listOf(
                            Color(0xFFFFFBEB), // Pale golden glint
                            Color(0xFFFDE047), // Brilliant gold
                            Color(0xFFF59E0B), // Warm rich amber
                            Color(0xFF78350F), // Bronze rim
                            Color(0xFFFDE047)  // Brilliant gold
                        )
                    )
                },
                shape = RoundedCornerShape(cornerRadius)
            )
            .clickable { onClick() }
            .testTag(if (isSecondary) "new_game_button" else "start_game_button"),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = null,
                tint = if (isSecondary) Color(0xFFFDE047) else Color(0xFFFFFBEB),
                modifier = Modifier.size(if (isSecondary) 22.dp else 28.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                fontSize = if (isSecondary) 15.sp else 19.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = if (isSecondary) 1.sp else 2.sp,
                color = if (isSecondary) Color(0xFFFDE047) else Color(0xFFFFFBEB),
                style = TextStyle(
                    shadow = androidx.compose.ui.graphics.Shadow(
                        color = if (isSecondary) Color(0xFF451A03) else Color(0xFF064E3B),
                        offset = Offset(0f, 2f),
                        blurRadius = 4f
                    )
                )
            )
        }
    }
}

@Composable
private fun HowToPlayBannerCard(onOpenRules: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpenRules() }
            .testTag("home_how_to_play_banner"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1E0E07)),
        border = BorderStroke(1.2.dp, Color(0xFFF59E0B).copy(alpha = 0.7f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = Color(0xFFF59E0B).copy(alpha = 0.2f),
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                            contentDescription = null,
                            tint = Color(0xFFFDE047),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "HOW TO PLAY – TUTORIAL",
                        fontWeight = FontWeight.Black,
                        fontSize = 13.sp,
                        color = Color(0xFFFFFBEB),
                        letterSpacing = 0.5.sp
                    )
                    Text(
                        text = "Step-by-step rules, captures, safe stars & tips",
                        fontSize = 11.sp,
                        color = Color(0xFFFDE047)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFF78350F).copy(alpha = 0.5f),
                border = BorderStroke(1.dp, Color(0xFFF59E0B).copy(alpha = 0.5f))
            ) {
                Text(
                    text = "LEARN >",
                    fontWeight = FontWeight.Black,
                    fontSize = 11.sp,
                    color = Color(0xFFFDE047),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

