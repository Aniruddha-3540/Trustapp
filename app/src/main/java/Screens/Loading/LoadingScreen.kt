import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.trustapp.R

@Composable
fun LoadingScreen() {
    val infiniteTransition = rememberInfiniteTransition()

    // Logo breathing (subtle scale animation for smooth effect)
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = EaseInOutCubic),
            repeatMode = RepeatMode.Reverse
        )
    )

    // Text fade animation
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        )
    )

    // Gradient background (blended with your logo colors)
    val gradientBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF0A5A28), // Deep green
            Color(0xFF1E7A3B), // Mid-tone green
            Color(0xFF14532D)  // Dark forest green
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            // Logo with subtle breathing animation
            Image(
                painter = painterResource(id = R.drawable.sevaam_logo), // Replace with your logo file name in res/drawable
                contentDescription = "Sevaam Logo",
                modifier = Modifier
                    .size(140.dp)
                    .graphicsLayer(scaleX = scale, scaleY = scale)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Smooth glowing loading text
            Text(
                text = "Loading donations...",
                color = Color.White.copy(alpha = alpha),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
