package com.hxb.rfid_weipu.feature.settings.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hxb.rfid_weipu.core.ui.components.AppTopBar
import com.hxb.rfid_weipu.core.ui.components.BottomActionBar
import com.hxb.rfid_weipu.core.ui.components.DropdownField
import com.hxb.rfid_weipu.core.ui.components.SectionCard
import com.hxb.rfid_weipu.feature.settings.domain.model.SettingsUiState

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    SettingsContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onRegionSelect = viewModel::onRegionSelect,
        onReadPowerSelect = viewModel::onReadPowerSelect,
        onWritePowerSelect = viewModel::onWritePowerSelect,
        onFlipStateSelect = viewModel::onFlipStateSelect,
        onSessionSelect = viewModel::onSessionSelect,
        onSyncModeSelect = viewModel::onSyncModeSelect,
        onSyncPeriodSelect = viewModel::onSyncPeriodSelect,
        onSyncNowClick = viewModel::onSyncNowClick,
        onSaveClick = viewModel::onSaveClick
    )
}

@Composable
private fun SettingsContent(
    uiState: SettingsUiState,
    onBackClick: () -> Unit,
    onRegionSelect: (String) -> Unit,
    onReadPowerSelect: (String) -> Unit,
    onWritePowerSelect: (String) -> Unit,
    onFlipStateSelect: (String) -> Unit,
    onSessionSelect: (String) -> Unit,
    onSyncModeSelect: (String) -> Unit,
    onSyncPeriodSelect: (String) -> Unit,
    onSyncNowClick: () -> Unit,
    onSaveClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(title = "参数设置", userId = uiState.userId, onBackClick = onBackClick)
        },
        bottomBar = {
            BottomActionBar(
                primaryText = "保存设置",
                primaryIcon = Icons.Outlined.Save,
                onPrimaryClick = onSaveClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionCard(title = "RFID 参数", modifier = Modifier.fillMaxWidth()) {
                DropdownField(
                    label = "国家/地区代码",
                    options = uiState.regionOptions,
                    selectedOption = uiState.region,
                    onOptionSelected = onRegionSelect,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropdownField(
                        label = "读取功率",
                        options = uiState.powerOptions,
                        selectedOption = uiState.readPower,
                        onOptionSelected = onReadPowerSelect,
                        modifier = Modifier.weight(1f)
                    )
                    DropdownField(
                        label = "写入功率",
                        options = uiState.powerOptions,
                        selectedOption = uiState.writePower,
                        onOptionSelected = onWritePowerSelect,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropdownField(
                        label = "翻转状态",
                        options = uiState.flipStateOptions,
                        selectedOption = uiState.flipState,
                        onOptionSelected = onFlipStateSelect,
                        modifier = Modifier.weight(1f)
                    )
                    DropdownField(
                        label = "会话机制",
                        options = uiState.sessionOptions,
                        selectedOption = uiState.session,
                        onOptionSelected = onSessionSelect,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            SectionCard(title = "数据库同步", modifier = Modifier.fillMaxWidth()) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    DropdownField(
                        label = "同步机制",
                        options = uiState.syncModeOptions,
                        selectedOption = uiState.syncMode,
                        onOptionSelected = onSyncModeSelect,
                        modifier = Modifier.weight(1f)
                    )
                    DropdownField(
                        label = "周期设置",
                        options = uiState.syncPeriodOptions,
                        selectedOption = uiState.syncPeriod,
                        onOptionSelected = onSyncPeriodSelect,
                        modifier = Modifier.weight(1f),
                        enabled = uiState.isPeriodicSync
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "上次同步：${uiState.lastSyncTime}",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedButton(onClick = onSyncNowClick, shape = RoundedCornerShape(4.dp)) {
                        Icon(imageVector = Icons.Outlined.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "立即同步")
                    }
                }
            }
        }
    }
}
