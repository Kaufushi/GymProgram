package com.kaufushi.gymprogram.data

data class Exercise (
    val sets : Int,
    val reps : Int,
    val maxKg : Int,
    val name : String

)

data class WorkoutDay(

    val dayName: String, // Monday,tuesday
    val exercises : List<Exercise> = emptyList()

)

data class WorkoutWeek (
    val name: String,
    val workoutWeek: List<WorkoutDay>

)



