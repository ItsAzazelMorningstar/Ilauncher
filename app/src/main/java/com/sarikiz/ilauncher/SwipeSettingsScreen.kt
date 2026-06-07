package com.sarikiz.ilauncher

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SwipeSettingsScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(stringResource(R.string.swipe_gestures), fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        // Bu kısımlar basitçe placeholder olarak bırakıldı. İleride DataStore'a bağlanabilir.
        Text(stringResource(R.string.swipe_up) + ": App List", fontSize = 20.sp, modifier = Modifier.padding(vertical = 16.dp))
        Text(stringResource(R.string.swipe_down) + ": Notifications", fontSize = 20.sp, modifier = Modifier.padding(vertical = 16.dp))
        Text(stringResource(R.string.swipe_left) + ": Settings", fontSize = 20.sp, modifier = Modifier.padding(vertical = 16.dp))
        Text(stringResource(R.string.swipe_right) + ": -", fontSize = 20.sp, modifier = Modifier.padding(vertical = 16.dp))
    }
}
