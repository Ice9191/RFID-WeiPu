package com.hxb.rfid_weipu.feature.home.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.feature.home.domain.model.HomeModule
import com.hxb.rfid_weipu.feature.home.domain.model.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    private val mockUserId = "352628"
    private val mockDepartment = "仓储部"
    private val mockLastSyncTime = "2026-11-29 08:30"

    // 模拟当前用户拥有权限的功能模块
    private val mockModules = listOf(
        HomeModule.Inbound,
        HomeModule.Inventory,
        HomeModule.Outbound,
        HomeModule.Query,
        HomeModule.Settings
    )

    private val _uiState = MutableStateFlow(
        HomeUiState(
            userId = mockUserId,
            department = mockDepartment,
            lastSyncTime = mockLastSyncTime,
            modules = mockModules
        )
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
}
