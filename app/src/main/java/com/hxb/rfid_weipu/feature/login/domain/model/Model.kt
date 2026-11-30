package com.hxb.rfid_weipu.feature.login.domain.model

/**
 * 登录页界面状态
 */
data class LoginUiState(
    val userId: String = "",
    val password: String = "",
    val department: String = "",
    val isPasswordVisible: Boolean = false
)
