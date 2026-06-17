package com.example.spamshield

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.animation.core.*
import androidx.compose.animation.*
import androidx.compose.runtime.Composable
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spamshield.ai.AIManager
import com.example.spamshield.ai.MiniLMEmbedder
import com.example.spamshield.ai.SpamDetector
import com.example.spamshield.database.AppDatabase
import com.example.spamshield.ui.theme.SubText
import com.example.spamshield.ui.theme.TextWhite
import com.example.spamshield.ui.theme.SafeGreen
import com.example.spamshield.ui.theme.SpamRed
import com.example.spamshield.utils.ProtectionManager
import com.example.spamshield.viewmodel.SpamViewModel

class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECEIVE_SMS
            )
            != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.READ_SMS
                ),
                100
            )
        }
        AIManager.init(applicationContext)
        if (
            Build.VERSION.SDK_INT >=
            Build.VERSION_CODES.TIRAMISU
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS
                ),
                101
            )
        }
        setContent {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "splash"
            ) {
                composable("splash") {

                    SplashScreen(navController)
                }
                composable("home") {
                    SpamShieldApp(navController)
                }

                composable("history") {

                    val database =
                        AppDatabase.getDatabase(this@MainActivity)

                    val viewModel = remember {
                        SpamViewModel(database)
                    }

                    ThreatHistoryScreen(
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

@Composable
fun animatedBackground(): Brush {

    val infiniteTransition =
        rememberInfiniteTransition(label = "")

    val offset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 12000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    return Brush.linearGradient(
        colors = listOf(
            Color(0xFF081120),
            Color(0xFF0F172A),
            Color(0xFF111827)
        ),
        start = Offset(0f, offset),
        end = Offset(offset, 1500f)
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun SpamShieldApp(navController: NavHostController) {
    val context = LocalContext.current

    var protectionEnabled by remember {
        mutableStateOf(
            ProtectionManager.isProtectionEnabled(context)
        )
    }


    val database = remember {
        AppDatabase.getDatabase(context)
    }

    val viewModel = remember {
        SpamViewModel(database)
    }

    val spamCount by viewModel.spamCount.collectAsState()

    val latestThreat by viewModel.latestThreat.collectAsState()

    val threatLevel by
    viewModel.threatLevel.collectAsState()

    val latestTime by
    viewModel.latestTime.collectAsState()
    MaterialTheme {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.Transparent
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        animatedBackground()
                    )
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),

                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {

                item {

                    Spacer(
                        modifier = Modifier.height(40.dp)
                    )

                    Box(

                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(
                                RoundedCornerShape(
                                    bottomStart = 32.dp,
                                    bottomEnd = 32.dp
                                )
                            )
                            .background(

                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFF081120),
                                        Color(0xFF0F172A),
                                        Color(0xFF181A31),


                                    )
                                )
                            )
                            .border(
                                width = 1.dp,
                                color = Color.White.copy(alpha = 0.06f),
                                shape = RoundedCornerShape(
                                    bottomStart = 32.dp,
                                    bottomEnd = 32.dp
                                )
                            )
                            .padding(
                                horizontal = 24.dp,
                                vertical = 34.dp
                            )

                    ) {

                        Column {
                        val infiniteTransition =
                            rememberInfiniteTransition(label = "")

                        val animatedOffset by infiniteTransition.animateFloat(
                            initialValue = 0f,
                            targetValue = 1000f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(
                                    durationMillis = 6000,
                                    easing = LinearEasing
                                ),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = ""
                        )

                        Text(
                            text = "SpamShield AI",

                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontSize = 38.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp,

                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        Color(0xFFFFFFFF),
                                        Color(0xFF4174AF),
                                        Color(0xFF199EAF),
                                        Color(0xFFFFFFFF)
                                    ),

                                    start = Offset(0f, animatedOffset),
                                    end = Offset(animatedOffset, 0f)
                                )
                            )
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text =
                                "AI-powered SMS protection",

                            color = Color.White.copy(alpha = 0.65f),
                            letterSpacing = 0.3.sp
                        )
                            Spacer(modifier = Modifier.height(24.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(Color.White.copy(alpha = 0.05f))
                                    .border(
                                        1.dp,
                                        Color.White.copy(alpha = 0.08f),
                                        RoundedCornerShape(18.dp)
                                    )
                                    .padding(horizontal = 18.dp, vertical = 14.dp),

                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Column {

                                    Text(
                                        text = if (protectionEnabled)
                                            "Protection Enabled"
                                        else
                                            "Protection Disabled",

                                        color = TextWhite,

                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontWeight = FontWeight.Bold
                                        )
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = if (protectionEnabled)
                                            "Spam detection is actively monitoring"
                                        else
                                            "AI protection is currently paused",

                                        color = SubText,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }

                                Switch(
                                    checked = protectionEnabled,

                                    onCheckedChange = {

                                        protectionEnabled = it

                                        ProtectionManager.setProtectionEnabled(
                                            context,
                                            it
                                        )
                                    },

                                    colors = SwitchDefaults.colors(

                                        checkedThumbColor = Color.White,

                                        checkedTrackColor = Color(0xFF00E676),

                                        uncheckedThumbColor = Color.LightGray,

                                        uncheckedTrackColor = Color.DarkGray
                                    )
                                )
                            }
                    }
                }
                    Spacer(
                        modifier = Modifier.height(30.dp)
                    )

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically(
                            initialOffsetY = { 40 }
                        )
                    ) {
                        GlassCard {

                            Text(
                                text = "Protection Status",
                                color = TextWhite,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.2.sp
                                )
                            )

                            Spacer(
                                modifier = Modifier.height(14.dp)
                            )
                            val infiniteTransition =
                                rememberInfiniteTransition(label = "")

                            val glowAlpha by infiniteTransition.animateFloat(
                                initialValue = 0.6f,
                                targetValue = 1f,
                                animationSpec = infiniteRepeatable(
                                    animation = tween(1200),
                                    repeatMode = RepeatMode.Reverse
                                ),
                                label = ""
                            )
                            val statusColor by animateColorAsState(
                                targetValue =
                                    if (protectionEnabled)
                                        SafeGreen
                                    else
                                        Color(0xFFFF5252),

                                label = ""
                            )
                            Text(
                                text = if (protectionEnabled)
                                        "ACTIVE"
                                    else
                                        "OFFLINE",
                                color = statusColor,
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    fontSize = 36.sp,
                                    letterSpacing = 1.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            val context = LocalContext.current

                            LaunchedEffect(Unit) {

                                val embedder =
                                    MiniLMEmbedder(context)

                                val detector =
                                    SpamDetector(context)

                                val vector =
                                    embedder.embed(
                                        "FREE MONEY NOW CLICK HERE"
                                    )

                                val score =
                                    detector.predict(vector)

                                Log.d(
                                    "SPAM_SCORE",
                                    score.toString()
                                )

                            }
                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text =
                                    if (protectionEnabled)
                                        "Monitoring incoming messages in real-time"
                                    else
                                        "Protection engine is currently disabled",

                                color = Color.White.copy(alpha = 0.55f),
                                lineHeight = 20.sp
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically(
                            initialOffsetY = { 40 }
                        )
                    ) {
                        GlassCard {

                            Text(
                                text = "Threat Analytics",
                                color = TextWhite,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.2.sp
                                )
                            )

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            Text(
                                text = "Spam blocked today: $spamCount",
                                color = TextWhite
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )
                            val threatColor by animateColorAsState(

                                targetValue = when (threatLevel) {

                                    "HIGH" ->
                                        Color(0xFFFF5252)

                                    "MEDIUM" ->
                                        Color(0xFFFFC107)

                                    "LOW" ->
                                        Color(0xFF00E676)

                                    else ->
                                        Color(0xFF64B5F6)
                                },

                                label = ""
                            )
                            Text(

                                text = "Threat level: $threatLevel",

                                color = threatColor,

                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(20.dp)
                    )

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically(
                            initialOffsetY = { 40 }
                        )
                    ) {
                        GlassCard(
                            modifier = Modifier.clickable {
                                navController.navigate("history")
                            }
                        ) {

                            Text(
                                text = "⚠ Recent Threat",
                                color = TextWhite,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.SemiBold,
                                    letterSpacing = 0.2.sp
                                )
                            )

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            Text(
                                text = latestThreat?.message ?: "No threats detected",

                                color = SpamRed
                            )

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            Text(
                                text = latestTime,
                                color = SubText
                            )
                        }
                    }
                }
                item {

                    Spacer(modifier = Modifier.height(30.dp))

                    Text(
                        text = "Made with ❤️ by Sagnik",

                        modifier = Modifier
                            .fillMaxWidth(),

                        textAlign = TextAlign.Center,

                        color = Color.White.copy(alpha = 0.45f),

                        style = MaterialTheme.typography.bodySmall.copy(
                            letterSpacing = 1.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    }
}
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {

    Card(

        modifier = modifier
            .fillMaxWidth()

            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(28.dp),
                ambientColor = Color(0x552563EB),
                spotColor = Color(0x552563EB)
            ),

        colors = CardDefaults.cardColors(

            containerColor =
                Color(0xFF111827).copy(alpha = 0.92f)
        ),

        border = BorderStroke(
            1.dp,
            Color.White.copy(alpha = 0.12f)
        ),

        shape = RoundedCornerShape(28.dp)

    ) {

        Column(

            modifier = Modifier.padding(20.dp),

            content = content
        )
    }
}