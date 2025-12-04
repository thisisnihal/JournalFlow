package com.thisisnihal.journalflow.ui.entry

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.thisisnihal.journalflow.data.model.Mood
import com.thisisnihal.journalflow.ui.ScreenTopBar
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryScreen(
    date: LocalDate, onBack: () -> Unit, viewModel: EntryViewModel = hiltViewModel()
) {
    LaunchedEffect(date) { viewModel.load(date) }

    val state = viewModel.uiState.collectAsState().value ?: return

    var showMoodSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()

    if (showMoodSheet) {
        MoodPickerSheet(sheetState = sheetState, onSelect = {
            viewModel.updateMood(it)
            showMoodSheet = false
        }, onDismiss = { showMoodSheet = false })
    }

    Scaffold(topBar = {
        ScreenTopBar(
            title = "JournalFlow", onBack = onBack
        )
    }, bottomBar = {
        Button(
            onClick = {
                viewModel.save()
                onBack()
            }, modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text("Save")
        }
    }) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .padding(padding)
                .padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Text(
                text = "Entry for $date",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 4.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                AssistChip(
                    onClick = { showMoodSheet = true },
                    label = { Text("Mood: ${state.mood.emoji}") })

                FilledTonalButton(
                    onClick = { viewModel.suggestMood() }) {
                    Text("Guess")
                }
            }

            OutlinedTextField(
                value = state.title,
                onValueChange = viewModel::updateTitle,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Title") },
                singleLine = true
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                OutlinedTextField(
                    value = state.content,
                    onValueChange = viewModel::updateContent,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 200.dp),
                    label = { Text("Content") })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodPickerSheet(
    sheetState: SheetState, onSelect: (Mood) -> Unit, onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss, sheetState = sheetState
    ) {
        Column(
            modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Pick Mood",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Mood.entries.forEach { mood ->
                ListItem(headlineContent = {
                    Text(
                        "${mood.emoji} ${
                        mood.name.lowercase().replaceFirstChar { it.uppercase() }
                    }")
                }, modifier = Modifier.clickable { onSelect(mood) })
                HorizontalDivider()
            }
        }
    }
}
