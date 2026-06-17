package com.example.spamshield

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.example.spamshield.database.MessageEntity
import com.example.spamshield.ui.theme.TextWhite
import com.example.spamshield.ui.theme.SpamRed
import com.example.spamshield.viewmodel.SpamViewModel

import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.sp
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.ui.graphics.StrokeCap
import com.example.spamshield.ui.theme.SafeGreen

@Composable
fun ThreatHistoryScreen(
    viewModel: SpamViewModel
) {

    val messages by viewModel.messages.collectAsState(
        initial = emptyList<MessageEntity>()
    )

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF081120),
                        Color(0xFF0F172A),
                        Color(0xFF111827)
                    )
                )
            )
            .padding(20.dp)

    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Column {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF00E5B0),
                                    Color(0xFF00B8FF)
                                )
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "🛡",
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column {

                    Text(
                        text = "Threat History",

                        color = TextWhite,

                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.4.sp
                        )
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "AI monitored detections",

                        color = Color.White.copy(alpha = 0.45f),

                        style = MaterialTheme.typography.bodySmall.copy(
                            fontStyle = FontStyle.Italic
                        )
                    )
                }
            }
        }

        if (messages.isEmpty()) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 70.dp)
            ) {

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(320.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    Color(0x3328E0B9),
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                ) {
                    val infiniteTransition =
                        rememberInfiniteTransition(label = "")

                    val offsetY by infiniteTransition.animateFloat(
                        initialValue = -6f,
                        targetValue = 6f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(2200),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = ""
                    )
                    Image(
                        painter = painterResource(id = R.drawable.empty_threats),
                        contentDescription = null,
                        modifier = Modifier
                            .size(250.dp)
                            .offset(y = offsetY.dp)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                GlassCard {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp),

                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "All protected ✨",

                            color = Color.White.copy(alpha = 0.92f),

                            style = MaterialTheme.typography.titleMedium.copy(
                                fontStyle = FontStyle.Italic,
                                fontWeight = FontWeight.Medium,
                                letterSpacing = 0.3.sp
                            )
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "No suspicious activity",

                            color = Color.White.copy(alpha = 0.45f),

                            style = MaterialTheme.typography.bodySmall.copy(
                                fontStyle = FontStyle.Italic
                            )
                        )
                    }
                }

            }

        } else {

            LazyColumn(

            verticalArrangement =
                Arrangement.spacedBy(16.dp)

        ) {

            items(messages) { message ->

                if (message.isSpam) {

                    Card(

                        colors = CardDefaults.cardColors(
                            containerColor =
                                Color(0xFF111827)
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        shape =
                            RoundedCornerShape(24.dp)

                    ) {

                        Column(

                            modifier =
                                Modifier.padding(20.dp)

                        ) {

                            Text(

                                text = "⚠ Threat Detected",

                                color = SpamRed,

                                style =
                                    MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold
                                    )
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(14.dp)
                            )

                            Text(

                                text = message.sender,

                                color = Color(0xFF64B5F6),

                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(

                                text = message.message,

                                color = TextWhite,

                                style =
                                    MaterialTheme.typography.bodyLarge
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = message.category,

                                color = Color(0xFFFFB547),

                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = message.reason,

                                color = TextWhite.copy(alpha = 0.6f),

                                style = MaterialTheme.typography.bodySmall
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(16.dp)
                            )

                            Text(

                                text = "Threat Confidence",

                                color = TextWhite.copy(alpha = 0.7f),

                                style = MaterialTheme.typography.bodySmall
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            LinearProgressIndicator(

                                progress = { message.confidence / 100f },

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp),

                                color =
                                    when {

                                        message.confidence > 85 ->
                                            SpamRed

                                        message.confidence > 60 ->
                                            Color(0xFFFFB547)

                                        else ->
                                            SafeGreen
                                    },

                                trackColor = Color.White.copy(alpha = 0.08f),

                                strokeCap = StrokeCap.Round
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(

                                text = "${message.confidence}% confidence",

                                color = TextWhite.copy(alpha = 0.55f),

                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontStyle = FontStyle.Italic
                                )
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}
}