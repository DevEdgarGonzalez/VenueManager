package com.tknadn.venuemanager.ui.splash

import android.window.SplashScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun SplashScreen(){
    val pagerState= rememberPagerState(pageCount = {10})
    HorizontalPager(pagerState) {
        Text(
            "Abecedario",
            modifier = Modifier.fillMaxSize()

        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview(){
    SplashScreen()
}


