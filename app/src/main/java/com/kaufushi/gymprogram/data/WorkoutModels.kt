package com.kaufushi.gymprogram.data

data class Exercise (
    val name : String,
    val reps : Int,
    val sets : Int,
    val kg : Int,
    val maxKg : Int

)

data class WorkoutDay(

    val dayName: String, // Monday,tuesday
    val exercises : List<Exercise> = emptyList()

)

data class WorkoutWeek (
    val name: String,
    val workoutWeek: List<WorkoutDay>

)



