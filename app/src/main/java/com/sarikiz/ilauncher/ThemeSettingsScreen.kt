package com.sarikiz.ilauncher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ThemeSettingsScreen(
    currentTheme: String,
    onThemeChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(stringResource(R.string.theme), fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        ThemeOptionRow(
            title = stringResource(R.string.system_default),
            isSelected = currentTheme == "System",
            onClick = { onThemeChange("System") }
        )
        ThemeOptionRow(
            title = stringResource(R.string.dark),
            isSelected = currentTheme == "Dark",
            onClick = { onThemeChange("Dark") }
        )
        ThemeOptionRow(
            title = stringResource(R.string.light),
            isSelected = currentTheme == "Light",
            onClick = { onThemeChange("Light") }
        )
    }
}

@Composable
fun ThemeOptionRow(title: String, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, fontSize = 20.sp)
        if (isSelected) {
            Text("✓", fontSize = 20.sp, color = MaterialTheme.colorScheme.primary)
        }
    }
}
