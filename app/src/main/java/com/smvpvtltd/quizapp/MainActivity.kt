package com.smvpvtltd.quizapp


import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.smvpvtltd.quizapp.View.QuizScreen
import com.smvpvtltd.quizapp.View.StartScreen
import com.smvpvtltd.quizapp.ViewModel.QuizViewModel
import com.smvpvtltd.quizapp.ui.theme.QuizAppAndroidTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val quizVM = QuizViewModel()
            val navController = rememberNavController()
            NavHost(navController, startDestination = "Start") {
                composable("Start"){ StartScreen(navController,quizVM) }
                composable("Quiz") { QuizScreen(navController,quizVM)  }
            }
            QuizAppAndroidTheme {


            }
        }
    }
}