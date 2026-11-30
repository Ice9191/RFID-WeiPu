package com.hxb.rfid_weipu.navigation

import kotlinx.serialization.Serializable

// 页面路由统一无参数，业务数据通过 ViewModel 获取

@Serializable
data object LoginRoute

@Serializable
data object HomeRoute

@Serializable
data object InboundRoute

@Serializable
data object OutboundRoute

@Serializable
data object InventoryRoute

@Serializable
data object QueryRoute

@Serializable
data object SettingsRoute
