package com.hxb.rfid_weipu

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.hxb.rfid_weipu.core.theme.RfidWeiPuTheme
import com.hxb.rfid_weipu.navigation.AppNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 登录页背景和各页顶栏均为深色，状态栏统一使用浅色图标
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        setContent {
            RfidWeiPuTheme {
                AppNavHost(onExit = ::finish)
            }
        }
    }
}
