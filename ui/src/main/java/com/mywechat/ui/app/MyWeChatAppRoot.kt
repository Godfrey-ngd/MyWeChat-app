package com.mywechat.ui.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mywechat.domain.navigation.WeChatTab
import com.mywechat.domain.user.UserProfile
import com.mywechat.ui.theme.MyWeChatTheme

data class HomeUiState(
    val profile: UserProfile,
    val selectedTab: WeChatTab,
    val tabs: List<WeChatTab> = WeChatTab.entries.toList(),
)

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun MyWeChatAppRoot(
    state: HomeUiState,
    onTabSelected: (WeChatTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    MyWeChatTheme {
        Scaffold(
            modifier = modifier.fillMaxSize(),
            topBar = { MyWeChatTopBar(state.profile.displayName) },
            bottomBar = {
                NavigationBar {
                    state.tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = tab == state.selectedTab,
                            onClick = { onTabSelected(tab) },
                            icon = {
                                Box(
                                    modifier = Modifier
                                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
                                        .padding(4.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(text = tab.displayName.take(2))
                                }
                            },
                            label = { Text(text = tab.displayName) },
                        )
                    }
                }
            },
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text(
                    text = "你好，${state.profile.displayName}",
                    style = MaterialTheme.typography.titleLarge,
                )
                Text(
                    text = "当前处于 ${state.selectedTab.displayName} 分栏，后续会替换为真实功能。",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
private fun MyWeChatTopBar(displayName: String) {
    TopAppBar(
        title = {
            Column {
                Text(text = "MyWeChat", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = displayName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun HomePreview() {
    MyWeChatAppRoot(
        state = HomeUiState(
            profile = UserProfile(id = "preview", displayName = "预览用户"),
            selectedTab = WeChatTab.Chats,
        ),
        onTabSelected = {},
    )
}
