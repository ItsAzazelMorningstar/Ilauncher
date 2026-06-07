package com.sarikiz.ilauncher

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(
    favoritePackages: Set<String>,
    allApps: List<AppInfo>,
    alignment: String,
    onAppClick: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit,
    onHideApp: (String) -> Unit,
    onUninstallApp: (String) -> Unit,
    onSwipeUp: () -> Unit,
    onSwipeDown: () -> Unit,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit,
    modifier: Modifier = Modifier
) {
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }
    var selectedAppForDialog by remember { mutableStateOf<AppInfo?>(null) }

    val favoriteApps = allApps.filter { it.packageName in favoritePackages }.sortedBy { it.name.lowercase() }
    
    val textAlign = when (alignment) {
        "Left" -> TextAlign.Start
        "Right" -> TextAlign.End
        else -> TextAlign.Center
    }
    
    val horizontalAlignment = when (alignment) {
        "Left" -> Alignment.Start
        "Right" -> Alignment.End
        else -> Alignment.CenterHorizontally
    }

    if (selectedAppForDialog != null) {
        val app = selectedAppForDialog!!
        val isFav = app.packageName in favoritePackages
        AlertDialog(
            onDismissRequest = { selectedAppForDialog = null },
            title = { Text(app.name) },
            text = {
                Column {
                    if (isFav) {
                        TextButton(
                            onClick = {
                                onRemoveFavorite(app.packageName)
                                selectedAppForDialog = null
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(stringResource(R.string.remove_from_favorites))
                        }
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
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        if (abs(offsetX) > abs(offsetY)) {
                            if (offsetX > 100) onSwipeRight()
                            else if (offsetX < -100) onSwipeLeft()
                        } else {
                            if (offsetY > 100) onSwipeDown()
                            else if (offsetY < -100) onSwipeUp()
                        }
                        offsetX = 0f
                        offsetY = 0f
                    }
                ) { change, dragAmount ->
                    change.consume()
                    offsetX += dragAmount.x
                    offsetY += dragAmount.y
                }
            }
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = horizontalAlignment
    ) {
        if (favoriteApps.isEmpty()) {
            Text(stringResource(R.string.no_favorites), fontSize = 20.sp, textAlign = textAlign)
        } else {
            LazyColumn(
                horizontalAlignment = horizontalAlignment
            ) {
                items(favoriteApps) { app ->
                    Text(
                        text = app.name,
                        fontSize = 24.sp,
                        textAlign = textAlign,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp)
                            .combinedClickable(
                                onClick = { onAppClick(app.packageName) },
                                onLongClick = { selectedAppForDialog = app }
                            )
                    )
                }
            }
        }
    }
}
