package com.thisisnihal.journalflow.ui.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.thisisnihal.journalflow.ui.calendar.CalendarScreen
import com.thisisnihal.journalflow.ui.entry.EntryScreen
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.CALENDAR
    ) {
        composable(Routes.CALENDAR) {
            CalendarScreen(
                onDayClick = { date ->
                    navController.navigate("${Routes.ENTRY}/${date}")
                }
            )
        }

        composable(
            route = "${Routes.ENTRY}/{date}",
            arguments = listOf(
                navArgument("date") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val dateString = backStackEntry.arguments?.getString("date") ?: LocalDate.now().toString()
            val date = LocalDate.parse(dateString)
            EntryScreen(date = date, onBack = { navController.popBackStack() })
        }
    }
}
