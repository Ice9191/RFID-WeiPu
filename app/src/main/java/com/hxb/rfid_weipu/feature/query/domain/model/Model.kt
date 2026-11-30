package com.hxb.rfid_weipu.feature.query.domain.model

import com.hxb.rfid_weipu.core.ui.common.MaterialInfo

/**
 * 数据查询界面状态
 * exceptionTarget 非空时显示异常处理弹窗，selectedExceptionStatus 为弹窗中选中的目标状态
 */
data class QueryUiState(
    val userId: String = "",
    val suppliers: List<String> = emptyList(),
    val materialNames: List<String> = emptyList(),
    val supplier: String = "",
    val materialName: String = "",
    val epc: String = "",
    val results: List<MaterialInfo> = emptyList(),
    val exceptionStatuses: List<String> = emptyList(),
    val exceptionTarget: MaterialInfo? = null,
    val selectedExceptionStatus: String = ""
)
