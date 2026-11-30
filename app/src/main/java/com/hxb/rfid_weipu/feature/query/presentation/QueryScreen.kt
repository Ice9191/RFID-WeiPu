package com.hxb.rfid_weipu.feature.query.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterAlt
import androidx.compose.material.icons.outlined.Nfc
import androidx.compose.material.icons.outlined.ReportProblem
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hxb.rfid_weipu.core.ui.common.MaterialInfo
import com.hxb.rfid_weipu.core.ui.components.AppTopBar
import com.hxb.rfid_weipu.core.ui.components.BottomActionBar
import com.hxb.rfid_weipu.core.ui.components.DropdownField
import com.hxb.rfid_weipu.core.ui.components.MaterialInfoCard
import com.hxb.rfid_weipu.core.ui.components.ScanTextField
import com.hxb.rfid_weipu.core.ui.components.SectionCard
import com.hxb.rfid_weipu.feature.query.domain.model.QueryUiState

@Composable
fun QueryScreen(
    onBackClick: () -> Unit,
    viewModel: QueryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    QueryContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onSupplierSelect = viewModel::onSupplierSelect,
        onMaterialNameSelect = viewModel::onMaterialNameSelect,
        onEpcChange = viewModel::onEpcChange,
        onResetClick = viewModel::onResetClick,
        onQueryClick = viewModel::onQueryClick,
        onExceptionClick = viewModel::onExceptionClick,
        onExceptionStatusSelect = viewModel::onExceptionStatusSelect,
        onExceptionDismiss = viewModel::onExceptionDismiss,
        onExceptionConfirm = viewModel::onExceptionConfirm
    )
}

@Composable
private fun QueryContent(
    uiState: QueryUiState,
    onBackClick: () -> Unit,
    onSupplierSelect: (String) -> Unit,
    onMaterialNameSelect: (String) -> Unit,
    onEpcChange: (String) -> Unit,
    onResetClick: () -> Unit,
    onQueryClick: () -> Unit,
    onExceptionClick: (MaterialInfo) -> Unit,
    onExceptionStatusSelect: (String) -> Unit,
    onExceptionDismiss: () -> Unit,
    onExceptionConfirm: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(title = "数据查询", userId = uiState.userId, onBackClick = onBackClick)
        },
        bottomBar = {
            BottomActionBar(
                primaryText = "查询",
                primaryIcon = Icons.Outlined.FilterAlt,
                onPrimaryClick = onQueryClick,
                secondaryText = "重置",
                secondaryIcon = Icons.Outlined.RestartAlt,
                onSecondaryClick = onResetClick
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SectionCard(title = "查询条件", modifier = Modifier.fillMaxWidth()) {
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
                    ScanTextField(
                        value = uiState.epc,
                        onValueChange = onEpcChange,
                        label = "物料 RFID",
                        placeholder = "请扫描物料 RFID 标签",
                        icon = Icons.Outlined.Nfc,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            item {
                Text(
                    text = "查询结果（${uiState.results.size}）",
                    modifier = Modifier.padding(top = 4.dp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            if (uiState.results.isEmpty()) {
                item {
                    Text(
                        text = "暂无符合条件的物料",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            items(uiState.results, key = { it.epc }) { material ->
                MaterialInfoCard(
                    info = material,
                    modifier = Modifier.fillMaxWidth(),
                    action = {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Spacer(modifier = Modifier.weight(1f))
                            TextButton(
                                onClick = { onExceptionClick(material) },
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.ReportProblem,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(text = "异常处理")
                            }
                        }
                    }
                )
            }
        }
    }
    val target = uiState.exceptionTarget
    if (target != null) {
        ExceptionDialog(
            material = target,
            statuses = uiState.exceptionStatuses,
            selectedStatus = uiState.selectedExceptionStatus,
            onStatusSelect = onExceptionStatusSelect,
            onDismiss = onExceptionDismiss,
            onConfirm = onExceptionConfirm
        )
    }
}

@Composable
private fun ExceptionDialog(
    material: MaterialInfo,
    statuses: List<String>,
    selectedStatus: String,
    onStatusSelect: (String) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "异常处理") },
        text = {
            Column(modifier = Modifier.selectableGroup()) {
                Text(
                    text = "${material.materialName} · 当前状态：${material.status}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.size(8.dp))
                statuses.forEach { status ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = status == selectedStatus,
                                onClick = { onStatusSelect(status) },
                                role = Role.RadioButton
                            )
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(selected = status == selectedStatus, onClick = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = "变更为「$status」")
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onConfirm,
                enabled = selectedStatus.isNotEmpty(),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(text = "确认")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss, shape = RoundedCornerShape(4.dp)) {
                Text(text = "取消")
            }
        }
    )
}
