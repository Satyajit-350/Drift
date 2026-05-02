import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import drift.composeapp.generated.resources.Res
import drift.composeapp.generated.resources.space_grotesk_bold
import drift.composeapp.generated.resources.space_grotesk_medium
import drift.composeapp.generated.resources.space_grotesk_regular
import drift.composeapp.generated.resources.space_grotesk_semibold


val SpaceGrotesk
    @Composable get() = FontFamily(
        org.jetbrains.compose.resources.Font(
            resource = Res.font.space_grotesk_bold,
            weight = FontWeight.Bold
        ),
        org.jetbrains.compose.resources.Font(
            resource = Res.font.space_grotesk_regular,
            weight = FontWeight.Normal
        ),
        org.jetbrains.compose.resources.Font(
            resource = Res.font.space_grotesk_semibold,
            weight = FontWeight.SemiBold
        ),
        org.jetbrains.compose.resources.Font(
            resource = Res.font.space_grotesk_medium,
            weight = FontWeight.Medium
        )
    )


val DriftTypography: Typography
    @Composable get() = Typography(
        headlineLarge = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Black,
            fontSize = 32.sp,
            lineHeight = 40.sp
        ),
        headlineMedium = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            lineHeight = 32.sp
        ),
        headlineSmall = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            lineHeight = 28.sp
        ),

        titleLarge = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            lineHeight = 24.sp
        ),
        titleMedium = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            lineHeight = 22.sp
        ),
        titleSmall = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        bodyLarge = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp
        ),
        bodyMedium = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Normal,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        bodySmall = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp
        ),
        labelLarge = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            lineHeight = 20.sp
        ),
        labelMedium = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp,
            lineHeight = 16.sp
        ),
        labelSmall = TextStyle(
            fontFamily = SpaceGrotesk,
            fontWeight = FontWeight.Medium,
            fontSize = 10.sp,
            lineHeight = 14.sp
        )
    )