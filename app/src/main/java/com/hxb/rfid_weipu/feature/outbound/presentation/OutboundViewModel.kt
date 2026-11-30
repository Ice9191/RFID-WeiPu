package com.hxb.rfid_weipu.feature.outbound.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.core.ui.common.MaterialInfo
import com.hxb.rfid_weipu.feature.outbound.domain.model.OutboundUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OutboundViewModel @Inject constructor() : ViewModel() {

    private val mockUserId = "352628"
    private val mockScannedEpc = "E28068940000501234ABCD01"

    // 模拟扫描标签后查到的物料明细
    private val mockMaterial = MaterialInfo(
        epc = mockScannedEpc,
        rfidCode = "SYFHJ01***-20261128-03-05-0733",
        supplier = "华东化工原料厂",
        materialName = "SYF HJ01",
        truckPlate = "苏A12345",
        productionLine = "A 线",
        location = "A-01-03",
        inboundTime = "2026-11-28 09:42",
        tripNo = "03",
        packageNo = "05",
        packageWeight = "0.733 吨",
        inboundOperator = "352628",
        status = "在库",
        outboundTime = null
    )

    private val _uiState = MutableStateFlow(
        OutboundUiState(
            userId = mockUserId,
            epc = mockScannedEpc,
            material = mockMaterial
        )
    )
    val uiState: StateFlow<OutboundUiState> = _uiState.asStateFlow()

    fun onRemarkChange(remark: String) {
        _uiState.update { it.copy(remark = remark) }
    }

    fun onConfirmClick() {
        // 出库确认及初始化标签 user 区逻辑待接入
    }
}
