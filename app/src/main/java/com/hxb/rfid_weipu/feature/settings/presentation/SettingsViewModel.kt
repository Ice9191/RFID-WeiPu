package com.hxb.rfid_weipu.feature.settings.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.feature.settings.domain.model.SettingsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {

    private val mockUserId = "352628"
    private val mockRegionOptions = listOf("中国 920-925MHz", "中国 840-845MHz", "美国 902-928MHz", "欧洲 865-868MHz")
    private val mockPowerOptions = (5..33).map { "$it dBm" }
    private val mockFlipStateOptions = listOf("A/B", "A", "B")
    private val mockSessionOptions = listOf("S0", "S1", "S2", "S3")
    private val mockPeriodicSyncMode = "定时同步"
    private val mockSyncModeOptions = listOf(mockPeriodicSyncMode, "手动同步")
    private val mockSyncPeriodOptions = listOf("1h", "6h", "12h", "24h")
    private val mockLastSyncTime = "2026-11-29 08:30"

    private val _uiState = MutableStateFlow(
        SettingsUiState(
            userId = mockUserId,
            regionOptions = mockRegionOptions,
            powerOptions = mockPowerOptions,
            flipStateOptions = mockFlipStateOptions,
            sessionOptions = mockSessionOptions,
            syncModeOptions = mockSyncModeOptions,
            syncPeriodOptions = mockSyncPeriodOptions,
            region = mockRegionOptions.first(),
            readPower = "30 dBm",
            writePower = "25 dBm",
            flipState = mockFlipStateOptions.first(),
            session = mockSessionOptions.first(),
            syncMode = mockPeriodicSyncMode,
            syncPeriod = "24h",
            isPeriodicSync = true,
            lastSyncTime = mockLastSyncTime
        )
    )
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    fun onRegionSelect(region: String) {
        _uiState.update { it.copy(region = region) }
    }

    fun onReadPowerSelect(power: String) {
        _uiState.update { it.copy(readPower = power) }
    }

    fun onWritePowerSelect(power: String) {
        _uiState.update { it.copy(writePower = power) }
    }

    fun onFlipStateSelect(flipState: String) {
        _uiState.update { it.copy(flipState = flipState) }
    }

    fun onSessionSelect(session: String) {
        _uiState.update { it.copy(session = session) }
    }

    /**
     * 只有定时同步时周期设置才可用
     */
    fun onSyncModeSelect(syncMode: String) {
        _uiState.update { it.copy(syncMode = syncMode, isPeriodicSync = syncMode == mockPeriodicSyncMode) }
    }

    fun onSyncPeriodSelect(syncPeriod: String) {
        _uiState.update { it.copy(syncPeriod = syncPeriod) }
    }

    fun onSyncNowClick() {
        // 立即同步数据库逻辑待接入
    }

    fun onSaveClick() {
        // 保存参数并下发到 RFID 模块逻辑待接入
    }
}
