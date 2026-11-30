package com.hxb.rfid_weipu.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.hxb.rfid_weipu.core.ui.common.MaterialInfo

/**
 * 物料信息卡片：展示原料包的标签编码、入库信息和当前状态
 * action 为可选的底部操作区，例如数据查询中的异常处理按钮
 */
@Composable
fun MaterialInfoCard(
    info: MaterialInfo,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null
) {
    val rows = buildList {
        add("原料厂家" to info.supplier)
        add("卡车车牌" to info.truckPlate)
        add("生产线号" to info.productionLine)
        add("库位编号" to info.location)
        add("车次编号" to info.tripNo)
        add("包数编号" to info.packageNo)
        add("单包重量" to info.packageWeight)
        add("入库时间" to info.inboundTime)
        add("入库人员" to info.inboundOperator)
        info.outboundTime?.let { add("出库时间" to it) }
    }
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = info.materialName,
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                StatusTag(status = info.status)
            }
            Text(
                text = info.rfidCode,
                style = MaterialTheme.typography.bodySmall,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "EPC  ${info.epc}",
                style = MaterialTheme.typography.bodySmall,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
            rows.forEach { (label, value) ->
                InfoRow(label = label, value = value)
            }
            if (action != null) {
                HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
                action()
            }
        }
    }
}

@Composable
private fun StatusTag(status: String) {
    Surface(
        shape = RoundedCornerShape(4.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            modifier = Modifier.width(76.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}
