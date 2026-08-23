package com.example.ui.components

import androidx.compose.foundation.border
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.MainTab
import com.example.ui.theme.ProfessionalBlue
import com.example.ui.theme.ProfessionalBorder
import com.example.ui.theme.ProfessionalCardBg
import com.example.ui.theme.ProfessionalContainerBlue
import com.example.ui.theme.ProfessionalNavyText
import com.example.ui.theme.ProfessionalSubtleText

@Composable
fun AppBottomBar(
    currentTab: MainTab,
    onTabSelected: (MainTab) -> Unit
) {
    NavigationBar(
        containerColor = ProfessionalCardBg,
        contentColor = ProfessionalNavyText,
        tonalElevation = 8.dp,
        modifier = Modifier
            .shadow(8.dp)
            .border(width = 1.dp, color = ProfessionalBorder)
    ) {
        NavigationBarItem(
            selected = currentTab == MainTab.HOME,
            onClick = { onTabSelected(MainTab.HOME) },
            icon = {
                Icon(
                    imageVector = Icons.Default.AccountBalanceWallet,
                    contentDescription = "Accueil"
                )
            },
            label = {
                Text(
                    text = "Accueil",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == MainTab.HOME) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ProfessionalBlue,
                selectedTextColor = ProfessionalBlue,
                unselectedIconColor = ProfessionalSubtleText,
                unselectedTextColor = ProfessionalSubtleText,
                indicatorColor = ProfessionalContainerBlue
            ),
            modifier = Modifier.testTag("tab_home")
        )

        NavigationBarItem(
            selected = currentTab == MainTab.HISTORY,
            onClick = { onTabSelected(MainTab.HISTORY) },
            icon = {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "Historique"
                )
            },
            label = {
                Text(
                    text = "Historique",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == MainTab.HISTORY) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ProfessionalBlue,
                selectedTextColor = ProfessionalBlue,
                unselectedIconColor = ProfessionalSubtleText,
                unselectedTextColor = ProfessionalSubtleText,
                indicatorColor = ProfessionalContainerBlue
            ),
            modifier = Modifier.testTag("tab_history")
        )

        NavigationBarItem(
            selected = currentTab == MainTab.SERVICES,
            onClick = { onTabSelected(MainTab.SERVICES) },
            icon = {
                Icon(
                    imageVector = Icons.Default.GridView,
                    contentDescription = "Services"
                )
            },
            label = {
                Text(
                    text = "Services",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == MainTab.SERVICES) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ProfessionalBlue,
                selectedTextColor = ProfessionalBlue,
                unselectedIconColor = ProfessionalSubtleText,
                unselectedTextColor = ProfessionalSubtleText,
                indicatorColor = ProfessionalContainerBlue
            ),
            modifier = Modifier.testTag("tab_services")
        )

        NavigationBarItem(
            selected = currentTab == MainTab.PROFILE,
            onClick = { onTabSelected(MainTab.PROFILE) },
            icon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profil"
                )
            },
            label = {
                Text(
                    text = "Profil",
                    fontSize = 11.sp,
                    fontWeight = if (currentTab == MainTab.PROFILE) FontWeight.Bold else FontWeight.Normal
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ProfessionalBlue,
                selectedTextColor = ProfessionalBlue,
                unselectedIconColor = ProfessionalSubtleText,
                unselectedTextColor = ProfessionalSubtleText,
                indicatorColor = ProfessionalContainerBlue
            ),
            modifier = Modifier.testTag("tab_profile")
        )
    }
}
