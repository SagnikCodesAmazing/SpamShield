package com.example.spamshield

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController
) {

    var startAnimation by remember {
        mutableStateOf(false)
    }

    val alphaAnim by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,

        animationSpec = tween(
            durationMillis = 1400
        ),

        label = ""
    )

    val scaleAnim by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0.82f,

        animationSpec = tween(
            durationMillis = 1400,
            easing = FastOutSlowInEasing
        ),

        label = ""
    )

    LaunchedEffect(true) {

        startAnimation = true

        delay(2200)

        navController.navigate("home") {

            popUpTo("splash") {
                inclusive = true
            }

            launchSingleTop = true
        }
    }

    Box(

        modifier = Modifier
            .fillMaxSize()

            .background(
                Brush.verticalGradient(

                    colors = listOf(
                        Color(0xFF020817),
                        Color(0xFF04112A),
                        Color(0xFF0A1F44)
                    )
                )
            )
            .shadow(
                elevation = 30.dp,
                shape = CircleShape
            ),

        contentAlignment = Alignment.Center
    ) {

        Column(

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Box(

                modifier = Modifier
                    .size(150.dp)

                    .scale(scaleAnim)

                    .alpha(alphaAnim)

                    .background(
                        Color(0xFF0EA5E9).copy(alpha = 0.08f),
                        CircleShape
                    ),

                contentAlignment = Alignment.Center
            ) {

                Image(

                    painter = painterResource(
                        id = R.drawable.icon
                    ),

                    contentDescription = null,

                    modifier = Modifier.size(110.dp)
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            Text(

                text = "SpamShield AI",

                color = Color.White,

                style = MaterialTheme.typography.headlineMedium.copy(

                    fontWeight = FontWeight.Bold,

                    letterSpacing = 0.6.sp
                ),

                modifier = Modifier
                    .alpha(alphaAnim)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = "AI-powered SMS protection",

                color = Color.White.copy(alpha = 0.65f),

                style = MaterialTheme.typography.bodyMedium,

                modifier = Modifier.alpha(alphaAnim)
            )
        }
    }
}