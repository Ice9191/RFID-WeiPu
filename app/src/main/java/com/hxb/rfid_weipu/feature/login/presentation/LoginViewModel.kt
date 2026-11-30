package com.hxb.rfid_weipu.feature.login.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.feature.login.domain.model.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    // 模拟同步到 PDA 的人员数据：工号 -> 部门
    private val mockUsers = mapOf(
        "352628" to "仓储部",
        "352629" to "生产部",
        "100001" to "质检部"
    )

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    /**
     * 输入工号后根据人员数据带出部门，找不到时清空部门
     */
    fun onUserIdChange(userId: String) {
        _uiState.update { it.copy(userId = userId, department = mockUsers[userId].orEmpty()) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onPasswordVisibilityToggle() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }
}
