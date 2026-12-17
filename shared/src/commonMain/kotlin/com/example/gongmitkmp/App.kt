package com.example.gongmitkmp

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.gongmitkmp.ui.theme.GongmitTheme

// Android(MainActivity)와 iOS(MainViewController)가 공통으로 띄우는 진입점
@Composable
@Preview
fun App() {
    GongmitTheme {
        AppNavigator()
    }
}
