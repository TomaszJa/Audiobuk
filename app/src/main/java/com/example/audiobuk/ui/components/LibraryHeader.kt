package com.example.audiobuk.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.audiobuk.R

@Composable
fun LibraryHeader(
    onHelpClick: () -> Unit,
    onOptionsClick: () -> Unit,
    onGloballyPositioned: (HelpTarget, LayoutCoordinates) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.my_library),
            style = MaterialTheme.typography.headlineMedium
        )
        Row {
            IconButton(onClick = onHelpClick) {
                Icon(Icons.AutoMirrored.Filled.HelpOutline, contentDescription = stringResource(R.string.help))
            }
            IconButton(
                onClick = onOptionsClick,
                modifier = Modifier.onGloballyPositioned { onGloballyPositioned(HelpTarget.LIB_OPTIONS, it) }
            ) {
                Icon(Icons.Default.Settings, contentDescription = stringResource(R.string.options))
            }
        }
    }
}
