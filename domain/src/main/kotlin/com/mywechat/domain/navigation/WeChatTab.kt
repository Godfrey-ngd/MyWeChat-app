package com.mywechat.domain.navigation

/** Primary destinations that mimic WeChat's bottom navigation. */
enum class WeChatTab(val displayName: String) {
    Chats("微信"),
    Contacts("通讯录"),
    Discover("发现"),
    Me("我");
}
