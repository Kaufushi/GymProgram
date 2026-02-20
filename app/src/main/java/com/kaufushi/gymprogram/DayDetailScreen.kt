package com.kaufushi.gymprogram

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kaufushi.gymprogram.data.Exercise
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DayDetailScreen(
    dayName: String,
    exercises: List<Exercise>,
    onNavigateBack : () -> Unit,
    onAddExercise: (Exercise) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("$dayName Workout") },
                navigationIcon = {
                    IconButton(onClick = { onNavigateBack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Go Back"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Text("+")
            }
        }

    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (exercises.isEmpty()) {
                item { Text("No exercises added yet. Hit the + to start!") }
            }
            items(exercises) { exercise ->
                ExerciseRow(exercise)
            }
        }
    }

    if (showDialog) {
        var exerciseName by remember { mutableStateOf("") }
        var reps by remember {mutableStateOf("")}
        var sets by remember {mutableStateOf("")}
        var kg by remember {mutableStateOf("")}
        var maxKg by remember {mutableStateOf("")}

        AlertDialog(
            onDismissRequest = {},
            title = { Text("Add Exercise") },
            text = {
                Column() {
                    OutlinedTextField(

                        value = exerciseName,
                        onValueChange = { newText -> exerciseName = newText },
                        label = { Text("Exercise Name (e.g. Bench Press)") }

                    )
                    OutlinedTextField(
                        value = reps,
                        onValueChange = { newText -> reps = newText},
                        label = { Text ("Reps") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

                    )
                    OutlinedTextField(
                        value = sets,
                        onValueChange = { newText -> sets = newText},
                        label = { Text ("Sets") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

                    )
                    OutlinedTextField(
                        value = kg,
                        onValueChange = { newText -> kg = newText},
                        label = { Text ("Kg") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

                    )
                    OutlinedTextField(
                        value = maxKg,
                        onValueChange = { newText -> maxKg = newText},
                        label = { Text ("Max Kg you have ever done malaka") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {

                    val newExercise = Exercise(
                        name = exerciseName,
                        reps = reps.toIntOrNull() ?: 0 ,
                        sets = sets.toIntOrNull() ?: 0 ,
                        kg = kg.toIntOrNull() ?: 0,
                        maxKg = maxKg.toIntOrNull() ?: 0
                    )

                    onAddExercise(newExercise)

                    exerciseName = ""
                    reps = ""
                    sets = ""
                    kg = ""
                    maxKg = ""

                    showDialog = false

                }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}


@Composable
fun ExerciseRow(exercise: Exercise) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text(text = exercise.name, style = MaterialTheme.typography.titleMedium)
                Text(text = "${exercise.sets} sets x ${exercise.reps} reps", style = MaterialTheme.typography.bodySmall)
            }
            Text(text = "${exercise.maxKg} kg", style = MaterialTheme.typography.headlineSmall)
        }
    }
}