package com.example.gongmitkmp.page.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.ExtraBold
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.Navigation
import com.example.gongmitkmp.ui.component.Subject_Button
import com.example.gongmitkmp.ui.theme.GongmitTheme
import com.example.gongmitkmp.ui.theme.Pretendard
import gongmitkmp.shared.generated.resources.Res
import gongmitkmp.shared.generated.resources.group_1__1_
import gongmitkmp.shared.generated.resources.group__4_
import gongmitkmp.shared.generated.resources.three
import gongmitkmp.shared.generated.resources.vector__11_
import org.jetbrains.compose.resources.painterResource

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onStudyingClick: () -> Unit = {},
) {
    val list = listOf("코딩", "전공 실습", "자격증", "일반교과", "프로젝트", "취업 준비")
    var selectedIndex by remember { mutableStateOf(0) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color.Transparent
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF2F4EC))
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "공밋",
                            fontFamily = Pretendard,
                            fontWeight = ExtraBold,
                            fontSize = 23.sp,
                            color = Color(0xFF17201A),
                            modifier = Modifier.padding(top = 30.dp)
                        )
                        Box(
                            modifier = Modifier
                                .padding(top = 20.dp)
                                .width(96.dp)
                                .height(33.dp)
                                .background(
                                    Color(0xFFFFFFFF),
                                    RoundedCornerShape(15.dp)
                                )
                                .border(
                                    1.dp, Color(0xFFDADFD2),
                                    RoundedCornerShape(15.dp)
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(10.dp)
                                        .background(
                                            Color(0xFF3B7A16),
                                            RoundedCornerShape(3.dp)
                                        )
                                )
                                Text(
                                    text = "12일 연속",
                                    fontFamily = Pretendard,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFF17201A),
                                    modifier = Modifier.padding(start = 5.dp)
                                )
                            }
                        }
                    }
                    Column(
                        modifier = Modifier.padding(top = 20.dp)
                    ) {
                        Text(
                            text = "오늘의 공밋",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            color = Color(0xFF4F5B52),
                        )
                        Text(
                            text = "3시간 46분",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 46.sp,
                        )
                        Text(
                            text = "어제 이 시간보다 38분 더 했어요",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Normal,
                            fontSize = 15.sp,
                            color = Color(0xFF4F5B52),
                        )
                    }
                    Column(
                        modifier = Modifier.padding(top = 10.dp)
                    ) {
                        Row() {
                            Text(
                                text = "공부잔디",
                                fontFamily = Pretendard,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(bottom = 5.dp, top = 5.dp)
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(end = 0.dp)
                            ) {
                                Text(
                                    text = "적게",
                                    fontFamily = Pretendard,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 13.sp,
                                    color = Color(0xFF4F5B52),
                                )
                                Image(
                                    painter = painterResource(Res.drawable.group_1__1_),
                                    contentDescription = null,
                                )
                                Text(
                                    text = "많이",
                                    fontFamily = Pretendard,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 13.sp,
                                    color = Color(0xFF4F5B52),
                                )
                            }
                        }
                        GrassGrid(
                            studyMinutes = List(126) { 0 }
                        )
                    }
                    Spacer(modifier = Modifier.padding(top = 15.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(70.dp)
                            .background(Color(0xFFFFFFFF), RoundedCornerShape(16.dp))
                            .border(1.dp, Color(0xFFDADFD2), RoundedCornerShape(16.dp))
                            .clickable {
                                onStudyingClick()
                            },
                        Alignment.Center
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.Start,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(start = 17.dp)
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF4E9A1E))
                            )
                            Column(
                                modifier = Modifier.padding(start = 10.dp)
                            ) {
                                Text(
                                    text = "지금 23명 공부 중",
                                    fontFamily = Pretendard,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 17.sp,
                                )
                                Text(
                                    text = "우리 반에서는 4명",
                                    fontFamily = Pretendard,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 14.sp,
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(end = 19.dp)
                                ) {
                                    AvatarChip(text = "코", color = Color(0xFFCFE6A1), startPadding = 0)
                                    AvatarChip(text = "새", color = Color(0xFFA5D05A), startPadding = 25)
                                    AvatarChip(text = "정", color = Color(0xFF6FAE2A), startPadding = 50)
                                }
                                Image(
                                    painter = painterResource(Res.drawable.group__4_),
                                    contentDescription = null,
                                    modifier = Modifier.padding(end = 20.dp)
                                )
                            }
                        }
                    }
                    Column() {
                        Text(
                            text = "무엇을 공부할까요?",
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(top = 25.dp, bottom = 4.dp)
                        )
                        Column() {
                            repeat(3) { row ->
                                Row(
                                    modifier = if (row == 0) Modifier else Modifier.padding(top = 8.dp)
                                ) {
                                    repeat(2) { col ->
                                        val index = row * 2 + col
                                        Subject_Button(
                                            text = list[index],
                                            time = "00:00",
                                            isSelected = selectedIndex == index,
                                            onClick = { selectedIndex = index },
                                            modifier = modifier
                                                .weight(1f)
                                                .padding(
                                                    start = if (col == 1) 5.dp else 0.dp,
                                                    end  = if (col == 0) 5.dp else 0.dp,
                                                ),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Column(
                    modifier = Modifier.fillMaxSize().padding(top = 40.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3B7A16)),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(57.dp)
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.vector__11_),
                            contentDescription = null,
                            modifier = Modifier.padding(end = 10.dp)
                        )
                        Text(
                            text = "코딩 공부 시작",
                            color = Color.White,
                            fontFamily = Pretendard,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                        )
                    }
                }
            }
        }
    }
}

// "지금 공부 중" 카드 오른쪽에 겹쳐 보이는 친구 아바타 칩
@Composable
private fun AvatarChip(text: String, color: Color, startPadding: Int) {
    Box(
        modifier = Modifier
            .padding(start = startPadding.dp)
            .size(35.dp)
            .background(color, RoundedCornerShape(10.dp))
            .border(2.dp, Color(0xFFFFFFFF), RoundedCornerShape(10.dp)),
    ) {
        Text(
            text = text,
            fontFamily = Pretendard,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = Color(0xFF17201A),
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun GrassGrid(
    studyMinutes: List<Int>,   // 날짜 순서대로 하루 공부 시간(분)
    modifier: Modifier = Modifier,
) {
    Row(modifier, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        studyMinutes.chunked(7).forEach { week ->   // 7일씩 끊어서 세로줄 하나로
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                week.forEach { minutes ->
                    Box(
                        Modifier
                            .size(15.dp)
                            .background(grassColor(minutes), RoundedCornerShape(3.dp))
                    )
                }
            }
        }
    }
}

private fun grassColor(minutes: Int): Color = when {
    minutes == 0 -> Color(0xFFE3E8DA)
    minutes < 30 -> Color(0xFFC6E48B)
    minutes < 60 -> Color(0xFF7BC96F)
    minutes < 120 -> Color(0xFF239A3B)
    else -> Color(0xFF196127)
}

@Preview
@Composable
fun GrassGridPreview() {
    GrassGrid(listOf())
}

@Preview(widthDp = 393, heightDp = 851)
@Composable
fun HomeScreenPreview() {
    GongmitTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            HomeScreen()
        }
    }
}

// 디자인 시안(three.png)을 반투명하게 겹쳐서 비교하는 프리뷰
@Preview(widthDp = 393, heightDp = 851)
@Composable
fun HomeScreenPixel4Preview() {
    GongmitTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            HomeScreen()
            Image(
                painter = painterResource(Res.drawable.three),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize().alpha(0.5f)
            )
        }
    }
}
