package com.hxb.rfid_weipu.feature.home.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.CloudSync
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.LinkOff
import androidx.compose.material.icons.outlined.Radar
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.hxb.rfid_weipu.R
import com.hxb.rfid_weipu.core.theme.BrandBlueDark
import com.hxb.rfid_weipu.core.theme.InboundColor
import com.hxb.rfid_weipu.core.theme.InventoryColor
import com.hxb.rfid_weipu.core.theme.OutboundColor
import com.hxb.rfid_weipu.core.theme.QueryColor
import com.hxb.rfid_weipu.core.theme.SettingsColor
import com.hxb.rfid_weipu.core.ui.components.AppTopBar
import com.hxb.rfid_weipu.core.ui.components.BottomActionBar
import com.hxb.rfid_weipu.feature.home.domain.model.HomeModule
import com.hxb.rfid_weipu.feature.home.domain.model.HomeUiState

/**
 * 主菜单模块的展示信息
 */
private data class ModuleEntry(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val color: Color,
    val onClick: () -> Unit
)

@Composable
fun HomeScreen(
    onInboundClick: () -> Unit,
    onOutboundClick: () -> Unit,
    onInventoryClick: () -> Unit,
    onQueryClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onLogoutClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeContent(
        uiState = uiState,
        onInboundClick = onInboundClick,
        onOutboundClick = onOutboundClick,
        onInventoryClick = onInventoryClick,
        onQueryClick = onQueryClick,
        onSettingsClick = onSettingsClick,
        onLogoutClick = onLogoutClick
    )
}

@Composable
private fun HomeContent(
    uiState: HomeUiState,
    onInboundClick: () -> Unit,
    onOutboundClick: () -> Unit,
    onInventoryClick: () -> Unit,
    onQueryClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val entries = uiState.modules.map { module ->
        when (module) {
            HomeModule.Inbound -> ModuleEntry("入库绑定", "录入原料信息并写入 RFID 标签", Icons.Outlined.Link, InboundColor, onInboundClick)
            HomeModule.Outbound -> ModuleEntry("出库解绑", "扫描标签确认出库并初始化", Icons.Outlined.LinkOff, OutboundColor, onOutboundClick)
            HomeModule.Inventory -> ModuleEntry("盘存扫描", "按盘点表扫描在库物料", Icons.Outlined.Radar, InventoryColor, onInventoryClick)
            HomeModule.Query -> ModuleEntry("数据查询", "查询物料状态与异常处理", Icons.Outlined.Search, QueryColor, onQueryClick)
            HomeModule.Settings -> ModuleEntry("参数设置", "RFID 参数与数据库同步", Icons.Outlined.Settings, SettingsColor, onSettingsClick)
        }
    }
    Scaffold(
        topBar = {
            AppTopBar(title = stringResource(R.string.app_name), userId = uiState.userId)
        },
        bottomBar = {
            BottomActionBar(
                primaryText = "登出",
                primaryIcon = Icons.AutoMirrored.Outlined.Logout,
                onPrimaryClick = onLogoutClick
            )
        }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                WelcomeCard(uiState = uiState)
            }
            items(entries, key = { it.title }) { entry ->
                ModuleTile(entry = entry)
            }
        }
    }
}

@Composable
private fun WelcomeCard(uiState: HomeUiState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(listOf(MaterialTheme.colorScheme.primary, BrandBlueDark)),
                RoundedCornerShape(8.dp)
            )
            .padding(16.dp)
    ) {
        Text(
            text = "您好，${uiState.userId}",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = uiState.department,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White.copy(alpha = 0.8f)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.CloudSync,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = "上次同步 ${uiState.lastSyncTime}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
private fun ModuleTile(entry: ModuleEntry) {
    Card(
        onClick = entry.onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 132.dp),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = entry.color, contentColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Color.White.copy(alpha = 0.18f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = entry.icon, contentDescription = null, modifier = Modifier.size(26.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = entry.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = entry.description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.White.copy(alpha = 0.85f)
            )
        }
    }
}
