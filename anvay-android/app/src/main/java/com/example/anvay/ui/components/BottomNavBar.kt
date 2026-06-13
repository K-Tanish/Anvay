package com.example.anvay.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Person
/**
 * BottomNavBar — 4-destination mobile bottom nav.
 *
 * Spec (design.md / Components / Navigation):
 *   Mobile: bottom bar, 4 destinations max, icons 24px.
 *   Active icon in Deep Teal with the spark mark as a subtle dot indicator above label.
 *   Inactive: DeepMaroon at 70%.
 */
data class NavDestination(
    val route: String,
    val label: String,
    val icon: ImageVector
)

@Composable
fun BottomNavBar(
    currentRoute: String,
    onDestinationClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val destinations = listOf(
        NavDestination("home", "Home", Icons.Outlined.Home),
        NavDestination("recall", "Recall", Icons.Outlined.Search),
        NavDestination("checklist", "Tasks", Icons.Outlined.CheckCircle),
        NavDestination("profile", "Profile", Icons.Outlined.Person)
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(WarmIvory)
            .border(width = 0.5.dp, color = Maroon12, shape = RectangleShape),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        destinations.forEach { dest ->
            val isActive = currentRoute == dest.route
            val iconColor = if (isActive) BrightTeal else DeepMaroon.copy(alpha = 0.7f)
            val labelColor = if (isActive) BrightTeal else ForegroundMuted

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onDestinationClick(dest.route) }
                    .padding(vertical = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Icon(
                    imageVector = dest.icon,
                    contentDescription = dest.label,
                    tint = iconColor,
                    modifier = Modifier.size(22.dp)
                )
                // Spark dot — active indicator (replaces the generic dot)
                if (isActive) {
                    SparkGlyph(
                        size = 6.dp,
                        color = TerracottaGold,
                        modifier = Modifier
                    )
                } else {
                    Spacer(modifier = Modifier.height(6.dp))
                }
                Text(
                    text  = dest.label,
                    style = MonoSmStyle,
                    color = labelColor
                )
            }
        }
    }
}
