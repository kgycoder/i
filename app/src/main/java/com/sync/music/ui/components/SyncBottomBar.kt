package com.sync.music.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.sync.music.R
import com.sync.music.ui.navigation.MainTab
import com.sync.music.ui.navigation.Routes
import com.sync.music.ui.theme.SyncDimens
import com.sync.music.ui.theme.SyncTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue

/** [홈/새로운 음악/라디오/보관함] 캡슐 + 오른쪽 검색 버튼. Stage 5 에서 축소/복귀 전환을 추가한다. */
@Composable
fun SyncBottomBar(
    selectedRoute: String?,
    onTabClick: (MainTab) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(SyncDimens.BarSpacing),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        GlassSurface(
            modifier = Modifier
                .weight(1f)
                .height(SyncDimens.BottomBarHeight),
        ) {
            Row(Modifier.fillMaxSize().padding(4.dp)) {
                MainTab.entries.forEach { tab ->
                    TabItem(
                        tab = tab,
                        selected = tab.route == selectedRoute,
                        onClick = { onTabClick(tab) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
        GlassSurface(modifier = Modifier.size(SyncDimens.BottomBarHeight)) {
            val searchSelected = selectedRoute == Routes.SEARCH
            Column(
                modifier = Modifier.fillMaxSize().clickable(role = Role.Button, onClick = onSearchClick),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                SyncIcon(
                    icon = SyncIcons.Search,
                    contentDescription = stringResource(R.string.tab_search),
                    tint = if (searchSelected) SyncTheme.colors.accent else SyncTheme.colors.labelPrimary,
                )
            }
        }
    }
}

@Composable
private fun TabItem(
    tab: MainTab,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = SyncTheme.colors
    val pill by animateColorAsState(if (selected) colors.fill else Color.Transparent, label = "tabPill")
    val tint by animateColorAsState(if (selected) colors.accent else colors.labelSecondary, label = "tabTint")
    val label = stringResource(tab.label)
    Column(
        modifier = modifier
            .fillMaxHeight()
            .clip(CircleShape)
            .background(pill)
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.Tab,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SyncIcon(icon = tab.icon, contentDescription = null, tint = tint, size = 24.dp)
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = tint,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 2.dp),
        )
    }
}
