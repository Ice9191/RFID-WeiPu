package com.hxb.rfid_weipu.core.ui.common

/**
 * 物料（原料包）信息，出库解绑与数据查询共用
 * 字段按《RFID问题汇总》中的原料信息定义，后续由后端接口返回
 */
data class MaterialInfo(
    val epc: String,
    val rfidCode: String,
    val supplier: String,
    val materialName: String,
    val truckPlate: String,
    val productionLine: String,
    val location: String,
    val inboundTime: String,
    val tripNo: String,
    val packageNo: String,
    val packageWeight: String,
    val inboundOperator: String,
    val status: String,
    val outboundTime: String?
)
