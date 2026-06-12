package com.example.audiobuk.ui.dialogs

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.audiobuk.R
import com.example.audiobuk.util.PlayerLayout
import com.example.audiobuk.viewmodel.SortOrder

@Composable
fun OptionsDialog(
    playerLayout: PlayerLayout,
    sortOrder: SortOrder,
    isGridView: Boolean,
    hideFinished: Boolean,
    onPlayerLayoutChange: (PlayerLayout) -> Unit,
    onToggleSortOrder: () -> Unit,
    onToggleViewMode: () -> Unit,
    onToggleHideFinished: () -> Unit,
    onChangeRootDirectory: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .wrapContentHeight(),
            shape = MaterialTheme.shapes.extraLarge,
            tonalElevation = 6.dp
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = stringResource(R.string.options),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                LazyColumn {
                    item {
                        Text(
                            text = stringResource(R.string.appearance),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        
                        ListItem(
                            headlineContent = { Text(stringResource(R.string.player_layout_label)) },
                            supportingContent = {
                                Text(
                                    if (playerLayout == PlayerLayout.BOOK_PROGRESS) 
                                        stringResource(R.string.layout_book_progress)
                                    else 
                                        stringResource(R.string.layout_chapter_progress)
                                )
                            },
                            leadingContent = { Icon(Icons.Default.LinearScale, contentDescription = null) },
                            modifier = Modifier.clickable {
                                onPlayerLayoutChange(
                                    if (playerLayout == PlayerLayout.BOOK_PROGRESS) PlayerLayout.CHAPTER_PROGRESS 
                                    else PlayerLayout.BOOK_PROGRESS
                                )
                            }
                        )

                        ListItem(
                            headlineContent = { Text(stringResource(R.string.view_mode_label)) },
                            supportingContent = {
                                Text(if (isGridView) stringResource(R.string.grid_view) else stringResource(R.string.list_view))
                            },
                            leadingContent = { 
                                Icon(
                                    if (isGridView) Icons.Default.GridView else Icons.AutoMirrored.Filled.ViewList,
                                    contentDescription = null
                                ) 
                            },
                            modifier = Modifier.clickable { onToggleViewMode() }
                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 8.dp),
                            thickness = DividerDefaults.Thickness,
                            color = DividerDefaults.color
                        )

                        Text(
                            text = stringResource(R.string.library_settings),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        ListItem(
                            headlineContent = { Text(stringResource(R.string.sort_order)) },
                            supportingContent = {
                                Text(if (sortOrder == SortOrder.ASCENDING) "A-Z" else "Z-A")
                            },
                            leadingContent = { 
                                Icon(
                                    if (sortOrder == SortOrder.ASCENDING) Icons.Default.ArrowUpward else Icons.Default.ArrowDownward, 
                                    contentDescription = null
                                ) 
                            },
                            modifier = Modifier.clickable { onToggleSortOrder() }
                        )

                        ListItem(
                            headlineContent = { 
                                Text(if (hideFinished) stringResource(R.string.show_finished) else stringResource(R.string.hide_finished)) 
                            },
                            leadingContent = { 
                                Icon(
                                    if (hideFinished) Icons.Default.VisibilityOff else Icons.Default.Visibility, 
                                    contentDescription = null
                                ) 
                            },
                            modifier = Modifier.clickable { onToggleHideFinished() }
                        )

                        ListItem(
                            headlineContent = { Text(stringResource(R.string.change_root_directory)) },
                            leadingContent = { Icon(Icons.Default.Folder, contentDescription = null) },
                            modifier = Modifier.clickable {
                                onDismiss()
                                onChangeRootDirectory()
                            }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(stringResource(R.string.close))
                    }
                }
            }
        }
    }
}
