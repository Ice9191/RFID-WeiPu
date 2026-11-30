package com.hxb.rfid_weipu.feature.inventory.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DoneAll
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.outlined.PlayArrow
import androidx.compose.material.icons.outlined.Replay
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hxb.rfid_weipu.core.theme.ErrorRed
import com.hxb.rfid_weipu.core.theme.SuccessGreen
import com.hxb.rfid_weipu.core.theme.WarningOrange
import com.hxb.rfid_weipu.core.ui.components.AppTopBar
import com.hxb.rfid_weipu.core.ui.components.BottomActionBar
import com.hxb.rfid_weipu.core.ui.components.DropdownField
import com.hxb.rfid_weipu.core.ui.components.SectionCard
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryItem
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryStage
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryTab
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryUiState

@Composable
fun InventoryScreen(
    onBackClick: () -> Unit,
    viewModel: InventoryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    InventoryContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onTaskSelect = viewModel::onTaskSelect,
        onStartClick = viewModel::onStartClick,
        onPauseToggle = viewModel::onPauseToggle,
        onTabSelect = viewModel::onTabSelect,
        onFinishClick = viewModel::onFinishClick,
        onRecheckClick = viewModel::onRecheckClick,
        onConfirmClick = viewModel::onConfirmClick
    )
}

@Composable
private fun InventoryContent(
    uiState: InventoryUiState,
    onBackClick: () -> Unit,
    onTaskSelect: (String) -> Unit,
    onStartClick: () -> Unit,
    onPauseToggle: () -> Unit,
    onTabSelect: (InventoryTab) -> Unit,
    onFinishClick: () -> Unit,
    onRecheckClick: () -> Unit,
    onConfirmClick: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(title = "盘存扫描", userId = uiState.userId, onBackClick = onBackClick)
        },
        bottomBar = {
            when (uiState.stage) {
                InventoryStage.Preview -> BottomActionBar(
                    primaryText = "开始盘点",
                    primaryIcon = Icons.Outlined.PlayArrow,
                    onPrimaryClick = onStartClick,
                    primaryEnabled = uiState.bookItems.isNotEmpty()
                )

                InventoryStage.Scanning -> BottomActionBar(
                    primaryText = "完成盘点",
                    primaryIcon = Icons.Outlined.DoneAll,
                    onPrimaryClick = onFinishClick,
                    secondaryText = if (uiState.isPaused) "继续" else "暂停",
                    secondaryIcon = if (uiState.isPaused) Icons.Outlined.PlayArrow else Icons.Outlined.Pause,
                    onSecondaryClick = onPauseToggle
                )

                InventoryStage.Finished -> BottomActionBar(
                    primaryText = "确认更新库存",
                    primaryIcon = Icons.Outlined.CheckCircle,
                    onPrimaryClick = onConfirmClick,
                    secondaryText = "二次复核",
                    secondaryIcon = Icons.Outlined.Replay,
                    onSecondaryClick = onRecheckClick
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState.stage) {
                InventoryStage.Preview -> PreviewSection(uiState = uiState, onTaskSelect = onTaskSelect)
                InventoryStage.Scanning -> ScanningSection(uiState = uiState, onTabSelect = onTabSelect)
                InventoryStage.Finished -> ResultSection(uiState = uiState)
            }
        }
    }
}

