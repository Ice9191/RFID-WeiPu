package com.hxb.rfid_weipu.feature.inbound.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.feature.inbound.domain.model.InboundUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class InboundViewModel @Inject constructor() : ViewModel() {

    private val mockUserId = "352628"
    private val mockSuppliers = listOf("华东化工原料厂", "金陵新材料有限公司", "苏南精细化工厂")
    private val mockMaterialNames = listOf("SYF HJ01", "SYF HJ02", "PPA K305")
    private val mockPlateProvinces = listOf("苏", "皖", "浙", "沪", "鲁", "豫")
    private val mockProductionLines = listOf("A 线", "B 线", "C 线")
    private val mockLocations = listOf("A-01-03", "A-01-12", "B-01-04", "D-04-02")

    private val _uiState = MutableStateFlow(
        InboundUiState(
            userId = mockUserId,
            suppliers = mockSuppliers,
            materialNames = mockMaterialNames,
            plateProvinces = mockPlateProvinces,
            productionLines = mockProductionLines,
            locations = mockLocations,
            plateProvince = mockPlateProvinces.first(),
            inboundDate = SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Date())
        )
    )
    val uiState: StateFlow<InboundUiState> = _uiState.asStateFlow()

    fun onSupplierSelect(supplier: String) {
        _uiState.update { it.copy(supplier = supplier) }
    }

    fun onMaterialNameSelect(materialName: String) {
        updateWithRfidCode { it.copy(materialName = materialName) }
    }

    fun onPlateProvinceSelect(province: String) {
        _uiState.update { it.copy(plateProvince = province) }
    }

    fun onPlateNumberChange(plateNumber: String) {
        _uiState.update { it.copy(plateNumber = plateNumber.uppercase()) }
    }

    fun onProductionLineSelect(productionLine: String) {
        _uiState.update { it.copy(productionLine = productionLine) }
    }

    fun onLocationSelect(location: String) {
        _uiState.update { it.copy(location = location) }
    }

    fun onTripNoChange(tripNo: String) {
        if (isTwoDigits(tripNo)) updateWithRfidCode { it.copy(tripNo = tripNo) }
    }

    fun onPackageNoChange(packageNo: String) {
        if (isTwoDigits(packageNo)) updateWithRfidCode { it.copy(packageNo = packageNo) }
    }

    /**
     * 单车总量单位为吨，最多两位整数、四位小数
     */
    fun onTotalWeightChange(totalWeight: String) {
        if (totalWeight.matches(Regex("""\d{0,2}(\.\d{0,4})?"""))) {
            updateWithRfidCode { it.copy(totalWeight = totalWeight) }
        }
    }

    fun onPackageCountChange(packageCount: String) {
        if (isTwoDigits(packageCount)) updateWithRfidCode { it.copy(packageCount = packageCount) }
    }

    fun onWriteClick() {
        // 写入标签逻辑待接入东集 RFID SDK
    }

    private fun isTwoDigits(value: String): Boolean = value.length <= 2 && value.all(Char::isDigit)

    private fun updateWithRfidCode(transform: (InboundUiState) -> InboundUiState) {
        _uiState.update { state ->
            val newState = transform(state)
            newState.copy(rfidCode = buildRfidCode(newState))
        }
    }

    /**
     * 按标签示例格式生成编码预览：原料名称(10 位，不足补 *)-入库日期-车次编号-包数编号-单包重量
     * 单包重量 = 单车总量 / 单车包数，按示例「0733」推断为千克取整补足 4 位，具体规则待确认
     * 未填写的字段用 - 占位
     */
    private fun buildRfidCode(state: InboundUiState): String {
        if (state.materialName.isBlank()) return ""
        val name = state.materialName.replace(" ", "").take(10).padEnd(10, '*')
        val totalWeight = state.totalWeight.toDoubleOrNull()
        val packageCount = state.packageCount.toIntOrNull()
        val packageWeight = if (totalWeight != null && packageCount != null && packageCount > 0) {
            (totalWeight / packageCount * 1000).roundToInt().toString().padStart(4, '0')
        } else {
            "----"
        }
        return listOf(
            name,
            state.inboundDate,
            state.tripNo.ifBlank { "--" }.padStart(2, '0'),
            state.packageNo.ifBlank { "--" }.padStart(2, '0'),
            packageWeight
        ).joinToString("-")
    }
}
