package com.oxygenik.taskit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.oxygenik.taskit.screens.ScreenOne
import com.oxygenik.taskit.screens.ScreenSecond
import com.oxygenik.taskit.screens.ScreenThird
import com.oxygenik.taskit.ui.theme.TaskitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskitTheme {

//                Nav Controller
                val navController = rememberNavController()

//                Nav Host
                NavHost(navController = navController, startDestination = Routing.firstScreen)
                {
                    // Route of a screen without passing argument
                    composable(Routing.firstScreen) {
                        ScreenOne(navController)
                    }

//                    Route of a screen with 1 argument
                    composable(
                        route = "${Routing.secondScreen}/{userName}",
                        arguments = listOf(
                            navArgument("userName") {
                                type = NavType.StringType
                            }
                        )
                    ) {
                        ScreenSecond(navController, it.arguments?.getString("userName").toString() )
                    }

//                    Route of a screen with multiple arguments
                    composable(
                        route = "${Routing.thirdScreen}/{firstName}/{age}",
                        arguments = listOf(
                            navArgument("firstName") {
                                type = NavType.StringType
                            },
                            navArgument("age") {
                                type = NavType.IntType
                            }
                        )

                    ){
                        ScreenThird(navController,
                            it.arguments?.getString("firstName").toString(),
                            it.arguments?.getInt("age").toString().toInt())
                    }

                }

            }
        }
    }


    @Preview(
        showBackground = true,
        showSystemUi = true
    )
    @Composable
    fun GreetingPreview() {
        TaskitTheme() {
            ScreenOne(navController = rememberNavController())

        }
    }

}

