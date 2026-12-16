package com.mushiraw.yemetal.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mushiraw.yemetal.model.AppData
import com.mushiraw.yemetal.ui.screens.LoveLanguagesScreen

enum class AppTab(val label: String) {
    TODAY("ዛሬ"),
    LESSONS("ትምህርቶች"),
    JOURNEY("ጉዞዬ"),
    FELLOWSHIP("ኅብረት")
}

@Composable
fun MainAppScreen(appData: AppData) {
    var currentTab by remember { mutableStateOf(AppTab.TODAY) }
    var selectedLoveLangId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                AppTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = currentTab == tab,
                        onClick = { currentTab = tab },
                        icon = {
                            val icon = when (tab) {
                                AppTab.TODAY -> Icons.Default.Today
                                AppTab.LESSONS -> Icons.Default.Book
                                AppTab.JOURNEY -> Icons.Default.Person
                                AppTab.FELLOWSHIP -> Icons.Default.Groups
                            }
                            Icon(icon, contentDescription = tab.label)
                        },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            when (currentTab) {
                AppTab.TODAY -> {
                    Text(
                        text = "${appData.appInfo.title} - ${appData.appInfo.introduction.coreTheme}",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                AppTab.LESSONS -> {
                    Text(
                        text = "ሞጁሎች ብዛት፦ ${appData.modules.size}",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                AppTab.JOURNEY -> {
                    LoveLanguagesScreen(
                        languages = appData.fiveLoveLanguages,
                        selectedLanguageId = selectedLoveLangId,
                        onSelectLanguage = { selectedLoveLangId = it }
                    )
                }
                AppTab.FELLOWSHIP -> {
                    Text(
                        text = "ጭውውትና የውይይት ጥያቄዎች",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
