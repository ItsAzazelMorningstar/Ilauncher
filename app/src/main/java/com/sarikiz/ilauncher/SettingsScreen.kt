package com.sarikiz.ilauncher

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsScreen(
    alignment: String,
    language: String,
    onNavigateToTheme: () -> Unit,
    onNavigateToSwipe: () -> Unit,
    onFontSelected: (Uri) -> Unit,
    onAlignmentChange: (String) -> Unit,
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val fontLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
        onResult = { uri: Uri? ->
            if (uri != null) {
                onFontSelected(uri)
            }
        }
    )

    var showAlignmentDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }

    if (showAlignmentDialog) {
        AlertDialog(
            onDismissRequest = { showAlignmentDialog = false },
            title = { Text(stringResource(R.string.text_alignment)) },
            text = {
                Column {
                    Text("Left", modifier = Modifier.fillMaxWidth().clickable { onAlignmentChange("Left"); showAlignmentDialog = false }.padding(12.dp))
                    Text("Center", modifier = Modifier.fillMaxWidth().clickable { onAlignmentChange("Center"); showAlignmentDialog = false }.padding(12.dp))
                    Text("Right", modifier = Modifier.fillMaxWidth().clickable { onAlignmentChange("Right"); showAlignmentDialog = false }.padding(12.dp))
                }
            },
            confirmButton = {}
        )
    }

    if (showLanguageDialog) {
        AlertDialog(
            onDismissRequest = { showLanguageDialog = false },
            title = { Text(stringResource(R.string.language)) },
            text = {
                Column {
                    Text("English", modifier = Modifier.fillMaxWidth().clickable { onLanguageChange("en"); showLanguageDialog = false }.padding(12.dp))
                    Text("Türkçe", modifier = Modifier.fillMaxWidth().clickable { onLanguageChange("tr"); showLanguageDialog = false }.padding(12.dp))
                }
            },
            confirmButton = {}
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(stringResource(R.string.settings), fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        // Alt Sayfalara Yönlendiren Kategoriler
        Text(
            text = stringResource(R.string.theme),
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onNavigateToTheme() }
                .padding(vertical = 16.dp)
        )
        Divider()
        Text(
            text = stringResource(R.string.swipe_gestures),
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onNavigateToSwipe() }
                .padding(vertical = 16.dp)
        )
        Divider()

        // Doğrudan Ayarlar
        Text(
            text = stringResource(R.string.text_alignment) + " ($alignment)",
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showAlignmentDialog = true }
                .padding(vertical = 16.dp)
        )
        Divider()
        Text(
            text = stringResource(R.string.language) + " ($language)",
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showLanguageDialog = true }
                .padding(vertical = 16.dp)
        )
        Divider()
        Text(
            text = stringResource(R.string.font),
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { fontLauncher.launch("*/*") }
                .padding(vertical = 16.dp)
        )
    }
}
