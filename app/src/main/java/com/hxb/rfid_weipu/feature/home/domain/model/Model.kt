package com.hxb.rfid_weipu.feature.home.domain.model

/**
 * 主菜单功能模块，当前用户可见的模块由权限数据决定
 */
enum class HomeModule {
    Inbound,
    Outbound,
    Inventory,
    Query,
    Settings
}

/**
 * 主菜单界面状态
 */
data class HomeUiState(
    val userId: String = "",
    val department: String = "",
    val lastSyncTime: String = "",
    val modules: List<HomeModule> = emptyList()
)
