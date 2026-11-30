package com.hxb.rfid_weipu.feature.settings.domain.model

/**
 * 参数设置界面状态：RFID 工作参数与数据库同步机制
 * 各 xxxOptions 为下拉选项，对应的同名字段为当前选中值
 */
data class SettingsUiState(
    val userId: String = "",
    val regionOptions: List<String> = emptyList(),
    val powerOptions: List<String> = emptyList(),
    val flipStateOptions: List<String> = emptyList(),
    val sessionOptions: List<String> = emptyList(),
    val syncModeOptions: List<String> = emptyList(),
    val syncPeriodOptions: List<String> = emptyList(),
    val region: String = "",
    val readPower: String = "",
    val writePower: String = "",
    val flipState: String = "",
    val session: String = "",
    val syncMode: String = "",
    val syncPeriod: String = "",
    val isPeriodicSync: Boolean = false,
    val lastSyncTime: String = ""
)
