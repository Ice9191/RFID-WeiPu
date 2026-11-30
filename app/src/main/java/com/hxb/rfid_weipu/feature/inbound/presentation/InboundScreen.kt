package com.hxb.rfid_weipu.feature.inbound.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hxb.rfid_weipu.core.ui.components.AppTopBar
import com.hxb.rfid_weipu.core.ui.components.BottomActionBar
import com.hxb.rfid_weipu.core.ui.components.DropdownField
import com.hxb.rfid_weipu.core.ui.components.SectionCard
import com.hxb.rfid_weipu.feature.inbound.domain.model.InboundUiState

@Composable
fun InboundScreen(
    onBackClick: () -> Unit,
    viewModel: InboundViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    InboundContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onSupplierSelect = viewModel::onSupplierSelect,
        onMaterialNameSelect = viewModel::onMaterialNameSelect,
        onPlateProvinceSelect = viewModel::onPlateProvinceSelect,
        onPlateNumberChange = viewModel::onPlateNumberChange,
        onProductionLineSelect = viewModel::onProductionLineSelect,
        onLocationSelect = viewModel::onLocationSelect,
        onTripNoChange = viewModel::onTripNoChange,
        onPackageNoChange = viewModel::onPackageNoChange,
        onTotalWeightChange = viewModel::onTotalWeightChange,
        onPackageCountChange = viewModel::onPackageCountChange,
        onWriteClick = viewModel::onWriteClick
    )
}

@Composable
private fun InboundContent(
    uiState: InboundUiState,
    onBackClick: () -> Unit,
    onSupplierSelect: (String) -> Unit,
    onMaterialNameSelect: (String) -> Unit,
    onPlateProvinceSelect: (String) -> Unit,
    onPlateNumberChange: (String) -> Unit,
    onProductionLineSelect: (String) -> Unit,
    onLocationSelect: (String) -> Unit,
    onTripNoChange: (String) -> Unit,
    onPackageNoChange: (String) -> Unit,
    onTotalWeightChange: (String) -> Unit,
    onPackageCountChange: (String) -> Unit,
    onWriteClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(title = "入库绑定", userId = uiState.userId, onBackClick = onBackClick)
        },
        bottomBar = {
            BottomActionBar(
                primaryText = "写入标签",
                primaryIcon = Icons.Outlined.EditNote,
                onPrimaryClick = onWriteClick,
                primaryEnabled = uiState.rfidCode.isNotEmpty()
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionCard(title = "原料信息", modifier = Modifier.fillMaxWidth()) {
                DropdownField(
                    label = "原料厂家",
                    options = uiState.suppliers,
                    selectedOption = uiState.supplier,
                    onOptionSelected = onSupplierSelect,
                    modifier = Modifier.fillMaxWidth()
                )
                DropdownField(
                    label = "原料名称",
                    options = uiState.materialNames,
                    selectedOption = uiState.materialName,
                    onOptionSelected = onMaterialNameSelect,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropdownField(
                        label = "省份",
                        options = uiState.plateProvinces,
                        selectedOption = uiState.plateProvince,
                        onOptionSelected = onPlateProvinceSelect,
                        modifier = Modifier.width(104.dp)
                    )
                    OutlinedTextField(
                        value = uiState.plateNumber,
                        onValueChange = onPlateNumberChange,
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        label = { Text(text = "卡车车牌") },
                        placeholder = { Text(text = "如 A12345") }
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropdownField(
                        label = "生产线号",
                        options = uiState.productionLines,
                        selectedOption = uiState.productionLine,
                        onOptionSelected = onProductionLineSelect,
                        modifier = Modifier.weight(1f)
                    )
                    DropdownField(
                        label = "库位编号",
                        options = uiState.locations,
                        selectedOption = uiState.location,
                        onOptionSelected = onLocationSelect,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            SectionCard(title = "车次与称重", modifier = Modifier.fillMaxWidth()) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField(
                        value = uiState.tripNo,
                        onValueChange = onTripNoChange,
                        label = "车次编号",
                        placeholder = "两位数字",
                        modifier = Modifier.weight(1f)
                    )
                    NumberField(
                        value = uiState.packageNo,
                        onValueChange = onPackageNoChange,
                        label = "包数编号",
                        placeholder = "两位数字",
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NumberField(
                        value = uiState.totalWeight,
                        onValueChange = onTotalWeightChange,
                        label = "单车总量（吨）",
                        placeholder = "如 14.6600",
                        modifier = Modifier.weight(1f),
                        isDecimal = true
                    )
                    NumberField(
                        value = uiState.packageCount,
                        onValueChange = onPackageCountChange,
                        label = "单车包数",
                        placeholder = "两位整数",
                        modifier = Modifier.weight(1f)
                    )
                }
                OutlinedTextField(
                    value = uiState.inboundDate,
                    onValueChange = {},
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    singleLine = true,
                    label = { Text(text = "入库日期（自动获取）") }
                )
            }
            SectionCard(title = "RFID 编码预览", modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = uiState.rfidCode.ifEmpty { "选择原料名称后自动生成" },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(4.dp))
                        .padding(12.dp),
                    style = MaterialTheme.typography.bodyLarge,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold,
                    color = if (uiState.rfidCode.isEmpty()) {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    } else {
                        MaterialTheme.colorScheme.primary
                    }
                )
                Text(
                    text = "格式：原料名称(10位)-入库日期-车次编号-包数编号-单包重量",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    isDecimal: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        singleLine = true,
        label = { Text(text = label, maxLines = 1) },
        placeholder = { Text(text = placeholder, maxLines = 1) },
        keyboardOptions = KeyboardOptions(
            keyboardType = if (isDecimal) KeyboardType.Decimal else KeyboardType.Number
        )
    )
}
