package com.example.dolgozat

import android.app.AlertDialog
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dolgozat.ui.theme.DolgozatTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DolgozatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Jatek(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


var gepSzam = Random.nextInt(1,100)
@Composable
fun Jatek(modifier: Modifier = Modifier ) {
    var bekertSzam by remember { mutableStateOf("") }
    var szovegVissza by remember { mutableStateOf("") }
    var elet by remember { mutableIntStateOf(5) }
    var gombAllitas by remember { mutableIntStateOf(1) }
    Column (modifier = modifier.fillMaxSize(),horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        //Text(text = "$gepSzam")
        Text(text = "Számkitalálós Játék!")
        Spacer(modifier = Modifier.height(32.dp))
        if (elet==5){
            Text(text = "Kérlek adj meg egy számot 1 és 100 között!")

        }
        val pattern = remember { Regex("^\\d+\$") }

        TextField(
            value = bekertSzam,
            onValueChange = {
                if (it.isEmpty() || it.matches(pattern)) {
                    bekertSzam = it
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Button(onClick = {
            if (bekertSzam.toInt()<1 || bekertSzam.toInt()>100){
                szovegVissza = "1 és 100 közötti számot adj meg!"
            }
            else if (elet>1){
                if (bekertSzam.toInt()<gepSzam){
                    szovegVissza = "Nagyobb számra gondoltam!"
                    elet--
                } else if (bekertSzam.toInt()>gepSzam){
                    szovegVissza = "Kisebb számra gondoltam!"
                    elet--
                } else{
                    szovegVissza = "Eltaláltad!"
                    gombAllitas = 0

                }
            } else{
                szovegVissza = "Elfogyott az életed. Vesztettél!"
                gombAllitas = 0

            }

        }, enabled = gombAllitas > 0) {
            Text(text = "Tipp!")
        }
        Button(onClick = {
            elet = 5
            gombAllitas = 1
            bekertSzam = ""
            gepSzam = Random.nextInt(1,100)
            szovegVissza = ""
        }, enabled = gombAllitas < 1) {
            Text(text = "Újraindítás")
        }
        Text(text = "Élet: $elet")
        Text(text = "$szovegVissza")
    }


}
