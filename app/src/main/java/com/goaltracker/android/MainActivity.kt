package com.goaltracker.android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.goaltracker.android.nav.Route
import com.goaltracker.android.ui.screens.AddGoal
import com.goaltracker.android.ui.screens.OnBoardingScreen
import com.goaltracker.android.ui.state.AddGoalViewModel
import com.goaltracker.android.ui.theme.TemplatedTheme
import org.koin.compose.viewmodel.koinViewModel
import org.koin.dsl.koinApplication

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        koinApplication {
            setContent {
                TemplatedTheme {

                    val navHostController = rememberNavController()
                    val addGoalViewModel = koinViewModel<AddGoalViewModel>()

                    val addGoalScreenUiState by addGoalViewModel.addGoalScreenUiState.collectAsState()


                    NavHost(
                        navController = navHostController,
                        startDestination = Route.OnBoarding
                    ) {

                        composable<Route.OnBoarding> {
                            OnBoardingScreen(
                                onAddGoal = { navHostController.navigate(Route.AddGoal) },
                                onViewMyGoals = { }
                            )
                        }
                        composable<Route.AddGoal> {
                            AddGoal(
                                onBack = { navHostController.popBackStack() },
                                uiState = addGoalScreenUiState,
                                onNameChange = addGoalViewModel::onNameChange,
                                onDeadlineChange = addGoalViewModel::onDeadlineChange,
                                onMilestoneTitleChange = addGoalViewModel::onMilestoneTitleChange,
                                onMilestoneDescriptionChange = addGoalViewModel::onMilestoneDescriptionChange,
                                onMilestoneDeadlineChange = addGoalViewModel::onMilestoneDeadlineChange,
                                addMilestone = addGoalViewModel::addMilestone,
                                removeMilestone = addGoalViewModel::removeMilestone
                            )
                        }

                    }
                }
            }
        }
    }
}

@Composable
internal fun App(
    navController: NavController = rememberNavController()
) {

}
