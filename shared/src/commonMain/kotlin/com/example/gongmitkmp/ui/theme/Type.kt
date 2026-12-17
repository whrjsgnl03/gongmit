package com.example.gongmitkmp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import gongmitkmp.shared.generated.resources.Res
import gongmitkmp.shared.generated.resources.pretendard_black
import gongmitkmp.shared.generated.resources.pretendard_bold
import gongmitkmp.shared.generated.resources.pretendard_extra_bold
import gongmitkmp.shared.generated.resources.pretendard_extra_light
import gongmitkmp.shared.generated.resources.pretendard_light
import gongmitkmp.shared.generated.resources.pretendard_medium
import gongmitkmp.shared.generated.resources.pretendard_regular
import gongmitkmp.shared.generated.resources.pretendard_semi_bold
import gongmitkmp.shared.generated.resources.pretendard_thin
import org.jetbrains.compose.resources.Font

// GongmitTheme이 한 번 만든 FontFamily를 내려준다. 테마 밖이면 null.
internal val LocalPretendard = staticCompositionLocalOf<FontFamily?> { null }

// Compose Multiplatform 리소스의 Font()는 @Composable이라 여기서 만들고 remember로 재사용한다.
@Composable
internal fun rememberPretendard(): FontFamily {
    val fonts = listOf(
        Font(Res.font.pretendard_thin, FontWeight.Thin),
        Font(Res.font.pretendard_extra_light, FontWeight.ExtraLight),
        Font(Res.font.pretendard_light, FontWeight.Light),
        Font(Res.font.pretendard_regular, FontWeight.Normal),
        Font(Res.font.pretendard_medium, FontWeight.Medium),
        Font(Res.font.pretendard_semi_bold, FontWeight.SemiBold),
        Font(Res.font.pretendard_bold, FontWeight.Bold),
        Font(Res.font.pretendard_extra_bold, FontWeight.ExtraBold),
        Font(Res.font.pretendard_black, FontWeight.Black)
    )
    return remember(fonts) { FontFamily(fonts) }
}

// 쓰는 곳은 그대로 `fontFamily = Pretendard`. 매번 새로 만들지 않고 테마의 것을 쓴다.
val Pretendard: FontFamily
    @Composable get() = LocalPretendard.current ?: rememberPretendard()

// 앱 전체 기본 글씨체를 Pretendard로
internal fun gongmitTypography(font: FontFamily): Typography {
    val default = Typography()
    return Typography(
        displayLarge = default.displayLarge.copy(fontFamily = font),
        displayMedium = default.displayMedium.copy(fontFamily = font),
        displaySmall = default.displaySmall.copy(fontFamily = font),
        headlineLarge = default.headlineLarge.copy(fontFamily = font),
        headlineMedium = default.headlineMedium.copy(fontFamily = font),
        headlineSmall = default.headlineSmall.copy(fontFamily = font),
        titleLarge = default.titleLarge.copy(fontFamily = font),
        titleMedium = default.titleMedium.copy(fontFamily = font),
        titleSmall = default.titleSmall.copy(fontFamily = font),
        bodyLarge = default.bodyLarge.copy(fontFamily = font),
        bodyMedium = default.bodyMedium.copy(fontFamily = font),
        bodySmall = default.bodySmall.copy(fontFamily = font),
        labelLarge = default.labelLarge.copy(fontFamily = font),
        labelMedium = default.labelMedium.copy(fontFamily = font),
        labelSmall = default.labelSmall.copy(fontFamily = font)
    )
}
