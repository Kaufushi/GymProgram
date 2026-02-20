package com.kaufushi.gymprogram

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kaufushi.gymprogram.data.Exercise
import com.kaufushi.gymprogram.data.WorkoutDay
import com.kaufushi.gymprogram.data.WorkoutWeek
import com.kaufushi.gymprogram.ui.theme.GymProgramTheme
import java.util.EventListener



class MainActivity : ComponentActivity() {


    //test push
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)



        // This is the list of days we want to show
        val myWeek = listOf(
            WorkoutDay("Monday"),
            WorkoutDay("Tuesday"),
            WorkoutDay("Wednesday"),
            WorkoutDay("Thursday"),
            WorkoutDay("Friday"),
            WorkoutDay("Saturday"),
            WorkoutDay("Sunday")
        )

        setContent {
            GymProgramTheme {
                val navController = rememberNavController()
                // Surface is just the background of your app
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {

                    NavHost(navController = navController , startDestination = "home"){

                        composable ("home"){
                            WorkoutList(myWeek, navController)
                        }
                        composable ("details/{dayName}"){   backStackEntry ->

                            val day = backStackEntry.arguments?.getString("dayName") ?: "Unknown Day"

                            val dailyExercises = remember { mutableStateListOf<Exercise>() }

                            DayDetailScreen(
                                dayName = day ,
                                exercises = dailyExercises,
                                {navController.popBackStack()},
                                onAddExercise = {newExercise ->
                                    dailyExercises.add(newExercise)


                                }
                            )


                        }


                    }
                }
            }
        }
    }
}

@Composable
fun WorkoutList(days: List<WorkoutDay>, navController : NavController) {
    // LazyColumn is a scrolling list (like Instagram feed)
    LazyColumn(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text(
                text = "My Weekly Split",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        // This loops through your 7 days and creates a "Card" for each
        items(days) { day ->
            DayCard(day , {navController.navigate("details/${day.dayName}")})
        }
    }
}

@Composable
fun DayCard(day: WorkoutDay , onCardClick : () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{
                onCardClick()
            }
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = day.dayName, style = MaterialTheme.typography.titleLarge)
            Text(text = "Tap to add exercises", style = MaterialTheme.typography.bodyMedium)
        }
    }
}