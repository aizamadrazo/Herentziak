package com.example.herentzia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.herentzia.ui.theme.HerentziaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ariekta1()
        }
    }
}
fun Ariekta1(){
    open class Liburu(val izenbura: String, val egile: String, val argitaratua:Int){
        open fun InfoCompleta()= println("$izenbura - $egile - $argitaratua")


    }
    class LiburuDigital(izenbura: String, egile: String, argitaratua:Int): Liburu(){

    }
}