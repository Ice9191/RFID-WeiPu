package com.hxb.rfid_weipu.feature.outbound.domain.model

import com.hxb.rfid_weipu.core.ui.common.MaterialInfo

/**
 * 出库解绑界面状态：material 为扫描标签后查到的物料明细，未扫描时为空
 */
data class OutboundUiState(
    val userId: String = "",
    val epc: String = "",
    val material: MaterialInfo? = null,
    val remark: String = ""
)
