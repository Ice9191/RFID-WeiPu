package com.hxb.rfid_weipu.feature.inventory.domain.model

/**
 * 盘点阶段：预览盘点表 -> 扫描中（可暂停/续盘）-> 盈亏结果
 */
enum class InventoryStage {
    Preview,
    Scanning,
    Finished
}

/**
 * 扫描阶段的明细分类
 */
enum class InventoryTab {
    Scanned,
    Unscanned,
    Extra
}

/**
 * 盘点明细：bookQuantity 为账面数量（多盘物料为 0），actualQuantity 为实盘数量
 */
data class InventoryItem(
    val materialCode: String,
    val materialName: String,
    val location: String,
    val bookQuantity: Int,
    val actualQuantity: Int
) {
    val difference: Int get() = actualQuantity - bookQuantity
}

/**
 * 电脑端创建并拷贝到 PDA 的盘点任务
 */
data class InventoryTask(
    val id: String,
    val name: String,
    val createdAt: String,
    val items: List<InventoryItem>
)

/**
 * 盘存扫描界面状态
 */
data class InventoryUiState(
    val userId: String = "",
    val tasks: List<InventoryTask> = emptyList(),
    val selectedTask: InventoryTask? = null,
    val stage: InventoryStage = InventoryStage.Preview,
    val isPaused: Boolean = false,
    val selectedTab: InventoryTab = InventoryTab.Scanned
) {
    private val items: List<InventoryItem> get() = selectedTask?.items.orEmpty()

    // 账面应盘物料
    val bookItems: List<InventoryItem> get() = items.filter { it.bookQuantity > 0 }
    val scannedItems: List<InventoryItem> get() = bookItems.filter { it.actualQuantity > 0 }
    val unscannedItems: List<InventoryItem> get() = bookItems.filter { it.actualQuantity == 0 }
    val extraItems: List<InventoryItem> get() = items.filter { it.bookQuantity == 0 }

    // 盈亏结果中存在差异的物料
    val differenceItems: List<InventoryItem> get() = items.filter { it.difference != 0 }
}
