package com.sync.music.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.sync.music.R
import com.sync.music.ui.theme.SyncDimens
import com.sync.music.ui.theme.SyncTheme

/** 큰 제목 헤더 + 오른쪽 상단 햄버거(설정) 아이콘을 가진 스크롤 화면 공통 틀 */
@Composable
fun ScreenList(
    title: String,
    contentPadding: PaddingValues,
    onSettingsClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    content: LazyListScope.() -> Unit,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = contentPadding.calculateBottomPadding()),
    ) {
        item(key = "header") { LargeHeader(title = title, onSettingsClick = onSettingsClick) }
        content()
    }
}

@Composable
private fun LargeHeader(title: String, onSettingsClick: (() -> Unit)?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(start = SyncDimens.ScreenHorizontal, end = 8.dp)
            .height(64.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = SyncTheme.colors.labelPrimary,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        if (onSettingsClick != null) {
            IconTapTarget(
                icon = SyncIcons.Menu,
                description = stringResource(R.string.action_open_settings),
                onClick = onSettingsClick,
            )
        }
    }
}

@Composable
fun IconTapTarget(icon: ImageVector, description: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(48.dp).clip(RoundedCornerShape(24.dp)).clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        SyncIcon(icon = icon, contentDescription = description)
    }
}

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleLarge,
        color = SyncTheme.colors.labelPrimary,
        modifier = modifier.padding(horizontal = SyncDimens.ScreenHorizontal, vertical = 12.dp),
    )
}

/** 가로로 스크롤되는 자리표시자 앨범 선반. 실제 데이터 연결 전까지 스크롤 동작 확인용으로 쓴다. */
fun LazyListScope.placeholderShelf(key: String, title: String, count: Int = 8, seedOffset: Int = 0) {
    item(key = key) {
        Column(Modifier.padding(bottom = 12.dp)) {
            SectionTitle(title)
            LazyRow(
                contentPadding = PaddingValues(horizontal = SyncDimens.ScreenHorizontal),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                items(count, key = { it }) { index ->
                    Column(Modifier.width(148.dp)) {
                        ArtworkPlaceholder(seed = index + seedOffset, modifier = Modifier.size(148.dp))
                        Text(
                            text = stringResource(R.string.placeholder_album),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SyncTheme.colors.labelPrimary,
                            maxLines = 1,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                        Text(
                            text = stringResource(R.string.placeholder_artist),
                            style = MaterialTheme.typography.bodySmall,
                            color = SyncTheme.colors.labelSecondary,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchFieldContainer(modifier: Modifier, content: @Composable RowScope.() -> Unit) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(SyncTheme.colors.fill)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        SyncIcon(icon = SyncIcons.Search, contentDescription = null, tint = SyncTheme.colors.labelSecondary, size = 20.dp)
        content()
    }
}

/** 홈 상단의 빠른 검색 UI. 탭하면 검색 화면으로 이동한다. */
@Composable
fun QuickSearchBar(onClick: () -> Unit, modifier: Modifier = Modifier) {
    SearchFieldContainer(modifier.clickable(role = Role.Button, onClick = onClick)) {
        Text(
            text = stringResource(R.string.search_hint),
            style = MaterialTheme.typography.bodyLarge,
            color = SyncTheme.colors.labelSecondary,
        )
    }
}

@Composable
fun SearchInputField(value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier) {
    SearchFieldContainer(modifier) {
        Box(Modifier.weight(1f)) {
            if (value.isEmpty()) {
                Text(
                    text = stringResource(R.string.search_hint),
                    style = MaterialTheme.typography.bodyLarge,
                    color = SyncTheme.colors.labelSecondary,
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(color = SyncTheme.colors.labelPrimary),
                cursorBrush = SolidColor(SyncTheme.colors.accent),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

/** 설정/보관함의 목록 행 */
@Composable
fun ListRow(
    icon: ImageVector?,
    title: String,
    modifier: Modifier = Modifier,
    value: String? = null,
    onClick: (() -> Unit)? = null,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .let { if (onClick != null) it.clickable(role = Role.Button, onClick = onClick) else it }
            .padding(horizontal = SyncDimens.ScreenHorizontal)
            .height(52.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        if (icon != null) {
            SyncIcon(icon = icon, contentDescription = null, tint = SyncTheme.colors.accent, size = 26.dp)
        }
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = SyncTheme.colors.labelPrimary,
            modifier = Modifier.weight(1f),
        )
        if (value != null) {
            Text(text = value, style = MaterialTheme.typography.bodyMedium, color = SyncTheme.colors.labelSecondary)
        }
        if (onClick != null) {
            SyncIcon(icon = SyncIcons.ChevronRight, contentDescription = null, tint = SyncTheme.colors.labelTertiary, size = 18.dp)
        }
    }
}
