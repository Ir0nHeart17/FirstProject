package com.example.captaingame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.captaingame.ui.theme.CaptainGameTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CaptainGameTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    captainGame()
                }
            }
        }
    }
    @Composable
    fun captainGame(){
        val tressurefound = remember { mutableStateOf(0) }
        val direction = remember { mutableStateOf("North")}
        val condition = remember { mutableStateOf("Boat's safe") }

        Column(
            modifier =Modifier.fillMaxSize(),
            verticalArrangement =Arrangement.Top,
            horizontalAlignment =Alignment.Start
        ) {
            Text("Tessure found: ${tressurefound.value}")
            Text("Direction rowing in: ${direction.value}")
            Text("Boats condition: ${condition.value}")
            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick= {
                direction.value= "East"
                if(Random.nextBoolean()){
                    tressurefound.value +=1
                    condition.value = "Boat's Safe"
                }else{
                    condition.value = "Not safe"
                }
            } ) {
                Text("Sail East")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick= {
                direction.value= "West"
                if(Random.nextBoolean()){
                    tressurefound.value +=1
                    condition.value = "Boat's Safe"
                }else{
                    condition.value = "Not safe"
                }
            } ) {
                Text("Sail West")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick= {
                direction.value= "South"
                if(Random.nextBoolean()){
                    tressurefound.value +=1
                    condition.value = "Boat's Safe"
                }else{
                    condition.value = "Not safe"
                }
            } ) {
                Text("Sail South")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick= {
                direction.value= "North"
                if(Random.nextBoolean()){
                    tressurefound.value +=1
                    condition.value = "Boat's Safe"
                }else{
                    condition.value = "Not safe"
                }
            } ) {
                Text("Sail North")
            }
        }
    }
    @Preview(showBackground = true)
    @Composable
    fun captainGamePreview(){
        captainGame()
    }
}