@Composable
private fun ColumnScope.PreviewSection(
    uiState: InventoryUiState,
    onTaskSelect: (String) -> Unit
) {
    val task = uiState.selectedTask
    Column(
        modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        DropdownField(
            label = "数据源",
            options = uiState.tasks.map { it.name },
            selectedOption = task?.name.orEmpty(),
            onOptionSelected = onTaskSelect,
            placeholder = "选择本地盘点表",
            modifier = Modifier.fillMaxWidth()
        )
        if (task != null) {
            Text(
                text = "任务号 ${task.id} · 创建于 ${task.createdAt}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            text = "待盘预览（${uiState.bookItems.size}）",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
    InventoryItemList(
        items = uiState.bookItems,
        emptyText = "请选择盘点表",
        modifier = Modifier.weight(1f)
    ) { item ->
        QuantityText(label = "账面", value = item.bookQuantity)
    }
}

@Composable
private fun ColumnScope.ScanningSection(
    uiState: InventoryUiState,
    onTabSelect: (InventoryTab) -> Unit
) {
    val bookCount = uiState.bookItems.size
    val progress = if (bookCount == 0) 0f else uiState.scannedItems.size.toFloat() / bookCount
    SectionCard(
        title = uiState.selectedTask?.name.orEmpty(),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        StatusTag(
            text = if (uiState.isPaused) "已暂停" else "盘点中",
            color = if (uiState.isPaused) WarningOrange else SuccessGreen
        )
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth()
        )
        Row(modifier = Modifier.fillMaxWidth()) {
            StatItem(label = "应盘", value = bookCount, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
            StatItem(label = "已盘", value = uiState.scannedItems.size, color = SuccessGreen, modifier = Modifier.weight(1f))
            StatItem(label = "未盘", value = uiState.unscannedItems.size, color = WarningOrange, modifier = Modifier.weight(1f))
            StatItem(label = "多盘", value = uiState.extraItems.size, color = ErrorRed, modifier = Modifier.weight(1f))
        }
    }
    val tabItems = when (uiState.selectedTab) {
        InventoryTab.Scanned -> uiState.scannedItems
        InventoryTab.Unscanned -> uiState.unscannedItems
        InventoryTab.Extra -> uiState.extraItems
    }
    SecondaryTabRow(selectedTabIndex = uiState.selectedTab.ordinal) {
        InventoryTab.entries.forEach { tab ->
            val (title, count) = when (tab) {
                InventoryTab.Scanned -> "已盘" to uiState.scannedItems.size
                InventoryTab.Unscanned -> "未盘" to uiState.unscannedItems.size
                InventoryTab.Extra -> "多盘" to uiState.extraItems.size
            }
            Tab(
                selected = uiState.selectedTab == tab,
                onClick = { onTabSelect(tab) },
                text = { Text(text = "$title $count") }
            )
        }
    }
    InventoryItemList(
        items = tabItems,
        emptyText = "暂无物料",
        modifier = Modifier.weight(1f)
    ) { item ->
        Column(horizontalAlignment = Alignment.End) {
            QuantityText(label = "账面", value = item.bookQuantity)
            QuantityText(label = "实盘", value = item.actualQuantity)
        }
    }
}

@Composable
private fun ColumnScope.ResultSection(uiState: InventoryUiState) {
    val profitCount = uiState.differenceItems.count { it.difference > 0 }
    val lossCount = uiState.differenceItems.count { it.difference < 0 }
    val matchedCount = uiState.bookItems.count { it.difference == 0 }
    SectionCard(
        title = "盈亏报表",
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            StatItem(label = "盘盈", value = profitCount, color = SuccessGreen, modifier = Modifier.weight(1f))
            StatItem(label = "盘亏", value = lossCount, color = ErrorRed, modifier = Modifier.weight(1f))
            StatItem(label = "一致", value = matchedCount, color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
        }
    }
    Text(
        text = "差异明细（${uiState.differenceItems.size}）",
        modifier = Modifier.padding(horizontal = 16.dp),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold
    )
    InventoryItemList(
        items = uiState.differenceItems,
        emptyText = "账实一致，无差异",
        modifier = Modifier.weight(1f)
    ) { item ->
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = if (item.difference > 0) "+${item.difference}" else item.difference.toString(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = if (item.difference > 0) SuccessGreen else ErrorRed
            )
            Text(
                text = "${item.bookQuantity} → ${item.actualQuantity}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun InventoryItemList(
    items: List<InventoryItem>,
    emptyText: String,
    modifier: Modifier = Modifier,
    trailing: @Composable (InventoryItem) -> Unit
) {
    if (items.isEmpty()) {
        Box(modifier = modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = emptyText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(items) { index, item ->
            InventoryItemRow(index = index + 1, item = item, trailing = { trailing(item) })
        }
    }
}

@Composable
private fun InventoryItemRow(
    index: Int,
    item: InventoryItem,
    trailing: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .widthIn(min = 28.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(4.dp))
                    .padding(horizontal = 6.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = index.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    textAlign = TextAlign.Center
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.materialCode,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${item.materialName} · 库位 ${item.location}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            trailing()
        }
    }
}

@Composable
private fun QuantityText(label: String, value: Int) {
    Text(
        text = "$label $value",
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Medium
    )
}

@Composable
private fun StatItem(label: String, value: Int, color: Color, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun StatusTag(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.12f),
        contentColor = color
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(color, RoundedCornerShape(4.dp))
            )
            Text(text = text, style = MaterialTheme.typography.labelMedium)
        }
    }
}
