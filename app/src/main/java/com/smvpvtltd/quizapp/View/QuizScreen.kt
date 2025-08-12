package com.smvpvtltd.quizapp.View

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.smvpvtltd.quizapp.ViewModel.QuizViewModel

@Composable
fun QuizScreen(navController: NavController,quizVM: QuizViewModel){

// first UI ==> Alert
    if (quizVM.quizFinished){
        AlertDialog(onDismissRequest = {},
            title = { Text("Quiz Finished", color = Color.Black) },
            text = { Text("Your Score is ${quizVM.score} / ${quizVM.totalQuestions}", color = Color.Black) },
            confirmButton = {

                ElevatedButton(onClick = {
                    navController.popBackStack()
                },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray
                    )) {
                    Text("OK", color = Color.DarkGray)
                }

            },
            containerColor = Color.White
        )
    }
    else {

        // second UI ==> Quiz UI
        LaunchedEffect(quizVM.currentQuestion) {
            quizVM.startTimer()
        }

        Column (modifier = Modifier.fillMaxSize().padding(10.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text("Time left ${quizVM.timerValue}s",
                style = MaterialTheme.typography.bodyLarge)
            Surface(
                shadowElevation = 6.dp,      // The elevation (shadow depth)
                shape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp),
                color = Color.Transparent    // Keep the background transparent
            ) {
                LinearProgressIndicator(
                    progress = quizVM.timerValue/10f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = Color.DarkGray,
                    trackColor = Color.LightGray
                )
            }
            Text(quizVM.currentQuestion.text,style = MaterialTheme.typography.bodyLarge)
            Row(){

                ElevatedButton(onClick = {
                    quizVM.answerQuestion(true)
                },
                    modifier = Modifier
                        .height(48.dp)
                        .width(150.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray
                    )) {
                    Text("True",color = Color.DarkGray,
                        fontSize = 18.sp)
                }
                Spacer(modifier = Modifier.size(25.dp))
                ElevatedButton(onClick = {
                    quizVM.answerQuestion(false)
                },
                    modifier = Modifier
                        .height(48.dp)
                        .width(150.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray
                    )) {
                    Text("False",color = Color.DarkGray,
                        fontSize = 18.sp)
                }
            }
        }

    }




}