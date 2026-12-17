package com.example.gongmitkmp.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gongmitkmp.ui.theme.Pretendard
import com.example.gongmitkmp.ui.theme.TextPrimary
import com.example.gongmitkmp.ui.theme.selectColor
import com.example.gongmitkmp.ui.theme.unselectColor
import gongmitkmp.shared.generated.resources.Res
import gongmitkmp.shared.generated.resources.button
import gongmitkmp.shared.generated.resources.button_false
import org.jetbrains.compose.resources.painterResource

@Composable
fun NowStudying_Button(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .padding(end = 8.dp)
            .clip(RoundedCornerShape(30.dp))
            .clickable{
                onClick()
            }
            .background(
                color = if(isSelected) TextPrimary else Color.White,
                RoundedCornerShape(30.dp)
            )
            .border(
                1.dp,
                if (isSelected) TextPrimary else Color(0xFFDADFD2),
                RoundedCornerShape(30.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if(isSelected) Color.White else TextPrimary,
            fontFamily = Pretendard,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        )
    }
}
