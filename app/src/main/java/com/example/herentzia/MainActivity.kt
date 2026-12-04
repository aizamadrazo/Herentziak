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
import com.example.herentzia.ui.`interface`.LiburuInterfazea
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
    //esto es una instancia
    val liburu1 = Liburu("1984", "George Orwell", 1940)
    println(liburu1.InfoCompleta())
    println(liburu1.esAntiguo())

    val liburuDigitala = LiburuDigital("Kotlin", "Ane", 2020, 15.5)
    liburuDigitala.apply {
        egile = "Mikel"
        infoResumen()
    }
    println(liburuDigitala.InfoCompleta())
    println(liburuDigitala.esAntiguo())
    liburuDigitala.laburpena()
    liburuDigitala.erreserbatuLiburua()
}
//funcione sudasndo dstaos de una class

fun Liburu.esAntiguo(): Boolean{

    return 2026 - argitaratua > 20
}
    open class Liburu(var izenbura: String,
                      var egile: String,
                      var argitaratua:Int){
        open fun InfoCompleta(){println("$izenbura - $egile - $argitaratua")}

        open fun infoResumen(){
            println("wResuamne $izenbura")
        }


    }
    class LiburuDigital(izenbura: String, egile: String,
                        argitaratua:Int,
        val tamainaFitxategia: Double): Liburu(izenbura, egile, argitaratua), LiburuInterfazea{
        override fun infoResumen(){
            println("resumen $izenbura eta tamein $tamainaFitxategia")
        }
        override fun laburpena() {
            println("Laburpena: $izenbura")
        }

        override fun erreserbatuLiburua() {
            println("Liburua erreserbatu da")
        }
    }
