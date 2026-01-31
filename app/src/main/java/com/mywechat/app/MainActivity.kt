package com.mywechat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import com.mywechat.data.session.DefaultUserProfileRepository
import com.mywechat.domain.navigation.WeChatTab
import com.mywechat.ui.app.HomeUiState
import com.mywechat.ui.app.MyWeChatAppRoot

class MainActivity : ComponentActivity() {

    private val userProfileRepository by lazy { DefaultUserProfileRepository() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val profile by userProfileRepository.currentProfile.collectAsState()
            var selectedTab by rememberSaveable { mutableStateOf(WeChatTab.Chats) }

            MyWeChatAppRoot(
                state = HomeUiState(
                    profile = profile,
                    selectedTab = selectedTab,
                    tabs = WeChatTab.entries.toList(),
                ),
                onTabSelected = { selectedTab = it },
            )
        }
    }
}
