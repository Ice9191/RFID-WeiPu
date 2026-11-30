package com.hxb.rfid_weipu.feature.inbound.domain.model

/**
 * 入库绑定界面状态
 * 字段按《RFID问题汇总》中的原料信息定义；rfidCode 为按标签格式生成的写入内容预览
 */
data class InboundUiState(
    val userId: String = "",
    val suppliers: List<String> = emptyList(),
    val materialNames: List<String> = emptyList(),
    val plateProvinces: List<String> = emptyList(),
    val productionLines: List<String> = emptyList(),
    val locations: List<String> = emptyList(),
    val supplier: String = "",
    val materialName: String = "",
    val plateProvince: String = "",
    val plateNumber: String = "",
    val productionLine: String = "",
    val location: String = "",
    val inboundDate: String = "",
    val tripNo: String = "",
    val packageNo: String = "",
    val totalWeight: String = "",
    val packageCount: String = "",
    val rfidCode: String = ""
)
