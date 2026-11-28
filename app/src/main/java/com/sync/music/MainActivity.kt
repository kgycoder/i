package com.sync.music

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sync.music.ui.SyncApp
import com.sync.music.ui.theme.SyncTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            // 플로팅 내비게이션 바 뒤로 콘텐츠가 비치도록 시스템 내비게이션 바 스크림을 끈다.
            window.isNavigationBarContrastEnforced = false
        }
        setContent {
            SyncTheme {
                SyncApp()
            }
        }
    }
}
