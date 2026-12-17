package com.example.gongmitkmp.page.studing

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gongmitkmp.ui.component.Department_Button
import com.example.gongmitkmp.ui.component.NowStudying_Button
import com.example.gongmitkmp.ui.theme.GongmitTheme
import com.example.gongmitkmp.ui.theme.Pretendard
import com.example.gongmitkmp.ui.theme.subtext
import gongmitkmp.shared.generated.resources.Res
import gongmitkmp.shared.generated.resources.four
import gongmitkmp.shared.generated.resources.vector__12_
import org.jetbrains.compose.resources.painterResource

@Composable
fun Studying_Screen(
    modifier: Modifier = Modifier,
    onHomeClick: () ->Unit = {},
) {
    val array = arrayOf("전체", "우리 학과", "우리 반")
    val num = arrayOf(23, 9, 4)
    var selectedIndex by remember { mutableStateOf(0) } // 0 = "전체" 기본 선택
    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.Transparent
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF2F4EC))
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 26.dp, start = 6.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(Res.drawable.vector__12_),
                    contentDescription = "Profile Image",
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .clickable{
                            onHomeClick()
                        }
                )
                Text(
                    text = "지금 공부 중",
                    color = Color.Black,
                    fontFamily = Pretendard,
                    fontWeight = Bold,
                    fontSize = 22.sp,
                    modifier = Modifier
                        .padding(start = 18.dp)
                )
            }
            Text(
                text = "타이머를 켜둔 친구들이에요. 공부를 멈추면 목록에서 빠져요",
                color = subtext,
                fontFamily = Pretendard,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                modifier = Modifier
                    .padding(start = 18.dp, top = 24.dp)
            )
            Row (
                modifier = modifier
                    .padding(top = 17.dp, start = 15.dp)
                    .align(Alignment.Start)
            ){
                array.forEachIndexed { index, where ->
                    NowStudying_Button(
                        text = "$where ${num[array.indexOf(where)]}",
                        isSelected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                    )
                }
            }
            LazyColumn {
                items(100){
                    Text(text = "hi")
                }
            }
        }
    }
}

@Preview(widthDp = 393, heightDp = 851)
@Composable
fun Studing_ScreenPreview() {
    GongmitTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Studying_Screen()
        }
    }
}

// 디자인 시안(four.png)을 반투명하게 겹쳐서 비교하는 프리뷰
@Preview(widthDp = 393, heightDp = 851)
@Composable
fun Studing_ScreenPixel4Preview() {
    GongmitTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(Res.drawable.four),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize().alpha(0.5f)
            )
            Studying_Screen(modifier = Modifier.alpha(0.5f))
        }
    }
}
