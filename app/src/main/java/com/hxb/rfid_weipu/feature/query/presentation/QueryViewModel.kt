package com.hxb.rfid_weipu.feature.query.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.core.ui.common.MaterialInfo
import com.hxb.rfid_weipu.feature.query.domain.model.QueryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class QueryViewModel @Inject constructor() : ViewModel() {

    private val mockUserId = "352628"
    private val mockSuppliers = listOf("华东化工原料厂", "金陵新材料有限公司", "苏南精细化工厂")
    private val mockMaterialNames = listOf("SYF HJ01", "SYF HJ02", "PPA K305")
    private val mockExceptionStatuses = listOf("出库", "报废")

    // 模拟查询结果
    private val mockResults = listOf(
        MaterialInfo(
            epc = "E28068940000501234ABCD01",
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
        ),
        MaterialInfo(
            epc = "E28068940000501234ABCD02",
            rfidCode = "SYFHJ01***-20261126-01-12-0680",
            supplier = "华东化工原料厂",
            materialName = "SYF HJ01",
            truckPlate = "皖B66881",
            productionLine = "B 线",
            location = "D-04-02",
            inboundTime = "2026-11-26 15:10",
            tripNo = "01",
            packageNo = "12",
            packageWeight = "0.680 吨",
            inboundOperator = "352629",
            status = "已出库",
            outboundTime = "2026-11-29 10:05"
        )
    )

    private val _uiState = MutableStateFlow(
        QueryUiState(
            userId = mockUserId,
            suppliers = mockSuppliers,
            materialNames = mockMaterialNames,
            results = mockResults,
            exceptionStatuses = mockExceptionStatuses
        )
    )
    val uiState: StateFlow<QueryUiState> = _uiState.asStateFlow()

    fun onSupplierSelect(supplier: String) {
        _uiState.update { it.copy(supplier = supplier) }
    }

    fun onMaterialNameSelect(materialName: String) {
        _uiState.update { it.copy(materialName = materialName) }
    }

    fun onEpcChange(epc: String) {
        _uiState.update { it.copy(epc = epc) }
    }

    fun onResetClick() {
        _uiState.update { it.copy(supplier = "", materialName = "", epc = "") }
    }

    fun onQueryClick() {
        // 按条件查询逻辑待接入
    }

    fun onExceptionClick(material: MaterialInfo) {
        _uiState.update { it.copy(exceptionTarget = material, selectedExceptionStatus = "") }
    }

    fun onExceptionStatusSelect(status: String) {
        _uiState.update { it.copy(selectedExceptionStatus = status) }
    }

    fun onExceptionDismiss() {
        _uiState.update { it.copy(exceptionTarget = null, selectedExceptionStatus = "") }
    }

    fun onExceptionConfirm() {
        // 更新标签数据与后台状态逻辑待接入
        onExceptionDismiss()
    }
}
