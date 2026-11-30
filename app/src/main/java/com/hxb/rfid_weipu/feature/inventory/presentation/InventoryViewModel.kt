package com.hxb.rfid_weipu.feature.inventory.presentation

import androidx.lifecycle.ViewModel
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryItem
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryStage
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryTab
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryTask
import com.hxb.rfid_weipu.feature.inventory.domain.model.InventoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class InventoryViewModel @Inject constructor() : ViewModel() {

    private val mockUserId = "352628"

    // 模拟本地盘点表，actualQuantity 为模拟的扫描结果
    private val mockTasks = listOf(
        InventoryTask(
            id = "PD20261128001",
            name = "A 区月度盘点",
            createdAt = "2026-11-28 08:00",
            items = listOf(
                InventoryItem("2056981", "SYF HJ01", "A-01-03", bookQuantity = 10, actualQuantity = 10),
                InventoryItem("2056983", "SYF HJ02", "A-01-12", bookQuantity = 20, actualQuantity = 18),
                InventoryItem("3501698", "PPA K305", "B-01-04", bookQuantity = 30, actualQuantity = 0),
                InventoryItem("2032916", "SYF HJ01", "D-04-02", bookQuantity = 30, actualQuantity = 31),
                InventoryItem("2077105", "PPA K306", "A-02-01", bookQuantity = 0, actualQuantity = 2)
            )
        ),
        InventoryTask(
            id = "PD20261129002",
            name = "B 区抽盘",
            createdAt = "2026-11-29 13:30",
            items = listOf(
                InventoryItem("3501698", "PPA K305", "B-01-04", bookQuantity = 30, actualQuantity = 30),
                InventoryItem("3501702", "PPA K305", "B-02-07", bookQuantity = 12, actualQuantity = 12)
            )
        )
    )

    private val _uiState = MutableStateFlow(
        InventoryUiState(
            userId = mockUserId,
            tasks = mockTasks,
            selectedTask = mockTasks.first()
        )
    )
    val uiState: StateFlow<InventoryUiState> = _uiState.asStateFlow()

    fun onTaskSelect(taskName: String) {
        _uiState.update { state -> state.copy(selectedTask = state.tasks.find { it.name == taskName }) }
    }

    fun onStartClick() {
        _uiState.update { it.copy(stage = InventoryStage.Scanning, isPaused = false) }
    }

    fun onPauseToggle() {
        _uiState.update { it.copy(isPaused = !it.isPaused) }
    }

    fun onTabSelect(tab: InventoryTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun onFinishClick() {
        _uiState.update { it.copy(stage = InventoryStage.Finished) }
    }

    /**
     * 二次复核：回到扫描阶段继续盘点
     */
    fun onRecheckClick() {
        _uiState.update { it.copy(stage = InventoryStage.Scanning, isPaused = false) }
    }

    fun onConfirmClick() {
        // 确认盈亏并更新库存逻辑待接入
    }
}
