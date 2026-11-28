package com.sync.music.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.sync.music.R
import com.sync.music.ui.components.IconTapTarget
import com.sync.music.ui.components.ListRow
import com.sync.music.ui.components.QuickSearchBar
import com.sync.music.ui.components.ScreenList
import com.sync.music.ui.components.SearchInputField
import com.sync.music.ui.components.SyncIcons
import com.sync.music.ui.components.placeholderShelf
import com.sync.music.ui.theme.SyncDimens
import com.sync.music.ui.theme.SyncTheme

@Composable
fun HomeScreen(contentPadding: PaddingValues, onOpenSettings: () -> Unit, onOpenSearch: () -> Unit) {
    val recent = stringResource(R.string.shelf_recent)
    val recommended = stringResource(R.string.shelf_recommended)
    val charts = stringResource(R.string.shelf_charts)
    val newReleases = stringResource(R.string.shelf_new_releases)
    ScreenList(stringResource(R.string.tab_home), contentPadding, onOpenSettings) {
        item(key = "quick_search") {
            QuickSearchBar(
                onClick = onOpenSearch,
                modifier = Modifier.padding(horizontal = SyncDimens.ScreenHorizontal).padding(bottom = 16.dp),
            )
        }
        placeholderShelf("recent", recent, seedOffset = 0)
        placeholderShelf("recommended", recommended, seedOffset = 2)
        placeholderShelf("charts", charts, seedOffset = 4)
        placeholderShelf("more", newReleases, seedOffset = 1)
    }
}

@Composable
fun NewMusicScreen(contentPadding: PaddingValues, onOpenSettings: () -> Unit) {
    val newReleases = stringResource(R.string.shelf_new_releases)
    val charts = stringResource(R.string.shelf_charts)
    val recommended = stringResource(R.string.shelf_recommended)
    ScreenList(stringResource(R.string.tab_new_music), contentPadding, onOpenSettings) {
        placeholderShelf("new", newReleases, seedOffset = 3)
        placeholderShelf("charts", charts, seedOffset = 1)
        placeholderShelf("recommended", recommended, seedOffset = 5)
    }
}

@Composable
fun RadioScreen(contentPadding: PaddingValues, onOpenSettings: () -> Unit) {
    val stations = stringResource(R.string.shelf_stations)
    val genreRadio = stringResource(R.string.shelf_genre_radio)
    ScreenList(stringResource(R.string.tab_radio), contentPadding, onOpenSettings) {
        placeholderShelf("stations", stations, seedOffset = 2)
        placeholderShelf("genre", genreRadio, seedOffset = 4)
    }
}

@Composable
fun LibraryScreen(contentPadding: PaddingValues, onOpenSettings: () -> Unit) {
    ScreenList(stringResource(R.string.tab_library), contentPadding, onOpenSettings) {
        item(key = "rows") {
            Column {
                ListRow(SyncIcons.Library, stringResource(R.string.library_playlists), onClick = {})
                ListRow(SyncIcons.Person, stringResource(R.string.library_artists), onClick = {})
                ListRow(SyncIcons.Album, stringResource(R.string.library_albums), onClick = {})
                ListRow(SyncIcons.Note, stringResource(R.string.library_songs), onClick = {})
                ListRow(SyncIcons.Download, stringResource(R.string.library_downloads), onClick = {})
            }
        }
    }
}

@Composable
fun SearchScreen(contentPadding: PaddingValues, onOpenSettings: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    ScreenList(stringResource(R.string.tab_search), contentPadding, onOpenSettings) {
        item(key = "field") {
            SearchInputField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.padding(horizontal = SyncDimens.ScreenHorizontal),
            )
        }
        item(key = "empty") {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 64.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    text = stringResource(R.string.search_empty_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = SyncTheme.colors.labelPrimary,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = stringResource(R.string.search_empty_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = SyncTheme.colors.labelSecondary,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding(),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconTapTarget(SyncIcons.ChevronLeft, stringResource(R.string.action_back), onBack)
            Text(
                text = stringResource(R.string.settings_title),
                style = MaterialTheme.typography.titleLarge,
                color = SyncTheme.colors.labelPrimary,
                modifier = Modifier.padding(start = 4.dp),
            )
        }
        LazyColumn(Modifier.fillMaxSize()) {
            item { ListRow(null, stringResource(R.string.settings_playback), onClick = {}) }
            item { ListRow(null, stringResource(R.string.settings_lyrics), onClick = {}) }
            item { ListRow(null, stringResource(R.string.settings_downloads), onClick = {}) }
            item { ListRow(null, stringResource(R.string.settings_about), value = stringResource(R.string.settings_about_value)) }
        }
    }
}
