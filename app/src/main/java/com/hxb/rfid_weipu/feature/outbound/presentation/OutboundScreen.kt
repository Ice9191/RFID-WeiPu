package com.hxb.rfid_weipu.feature.outbound.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Nfc
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hxb.rfid_weipu.core.ui.components.AppTopBar
import com.hxb.rfid_weipu.core.ui.components.BottomActionBar
import com.hxb.rfid_weipu.core.ui.components.MaterialInfoCard
import com.hxb.rfid_weipu.core.ui.components.ScanTextField
import com.hxb.rfid_weipu.core.ui.components.SectionCard
import com.hxb.rfid_weipu.feature.outbound.domain.model.OutboundUiState

@Composable
fun OutboundScreen(
    onBackClick: () -> Unit,
    viewModel: OutboundViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    OutboundContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onRemarkChange = viewModel::onRemarkChange,
        onConfirmClick = viewModel::onConfirmClick
    )
}

@Composable
private fun OutboundContent(
    uiState: OutboundUiState,
    onBackClick: () -> Unit,
    onRemarkChange: (String) -> Unit,
    onConfirmClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(title = "出库解绑", userId = uiState.userId, onBackClick = onBackClick)
        },
        bottomBar = {
            BottomActionBar(
                primaryText = "出库确认",
                primaryIcon = Icons.Outlined.CheckCircle,
                onPrimaryClick = onConfirmClick,
                primaryEnabled = uiState.material != null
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
            ScanTextField(
                value = uiState.epc,
                onValueChange = {},
                label = "物料 RFID",
                placeholder = "请扣动扳机扫描物料 RFID 标签",
                readOnly = true,
                icon = Icons.Outlined.Nfc,
                modifier = Modifier.fillMaxWidth()
            )
            val material = uiState.material
            if (material != null) {
                MaterialInfoCard(info = material, modifier = Modifier.fillMaxWidth())
            } else {
                SectionCard(title = "物料明细", modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "扫描标签后显示物料明细",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            SectionCard(title = "出库信息", modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = uiState.remark,
                    onValueChange = onRemarkChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = "可选参数") },
                    placeholder = { Text(text = "选填") },
                    minLines = 2
                )
                Text(
                    text = "确认出库后，将同时初始化标签 user 区数据",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
