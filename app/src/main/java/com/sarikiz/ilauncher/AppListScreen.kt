package com.sarikiz.ilauncher

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun AppListScreen(
    apps: List<AppInfo>,
    favoritePackages: Set<String>,
    onAppClick: (String) -> Unit,
    onAddFavorite: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit,
    onHideApp: (String) -> Unit,
    onUninstallApp: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    val focusRequester = remember { FocusRequester() }
    var selectedAppForDialog by remember { mutableStateOf<AppInfo?>(null) }

    val filteredApps = if (searchQuery.isEmpty()) {
        apps
    } else {
        apps.filter { it.name.contains(searchQuery, ignoreCase = true) }
    }

    LaunchedEffect(Unit) {
        delay(100)
        focusRequester.requestFocus()
    }

    LaunchedEffect(filteredApps) {
        if (filteredApps.size == 1 && searchQuery.isNotEmpty()) {
            val pkg = filteredApps.first().packageName
            searchQuery = "" // Clear search bar
            onAppClick(pkg)
        }
    }

    if (selectedAppForDialog != null) {
        val app = selectedAppForDialog!!
        val isFav = app.packageName in favoritePackages
        AlertDialog(
            onDismissRequest = { selectedAppForDialog = null },
            title = { Text(app.name) },
            text = {
                Column {
                    TextButton(
                        onClick = {
                            if (isFav) onRemoveFavorite(app.packageName) else onAddFavorite(app.packageName)
                            selectedAppForDialog = null
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (isFav) stringResource(R.string.remove_from_favorites) else stringResource(R.string.add_to_favorites))
                    }
                    TextButton(
                        onClick = {
                            onHideApp(app.packageName)
                            selectedAppForDialog = null
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.hide_app))
                    }
                    TextButton(
                        onClick = {
                            onUninstallApp(app.packageName)
                            selectedAppForDialog = null
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(stringResource(R.string.uninstall_app))
                    }
                }
            },
            confirmButton = {},
            dismissButton = {
                TextButton(onClick = { selectedAppForDialog = null }) {
                    Text("İptal / Cancel")
                }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text(stringResource(R.string.search_apps)) },
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Gray,
                unfocusedBorderColor = Color.LightGray
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredApps) { app ->
                Text(
                    text = app.name,
                    fontSize = 20.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .combinedClickable(
                            onClick = { onAppClick(app.packageName) },
                            onLongClick = { selectedAppForDialog = app }
                        )
                        .padding(vertical = 12.dp)
                )
            }
        }
    }
}
